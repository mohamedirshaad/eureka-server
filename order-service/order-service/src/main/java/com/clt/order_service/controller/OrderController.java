package com.clt.order_service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import com.clt.order_service.dto.OrderResponseDTO;
import com.clt.order_service.dto.ProductDTO;
import com.clt.order_service.entity.Order;
import com.clt.order_service.repository.OrderRepository;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/orders")
public class OrderController {
      
    @Autowired
	private OrderRepository orderRepository;
	
    @Autowired
	private WebClient.Builder webClientBuilder;
	
    @PostMapping("/placeorder")
    public Mono<ResponseEntity<OrderResponseDTO>> placeOrder(@RequestBody Order order){
    	return webClientBuilder.build().get().uri("http://localhost:8081/products/"+order.getProductid()).retrieve()
    			.bodyToMono(ProductDTO.class).map(productDTO -> {
                 OrderResponseDTO responseDTO = new OrderResponseDTO();
                 
                 responseDTO.setProductId(order.getProductid());
                 responseDTO.setQuantity(order.getQuantity());
                 responseDTO.setProductname(productDTO.getName());
                 responseDTO.setProductprice(productDTO.getPrice());
                 responseDTO.setTotalprice(order.getQuantity() * productDTO.getPrice());
                 
                 orderRepository.save(order);
                 responseDTO.setOrderid(order.getId());
                 return ResponseEntity.ok(responseDTO);
                    
    			});
    }
    
    @GetMapping
    public List<Order> getAllOrders(){
    	return orderRepository.findAll();
    }
    
    
    
}
