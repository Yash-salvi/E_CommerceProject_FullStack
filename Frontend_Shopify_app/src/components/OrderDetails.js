import React, { useEffect, useState } from 'react'
import { Link, useLocation } from 'react-router-dom'

export default function OrderDetails() {

    const location = useLocation();
    const orderObj = location.state;
    
    const token = localStorage.getItem("token");
    const [details, setDetails] = useState(null);

    useEffect(()=>{
        if (!orderObj || !orderObj.orderId) return;
        fetch(`${process.env.REACT_APP_API_URL}/order-details/${orderObj.orderId}`, {
            headers: {
                Authorization: `Bearer ${token}`
            }
        })
            .then(resp => {
                if (!resp.ok) throw new Error("Failed to load order details");
                return resp.json();
            })
            .then(data => {
                setDetails(Array.isArray(data) ? data : []);
            })
            .catch(err => console.error(err));
    }, [orderObj, token]);

  if (!orderObj) {
    return (
      <div className='col-md-6 mx-auto mt-4 alert alert-warning'>
        Order not found. <Link to='/myorders'>Back to My Orders</Link>
      </div>
    );
  }

  return (
    <div className='col-md-6 mx-auto '>
        <div className='card-body p-3  rounded mt-3'>
            <p>Order Id: {orderObj.orderId}</p>
            <p>Order Date: {orderObj.orderDate}</p>
            <p>Total Bill: {orderObj.totalBill}</p>
            <p>Payment Id: {orderObj.paymentId}</p>
        </div>
        {
            details && 
            <table className='table table-striped'>
                <thead>
                    <tr>
                        <th></th>
                        <th>Product Name</th>
                        <th>Product Price</th>
                        <th>Quantity</th>
                    </tr>
                </thead>
                <tbody>
                    {
                    details.map((row, idx) => 
                    <tr key={row.id || idx}>
                        <td><img src={row.product.imageUrl} alt={row.product.name} height="50px"></img></td>
                        <td>{row.product.name}</td>
                        <td>{row.product.price}</td>
                        <td>{row.quantity}</td>
                    </tr>)
                    }
                </tbody>
            </table>
        }
    </div>
  )
}