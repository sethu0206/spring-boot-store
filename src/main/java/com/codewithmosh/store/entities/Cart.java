package com.codewithmosh.store.entities;

import com.codewithmosh.store.dto.CartItemDto;
import com.codewithmosh.store.mapper.CartItemMapper;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.core.NativeDetector;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Integer id;

    @Column(name="created_date")
    private Date createdDate;

    @OneToMany(mappedBy = "cart",cascade = CascadeType.REMOVE)
    private List<CartItem> cartItems;

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public List<CartItemDto> getCartItemDtos(CartItemMapper cartItemMapper) {
        //CartItemMapper cartItemMapper= NativeDetector.Context;
        CartItemDto cartItemDtoTemp;
        List<CartItemDto> cartItemDtoList=new ArrayList<>();
        for(int i=0;i<this.getCartItems().size();i++){
            cartItemDtoTemp= cartItemMapper.toCartItemDto(this.getCartItems().get(i));
            cartItemDtoList.add(cartItemDtoTemp);
        }
        return cartItemDtoList;
    }
}
