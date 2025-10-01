import java.time.LocalDateTime;
import java.util.Date;

public class Transaction {
    String transactionId;
    String userId;
    String bookId;
    LocalDateTime date;
    String tarnsactionTyp;

    Transaction( String transactionId ,String userId,String bookId,String tarnsactionTyp){
        this.transactionId=transactionId;
        this.userId=userId;
        this.bookId=bookId;
        this.tarnsactionTyp=tarnsactionTyp;
        this.date=LocalDateTime.now();

    }

}
