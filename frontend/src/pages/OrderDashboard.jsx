import { useEffect, useState } from 'react';
import SearchBar from '../components/SearchBar.jsx';
import OrderList from '../components/OrderList.jsx';
import OrderDetails from '../components/OrderDetails.jsx';
import OrderCreateForm from '../components/OrderCreateForm.jsx';
import { createOrder, fetchOrderById, fetchOrders } from '../services/orderApi.js';

export default function OrderDashboard() {
  const [orders, setOrders] = useState([]);
  const [selectedOrder, setSelectedOrder] = useState(null);
  const [selectedOrderId, setSelectedOrderId] = useState(null);
  const [searchText, setSearchText] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  useEffect(() => {
    const timeoutId = setTimeout(() => {
      loadOrders(searchText);
    }, 350);

    return () => clearTimeout(timeoutId);
  }, [searchText]);

  async function loadOrders(search = '') {
    setLoading(true);
    setError('');

    try {
      const data = await fetchOrders(search);
      setOrders(data);

      if (!data.some((order) => order.id === selectedOrderId)) {
        setSelectedOrder(null);
        setSelectedOrderId(null);
      }
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  async function handleSelectOrder(id) {
    setSelectedOrderId(id);
    setError('');

    try {
      const data = await fetchOrderById(id);
      setSelectedOrder(data);
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleCreateOrder(orderData) {
    const createdOrder = await createOrder(orderData);
    await loadOrders(searchText);
    setSelectedOrder(createdOrder);
    setSelectedOrderId(createdOrder.id);
  }

  return (
    <main className="app-shell">
      <header className="hero">
        <div>
          <p className="eyebrow">Spring Boot + React</p>
          <h1>Order Management Dashboard</h1>
          <p>List orders, search records, view details, and create new orders using Spring Boot REST APIs.</p>
        </div>
      </header>

      <section className="dashboard-grid">
        <div className="left-panel">
          <div className="panel-header">
            <h2>Orders</h2>
            <span>{orders.length} found</span>
          </div>

          <SearchBar searchText={searchText} onSearchChange={setSearchText} />

          {error && <div className="error-message">{error}</div>}
          {loading ? <div className="loading">Loading orders...</div> : (
            <OrderList
              orders={orders}
              selectedOrderId={selectedOrderId}
              onSelectOrder={handleSelectOrder}
            />
          )}
        </div>

        <div className="right-panel">
          <OrderDetails order={selectedOrder} />
          <OrderCreateForm onCreateOrder={handleCreateOrder} />
        </div>
      </section>
    </main>
  );
}
