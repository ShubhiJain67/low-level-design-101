package concurrency.coordination.MessagePassing;

public class Messages {
    public interface OrderMessage {}

    public record PlaceOrder(int orderId, double amount) implements OrderMessage {}
    public record PaymentResponse(int orderId, boolean success) implements OrderMessage {}

    public record PaymentRequest(int orderId, double amount) {}
}
