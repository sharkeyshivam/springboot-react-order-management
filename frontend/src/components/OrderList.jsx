import OrderCard from './OrderCard.jsx';

export default function OrderList({ orders, selectedOrderId, onSelectOrder }) {
  if (!orders.length) {
    return <div className="empty-state">No orders found.</div>;
  }

  return (
    <section className="order-list">
      {orders.map((order) => (
        <OrderCard
          key={order.id}
          order={order}
          selected={order.id === selectedOrderId}
          onSelect={onSelectOrder}
        />
      ))}
    </section>
  );
}
