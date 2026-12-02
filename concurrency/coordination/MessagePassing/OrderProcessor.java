package concurrency.coordination.MessagePassing;

import java.util.concurrent.BlockingQueue;

public class OrderProcessor implements Runnable {
    private final BlockingQueue<Messages.OrderMessage> mailbox;
    private final BlockingQueue<Messages.PaymentRequest> paymentMailbox;

    public OrderProcessor(BlockingQueue<Messages.OrderMessage> mailbox, BlockingQueue<Messages.PaymentRequest> paymentMailbox) {
        this.mailbox = mailbox;
        this.paymentMailbox = paymentMailbox;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Messages.OrderMessage message = mailbox.take();

                if (message instanceof Messages.PlaceOrder order) {
                    System.out.println("Order " + order.orderId() + " CREATED");
                    paymentMailbox.put(new Messages.PaymentRequest(order.orderId(), order.amount()));
                } else if (message instanceof Messages.PaymentResponse response) {
                    System.out.println("Order " + response.orderId() + (response.success() ? " CONFIRMED" : " CANCELLED"));
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
