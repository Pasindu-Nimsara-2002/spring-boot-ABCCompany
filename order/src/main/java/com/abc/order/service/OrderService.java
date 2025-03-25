package com.abc.order.service;

import com.abc.order.dto.OrderDTO;
import com.abc.order.model.Orders;
import com.abc.order.repo.OrderRepo;
import jakarta.transaction.Transactional;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeToken;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class OrderService {
    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private ModelMapper modelMapper;

    public List<OrderDTO> getAllOrders() {
        List<Orders> ordersList = orderRepo.findAll();
        return modelMapper.map(ordersList, new TypeToken<List<OrderDTO>>(){}.getType());
    }

    public OrderDTO saveOrder(OrderDTO orderDTO) {
        orderRepo.save(modelMapper.map(orderDTO, Orders.class));
        return orderDTO;
    }

    public OrderDTO updateOrder(OrderDTO orderDTO) {
        orderRepo.save(modelMapper.map(orderDTO, Orders.class));
        return orderDTO;
    }

    public String deleteOrder(Integer id) {
//        orderRepo.delete(modelMapper.map(orderDTO, Orders.class));
        orderRepo.deleteById(id);
        return "Order has been deleted";
    }

    public OrderDTO getOrderById(Integer id) {
        Orders orders = orderRepo.getOrderById(id);
        return modelMapper.map(orders, OrderDTO.class);
    }

}
