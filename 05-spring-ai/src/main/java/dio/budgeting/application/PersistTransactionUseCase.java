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

    @Tool(
            name = "persist-transaction",
            description = "Persiste uma nova transação financeira"
    )
    public TransactionOutput execute(PersistTransactionInput input) {

        logger.info("Starting transaction persistence.");

        var transaction = new Transaction(
                input.description(),
                input.amount(),
                input.category()
        );

        logger.info(
                "Transaction created. category={}",
                input.category()
        );

        try {

            logger.info("Saving transaction to database.");

            transaction = transactionRepository.save(transaction);

            logger.info(
                    "Transaction persisted successfully. id={}",
                    transaction.getId()
            );

        } catch (Exception exception) {

            logger.error(
                    "Error while persisting transaction.",
                    exception
            );

            throw exception;
        }

        return TransactionOutput.from(transaction);
    }
}