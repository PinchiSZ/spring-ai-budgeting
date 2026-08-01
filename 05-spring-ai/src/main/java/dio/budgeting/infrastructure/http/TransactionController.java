package dio.budgeting.infrastructure.http;


import dio.budgeting.application.ListTransactionsByCategoryUseCase;
import dio.budgeting.application.PersistTransactionUseCase;
import dio.budgeting.domain.Category;
import dio.budgeting.infrastructure.http.request.TransactionRequest;
import dio.budgeting.infrastructure.http.response.TransactionResponse;
import org.springframework.ai.audio.transcription.TranscriptionModel;
import org.springframework.ai.audio.tts.TextToSpeechModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private static final Logger logger =
            LoggerFactory.getLogger(TransactionController.class);
    private final PersistTransactionUseCase persistTransactionUseCase;
    private final ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase;

    private final TranscriptionModel transcriptionModel;
    private final ChatClient chatClient;
    private final TextToSpeechModel textToSpeechModel;

    public TransactionController(PersistTransactionUseCase persistTransactionUseCase,
                                 ListTransactionsByCategoryUseCase listTransactionsByCategoryUseCase,
                                 TranscriptionModel transcriptionModel,
                                 @Value("classpath:prompts/system-message.st") Resource systemPrompt,
                                 ChatClient.Builder chatClientBuilder,
                                 TextToSpeechModel textToSpeechModel) throws IOException {
        this.persistTransactionUseCase = persistTransactionUseCase;
        this.listTransactionsByCategoryUseCase = listTransactionsByCategoryUseCase;
        this.transcriptionModel = transcriptionModel;
        this.chatClient = chatClientBuilder
                .defaultSystem(systemPrompt.getContentAsString(Charset.defaultCharset()))
                .defaultTools(persistTransactionUseCase, listTransactionsByCategoryUseCase)
                .build();
        this.textToSpeechModel = textToSpeechModel;
    }
    @Operation(summary = "Cria uma nova transação financeira")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createTransaction(@Valid @RequestBody TransactionRequest request) {

        logger.info("Recebida requisição para criar nova transação.");

        var transaction = persistTransactionUseCase.execute(request.toInput());

        logger.info("Requisição processada com sucesso.");

        return TransactionResponse.from(transaction);
    }

    @Operation(summary = "Lista transações por categoria")
    @GetMapping("/{category}")
    public List<TransactionResponse> readTransactions(@PathVariable Category category) {

        logger.info("Consultando transações da categoria {}", category);

        return listTransactionsByCategoryUseCase.execute(category)
                .stream()
                .map(TransactionResponse::from)
                .toList();
    }

    @Operation(summary = "Processa um áudio usando Spring AI")
    @PostMapping(
            value = "/ai",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE,
            produces = "audio/mp3"
    )
    ResponseEntity<Resource> transcribe(@RequestParam("file") MultipartFile file) {

        logger.info("Recebendo áudio para processamento com IA.");

        var userMessage = transcriptionModel.transcribe(file.getResource());

        logger.info("Áudio transcrito com sucesso.");

        var result = chatClient.prompt()
                .user(userMessage)
                .call()
                .content();

        logger.info("Resposta gerada pelo modelo.");

        byte[] audio = textToSpeechModel.call(result);

        logger.info("Áudio sintetizado com sucesso.");

        var resource = new ByteArrayResource(audio);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename("audio.mp3")
                                .build()
                                .toString()
                )
                .body(resource);


    }
}
