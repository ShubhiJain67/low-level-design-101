package concurrency.coordination.MessagePassing;

import java.util.concurrent.BlockingQueue;

public class PaymentsProcessor implements Runnable {
    private final BlockingQueue<Messages.PaymentRequest> mailbox;
    private final BlockingQueue<Messages.OrderMessage> orderMailbox;

    public PaymentsProcessor(BlockingQueue<Messages.PaymentRequest> mailbox, BlockingQueue<Messages.OrderMessage> orderMailbox) {
        this.mailbox = mailbox;
        this.orderMailbox = orderMailbox;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Messages.PaymentRequest request = mailbox.take();
                boolean success = request.amount() < 1000;
                System.out.println("Payment for order " + request.orderId() + (success ? " SUCCESSFUL" : " FAILED"));
                orderMailbox.put(new Messages.PaymentResponse(request.orderId(), success));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
