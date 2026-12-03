
package com.example.demo.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.models.Cart;
import com.example.demo.models.OrderDetails;
import com.example.demo.models.Orders;
import com.example.demo.models.User;
import com.example.demo.repositories.CartRepository;
import com.example.demo.repositories.OrderDetailsRepository;
import com.example.demo.repositories.OrdersRepository;
import com.example.demo.repositories.UserRepository;

@Service
public class OrderService {
	@Autowired
	private OrdersRepository ordersRepository;
	@Autowired
	private OrderDetailsRepository orderDetailRepository;
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private CartRepository cartRepository;
	
	@Transactional
	public void placeOrder(Orders orders) {
		int userId = orders.getUser().getId();
		
		User user = userRepository.findById(userId)
				.orElseThrow(()-> new ResponseStatusException(HttpStatus.BAD_REQUEST, "UserId is invalid"));
		List<Cart> cartList = user.getMyCart();
		if (cartList == null || cartList.isEmpty()) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cart is empty");
		}
		
		int totalBill = cartList
					.stream()
					.mapToInt(Cart::getTotalPrice)
					.sum();
		
		orders.setTotalBill(totalBill);
		
		ordersRepository.save(orders);  
		
		List<OrderDetails> userOrderDetails = cartList
								.stream()
								.map(cart -> {
									OrderDetails o = new OrderDetails();
									o.setOrders(orders)	;								
									o.setProduct(cart.getProduct());									
									o.setQuantity(cart.getQuantity());								
									return o;
								})
								.toList();
		
		orderDetailRepository.saveAll(userOrderDetails);
				
		cartRepository.deleteAll(cartList);
	}
}

