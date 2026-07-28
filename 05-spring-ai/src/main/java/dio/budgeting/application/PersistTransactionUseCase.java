package dio.budgeting.application;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.application.output.TransactionOutput;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;

@Service
public class PersistTransactionUseCase {

    private static final Logger logger =
            LoggerFactory.getLogger(PersistTransactionUseCase.class);

    private final TransactionRepository transactionRepository;

    public PersistTransactionUseCase(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Tool(name = "persist-transaction", description = "Persiste uma nova transação financeira")
    public TransactionOutput execute(PersistTransactionInput input) {
        logger.info("Iniciando persistência de nova transação.");

        var transaction = new Transaction(
                (input.description()), input.amount(), input.category());

        logger.info(
                "Nova transação criada. Descrição={}, Categoria={}, Valor={}",
                input.description(),
                input.category(),
                input.amount()
        );

        logger.info("Persistindo transação no banco de dados.");

        transaction = transactionRepository.save(transaction);

        logger.info("Transação persistida com sucesso.");

        return TransactionOutput.from(transaction);
    }
}
