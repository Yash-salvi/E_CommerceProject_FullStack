import React from 'react';
import { useForm } from 'react-hook-form';
import { useNavigate } from 'react-router-dom'; 

export default function AddProduct() {
    const token = localStorage.getItem("token");
    const {register, handleSubmit } = useForm();
    const navigate = useNavigate();

function addProduct(formData){

    console.log("Form Data:", formData);

    fetch(`${process.env.REACT_APP_API_URL}/products`,{
        headers:{
            "Content-Type":"application/json",
            "Authorization": `Bearer ${token}`
        },
        method:"POST",
        body: JSON.stringify(formData)
    })
    .then(async resp => {
        if(resp.ok){
            navigate("/");
        } else {
            const text = await resp.text();
            alert("Failed to add product: " + text);
        }
    })
    .catch(err => console.error(err));
}
  return (
    <div className='col-md-3 mt-2 p-3 mx-auto rounded shadow'>
        <form onSubmit={handleSubmit(addProduct)}>
            <h2>Add Product</h2>
            <div className="mb-3">
                <label className="form-label">name </label>
                <input type="text" className="form-control" required
                {...register('name')}/>
            </div>
            <div className="mb-3">
                <label className="form-label"> category </label>
                <input type="text" className="form-control" required
                {...register('category')} />
            </div>
            <div className="mb-3">
                <label className="form-label">description</label>
                <textarea className="form-control"  rows="3" required
                {...register('description')}></textarea>
            </div>
            <div className="mb-3">
                <label className="form-label">imageUrl</label>
                <input type="text" className="form-control" required
                {...register('imageUrl')} />
            </div>
            <div className="mb-3">
                <label className="form-label">price </label>
                <input type="number" min="1" className="form-control" required
                {...register('price')}/>
            </div>
            <button type="submit" className="btn btn-primary">
                Add Product
            </button>
        </form>
    </div>
  )
}