import React, { useCallback, useEffect, useRef, useState } from "react";
import { useLocation, useNavigate } from 'react-router-dom';

export default function Home() {
  const [allProducts, setAllProducts] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [direction, setDirection] = useState('asc');
  const [selectedCategory, setSelectedCategory] = useState("");
  const [name, setName] = useState("");
  const [maxPrice, setMaxPrice] = useState("");  
  const [allCategories, setAllCategories] = useState(null);

  const navigate = useNavigate();
  const location = useLocation();
  const filtersRef = useRef({ name: "", maxPrice: "" });
  filtersRef.current = { name, maxPrice };

  const fetchProducts = useCallback((queryName, queryMaxPrice) => {
    setLoading(true);
    setError(null);
    const params = new URLSearchParams();
    if(queryName){
      params.append("name", queryName);
    }
    if(selectedCategory!==""){
      params.append("category", selectedCategory);
    }
    if(queryMaxPrice){
      params.append("maxPrice", queryMaxPrice);
    }
    if(direction){
      params.append("sort", direction);
    }
    fetch(`${process.env.REACT_APP_API_URL}/search-products?${params.toString()}`)
    .then(resp => {
      if(!resp.ok) throw new Error("Failed to fetch products");
      return resp.json();
    })
    .then(data => {
      setAllProducts(Array.isArray(data) ? data : []);
      setLoading(false);
    })
    .catch(err => {
      console.error(err);
      setError("Unable to load products. Please wait a moment if the server is waking up and try again.");
      setLoading(false);
    });
  }, [selectedCategory, direction]);

  useEffect(()=>{
    const urlParams = new URLSearchParams(location.search);
    const searchParam = urlParams.get("name");
    if (searchParam !== null) {
      setName(searchParam);
      fetchProducts(searchParam, filtersRef.current.maxPrice);
    } else {
      fetchProducts(filtersRef.current.name, filtersRef.current.maxPrice);
    }
  }, [location.search, fetchProducts]);

  const searchProducts = () => {
    fetchProducts(name, maxPrice);
  };

  useEffect(()=>{
    fetch(`${process.env.REACT_APP_API_URL}/categories`)
    .then(resp => {
      if(!resp.ok) throw new Error("Failed to fetch categories");
      return resp.json();
    })
    .then(data => setAllCategories(Array.isArray(data) ? data : []))
    .catch(err => console.error(err));
  }, []);



  return (
    <>
    <div className="row m-2 ">
      <div className="col-md-2">
        <select className="form-select" 
        onChange={(event)=> setSelectedCategory(event.target.value)}>
          <option value="">All</option>
          {
            allCategories &&
            allCategories.map(categoryName => 
              <option value={categoryName} key={categoryName}>{categoryName}</option>
            )
          }
        </select>
      </div>
      <div className="col-md-2">
        <input type="text" placeholder="search by name" 
        value={name}
        onChange={(event)=> setName(event.target.value)}
        className="form-control"/>
      </div>
      <div className="col-md-2">
        <input type="number" min="0" placeholder="enter highest price" 
        value={maxPrice}
        onChange={(event)=>setMaxPrice(event.target.value)}
        className="form-control"/>
      </div>
      <div className="col-md-2">
        <button className="btn btn-link"
        onClick={()=>setDirection(direction==='asc'?'desc':'asc')}>
          {direction==='asc'?"High to Low":"Low to High"}
        </button>
      </div>
      <div className="col-md-1">
        <button className="btn btn-primary" onClick={searchProducts}>
          Search
        </button>
      </div>
    </div>
    {error && (
      <div className="alert alert-danger m-2" role="alert">
        {error}
      </div>
    )}
    {loading && (
      <div className="alert alert-info m-2" role="status">
        Loading products...
      </div>
    )}
    <div className="row m-2">
      {
        !loading && !error && allProducts && allProducts.length === 0 && (
          <div className="alert alert-warning m-2">No products found.</div>
        )
      }
      {
        allProducts && allProducts.map( product =>      
      <div className="col-md-3" key={product.id}>
        <div className="card" style={{"width": "100%"}}>
          <img src={product.imageUrl} 
          height="200px"  className="card-img-top" alt={product.name} />
          <div className="card-body">
            <h6 className="card-title">{product.name}</h6>
            <p>Category: {product.category}</p>
            <p className="card-text">
              {(product.description || "").slice(0, 80)}...
            </p>
            <h4>Rs. {product.price}</h4>
            <button  className="btn btn-info"
            onClick={()=>navigate('/product-details',{state:product})}
            >
              Details
            </button>
             
          </div>
        </div>
      </div>
        )
      }      
    </div>
    </>
  );
}