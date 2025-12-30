package com.wgu.vacation.services;

import com.wgu.vacation.entities.Cart;
import com.wgu.vacation.entities.CartItem;
import com.wgu.vacation.entities.Customer;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Getter
@Setter
public class Purchase {

    private Customer customer;
    private Cart cart;
    private Set<CartItem> cartItems;
}
