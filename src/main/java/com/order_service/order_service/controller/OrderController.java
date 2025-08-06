package com.order_service.order_service.controller;

import com.order_service.order_service.dto.OrderResponseDTO;
import com.order_service.order_service.dto.ProductDTO;
import com.order_service.order_service.entity.Order;
import com.order_service.order_service.repo.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private WebClient.Builder webClient;

    @PostMapping("/place-order")
    public Mono<ResponseEntity<OrderResponseDTO>> placeOrder(@RequestBody Order order){

        //Fetch product details from product service
        return webClient.build().get().uri("http://localhost:8081/products/" + order.getProduct_Id()).retrieve()
                .bodyToMono(ProductDTO.class).map(productDTO -> {

                    OrderResponseDTO orderResponseDTO = new OrderResponseDTO();
                    orderResponseDTO.setOrder_Id(order.getOrder_Id());
                    orderResponseDTO.setProduct_Id(order.getProduct_Id());
                    orderResponseDTO.setQuantity(order.getQuantity());

                    //set product details
                    orderResponseDTO.setProduct_Name(productDTO.getProduct_Name());
                    orderResponseDTO.setProduct_Price(productDTO.getPrice());
                    orderResponseDTO.setTotal_Price(order.getQuantity() * productDTO.getPrice());

                    //save order details to DB
                    orderRepository.save(order);
                    // to generate auto Id by DB
                    orderResponseDTO.setOrder_Id(order.getOrder_Id());
                    return ResponseEntity.ok(orderResponseDTO);
                });
    }

    @GetMapping
    public List<Order> getAllOrders(){
        return orderRepository.findAll();

    }

}
