package com.myspringbootapp.store.service;

import com.myspringbootapp.store.dto.CartItemDto;
import com.myspringbootapp.store.entities.Cart;
import com.myspringbootapp.store.entities.CartItem;
import com.myspringbootapp.store.mapper.CartItemMapper;
import com.myspringbootapp.store.repositories.CartItemRepository;
import com.myspringbootapp.store.repositories.CartRepository;
import com.myspringbootapp.store.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
@Getter
@Setter
public class CartService {
    private final CartItemMapper cartItemMapper;
    private CartRepository cartRepository;
    private CartItemRepository cartItemRepository;
    private ProductRepository productRepository;

    public Cart createCart() {
        var cart = new Cart();
        cart.setCreatedDate(new Date());
        cartRepository.save(cart);
        return cart;
    }


    public Cart removeCartItem(Integer cartId,long cartItemId) {
        var cartItem=cartItemRepository.findById(cartItemId).orElse(null);
        if(cartItem==null) {
            return null;
        }
        cartItemRepository.deleteById(cartItemId);
       return cartRepository.findById(cartId).orElse(null);
//        return (Cart)((List)cart).get(0);
    }
    public CartItemDto addOrRemoveItemToCart(Integer cartId, Long productId,boolean isAdd) {

        var cart=cartRepository.findById(cartId).orElse(null);
        if(cart==null) {
                return null;
        }
        var product=productRepository.findById(productId).orElse(null);
        if(product==null) {
                return null;
        }
        List<CartItem> cartItems=cart.getCartItems().stream().filter(it->it.getProduct().getId().equals(productId)).collect(Collectors.toList());
        if(cartItems!=null) {
            if(cartItems.size()>0) {
                var cartItem=cartItems.get(0);
                if(!isAdd&&cartItem.getQuantity()<=1) {
                    cart.getCartItems().remove(cartItem);
                    cartItemRepository.delete(cartItem);

                    return cartItemMapper.toCartItemDto(cartItem);
                }

                cartItem.setQuantity(isAdd?cartItem.getQuantity()+1:cartItem.getQuantity()-1);
                cartItem.setCart(cart);
               // cart.getCartItems().add(cartItem);
                cartItem.setProduct(product);
                cartItemRepository.save(cartItem);
                return cartItemMapper.toCartItemDto(cartItem);
            }
        }
//        List<CartItem> itemList=new ArrayList<>();

       var cartItem= new CartItem();
       cartItem.setQuantity(1);
       cartItem.setProduct(product);
//        itemList.add(cartItem);
//        cart.setCartItems(itemList);
        cartItem.setCart(cart);
        cart.getCartItems().add(cartItem);
       cartItemRepository.save(cartItem);
       return cartItemMapper.toCartItemDto(cartItem);
    }

    public boolean deleteCart(int cartId) {
        var cart=cartRepository.findById(cartId).orElse(null);
        if(cart==null) {
            return false;
        }
        cartRepository.deleteById(cartId);
        return true;
    }
    public Cart getCart(Integer cartId) {
        return cartRepository.findById(cartId).orElse(null);
    }

}
