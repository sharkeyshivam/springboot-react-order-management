const API_BASE_URL = 'http://localhost:8080/api/orders';

async function handleResponse(response) {
  if (!response.ok) {
    let errorMessage = 'Something went wrong';
    try {
      const error = await response.json();
      errorMessage = error.message || JSON.stringify(error.errors) || errorMessage;
    } catch {
      errorMessage = response.statusText;
    }
    throw new Error(errorMessage);
  }
  return response.json();
}

export async function fetchOrders(search = '') {
  const params = new URLSearchParams();
  if (search.trim()) {
    params.append('search', search.trim());
  }

  const url = params.toString() ? `${API_BASE_URL}?${params}` : API_BASE_URL;
  const response = await fetch(url);
  return handleResponse(response);
}

export async function fetchOrderById(id) {
  const response = await fetch(`${API_BASE_URL}/${id}`);
  return handleResponse(response);
}

export async function createOrder(orderData) {
  const response = await fetch(API_BASE_URL, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json'
    },
    body: JSON.stringify(orderData)
  });
  return handleResponse(response);
}
