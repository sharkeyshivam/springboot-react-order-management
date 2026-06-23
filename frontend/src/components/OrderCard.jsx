export default function OrderCard({ order, selected, onSelect }) {
  return (
    <article
      className={`order-card ${selected ? 'selected' : ''}`}
      onClick={() => onSelect(order.id)}
    >
      <div className="order-card-header">
        <div>
          <h3>{order.orderNumber}</h3>
          <p>{order.customerName}</p>
        </div>
        <span className={`status ${order.status.toLowerCase()}`}>{order.status}</span>
      </div>

      <div className="order-card-body">
        <p><strong>Product:</strong> {order.productName}</p>
        <p><strong>Qty:</strong> {order.quantity}</p>
        <p><strong>Total:</strong> ₹{order.totalAmount}</p>
      </div>
    </article>
  );
}
