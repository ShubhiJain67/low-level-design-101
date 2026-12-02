package concurrency.coordination.MessagePassing;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class MessagePassingExample {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Messages.OrderMessage> orderMailbox = new LinkedBlockingQueue<>();
        BlockingQueue<Messages.PaymentRequest> paymentMailbox = new LinkedBlockingQueue<>();

        Thread orderActor = new Thread(new OrderProcessor(orderMailbox, paymentMailbox));
        Thread paymentActor = new Thread(new PaymentsProcessor(paymentMailbox, orderMailbox));
        orderActor.start();
        paymentActor.start();

        orderMailbox.put(new Messages.PlaceOrder(1, 500));
        orderMailbox.put(new Messages.PlaceOrder(2, 1500));
        orderMailbox.put(new Messages.PlaceOrder(3, 999));

        Thread.sleep(1000);
        orderActor.interrupt();
        paymentActor.interrupt();
    }
}
