export default function OrderDetails({ order }) {
  if (!order) {
    return (
      <section className="details-card muted">
        <h2>Order Details</h2>
        <p>Select any order card to view complete order information.</p>
      </section>
    );
  }

  return (
    <section className="details-card">
      <div className="details-header">
        <div>
          <h2>{order.orderNumber}</h2>
          <p>Created on {order.orderDate}</p>
        </div>
        <span className={`status ${order.status.toLowerCase()}`}>{order.status}</span>
      </div>

      <div className="details-grid">
        <div>
          <label>Customer</label>
          <p>{order.customerName}</p>
        </div>
        <div>
          <label>Product</label>
          <p>{order.productName}</p>
        </div>
        <div>
          <label>Quantity</label>
          <p>{order.quantity}</p>
        </div>
        <div>
          <label>Unit Price</label>
          <p>₹{order.price}</p>
        </div>
        <div>
          <label>Total Amount</label>
          <p>₹{order.totalAmount}</p>
        </div>
        <div>
          <label>Delivery Address</label>
          <p>{order.deliveryAddress}</p>
        </div>
      </div>
    </section>
  );
}
