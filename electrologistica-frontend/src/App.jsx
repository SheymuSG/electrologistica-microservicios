import React, { useState } from 'react';
import axios from 'axios';

function App() {
  const [pedidoId, setPedidoId] = useState('');
  const [pedido, setPedido] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const buscarPedido = async () => {
    if (!pedidoId) return;
    setLoading(true);
    setError('');
    setPedido(null);
    try {
      const response = await axios.get(`http://localhost:8080/api/bff/dashboard/pedido/${pedidoId}`);
      setPedido(response.data);
    } catch (err) {
      setError('Error al conectar con el servidor o pedido no encontrado.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{
      backgroundColor: '#0f172a',
      color: '#f8fafc',
      minHeight: '100vh',
      fontFamily: "'Segoe UI', Tahoma, Geneva, Verdana, sans-serif",
      padding: '3rem 1rem'
    }}>
      {/* Encabezado Simple */}
      <header style={{ textAlign: 'center', marginBottom: '2.5rem' }}>
        <h1 style={{ fontSize: '2.2rem', color: '#38bdf8', margin: '0 0 0.5rem 0' }}>
          📦 ElectroLogística
        </h1>
        <p style={{ color: '#94a3b8', fontSize: '1.1rem', margin: 0 }}>
          Consulta de Pedidos y Despachos
        </p>
      </header>

      {/* Panel de Búsqueda (Lo único que realmente importa) */}
      <main style={{
        maxWidth: '500px',
        margin: '0 auto',
        backgroundColor: '#1e293b',
        padding: '2rem',
        borderRadius: '12px',
        boxShadow: '0 10px 15px -3px rgba(0, 0, 0, 0.3)'
      }}>
        
        <div style={{ display: 'flex', gap: '1rem', marginBottom: '1.5rem' }}>
          <input
            type="number"
            placeholder="Ingrese ID del Pedido"
            value={pedidoId}
            onChange={(e) => setPedidoId(e.target.value)}
            style={{
              flex: 1,
              padding: '0.75rem',
              borderRadius: '8px',
              border: '1px solid #475569',
              backgroundColor: '#334155',
              color: '#fff',
              fontSize: '1rem',
              outline: 'none'
            }}
          />
          <button
            onClick={buscarPedido}
            disabled={loading}
            style={{
              padding: '0.75rem 1.5rem',
              borderRadius: '8px',
              border: 'none',
              backgroundColor: loading ? '#64748b' : '#0284c7',
              color: '#fff',
              fontSize: '1rem',
              cursor: loading ? 'not-allowed' : 'pointer',
              transition: 'background-color 0.2s'
            }}
          >
            {loading ? 'Buscando...' : 'Buscar'}
          </button>
        </div>

        {/* Mensajes de Error */}
        {error && (
          <div style={{
            backgroundColor: '#7f1d1d',
            color: '#fca5a5',
            padding: '1rem',
            borderRadius: '8px',
            marginBottom: '1rem',
            textAlign: 'center'
          }}>
            ⚠️ {error}
          </div>
        )}

        {/* El Resultado de tu Backend */}
        {pedido && (
          <div style={{
            backgroundColor: '#0f172a',
            padding: '1.5rem',
            borderRadius: '8px',
            border: '1px solid #334155'
          }}>
            <h3 style={{ color: '#38bdf8', marginTop: 0, borderBottom: '1px solid #334155', paddingBottom: '0.5rem' }}>
              Resumen del Pedido #{pedido.pedidoId}
            </h3>
            
            <div style={{ display: 'flex', flexDirection: 'column', gap: '0.8rem', marginTop: '1rem' }}>
              <div>
                <strong style={{ color: '#94a3b8' }}>Cliente:</strong> <br/>
                <span>{pedido.cliente}</span>
              </div>
              <div>
                <strong style={{ color: '#94a3b8' }}>Producto:</strong> <br/>
                <span>{pedido.nombreProducto}</span>
              </div>
              <div>
                <strong style={{ color: '#94a3b8' }}>Cantidad:</strong> <br/>
                <span style={{ color: '#34d399', fontWeight: 'bold', fontSize: '1.1rem' }}>
                  {pedido.cantidad} unidades
                </span>
              </div>
            </div>
          </div>
        )}
      </main>
    </div>
  );
}

export default App;