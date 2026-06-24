package com.codewithmosh.store.controllers;

import com.codewithmosh.store.dto.CartDto;
import com.codewithmosh.store.dto.CartItemDto;
import com.codewithmosh.store.entities.Cart;
import com.codewithmosh.store.mapper.CartItemMapper;
import com.codewithmosh.store.mapper.CartMapper;
import com.codewithmosh.store.repositories.CartRepository;
import com.codewithmosh.store.service.CartService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/carts")
public class CartController {

    private final CartService cartService;
    private final CartItemMapper cartItemMapper;
    //private CartRepository cartRepository;
    private CartMapper cartMapper;

//    @org.springframework.beans.factory.annotation.Autowired
//    public CartController(CartMapper cartMapper) {
//        this.cartMapper = cartMapper;
//    }

    @PostMapping("/createCart")
    public ResponseEntity<CartDto> addCart() {

       var cart= cartService.createCart();

        ResponseEntity<CartDto> response = new ResponseEntity<>(cartMapper.toCartDto(cart), HttpStatus.CREATED);
        return response;
    }

    @PostMapping("{cartId}/addOrRemoveCartItem/{productId}")
    public ResponseEntity<CartDto> addOrRemoveCartItem(@PathVariable int cartId, @PathVariable Long productId,@RequestParam(name="isAdd") boolean isAdd)
    {
        var cartItemDto=cartService.addOrRemoveItemToCart(Integer.valueOf(cartId), productId,isAdd);
        if(cartItemDto==null){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        var cart=cartService.getCart(cartId);
        CartItemDto cartItemDtoTemp;
//        cart.getId()
        if(cart!=null){

            var cartDto=new CartDto();
            cartDto.setId(cartId);
            List<CartItemDto> cartItemDtoList=new ArrayList<>();
            for(int i=0;i<cart.getCartItems().size();i++){
                cartItemDtoTemp= cartItemMapper.toCartItemDto(cart.getCartItems().get(i));
                cartItemDtoList.add(cartItemDtoTemp);
            }
            cartDto.setItems(cartItemDtoList);
//            cartDto.addItem(cartItemDto);
            cartDto.totalCartPrice();
            ResponseEntity<CartDto> response = new ResponseEntity<>(cartDto, HttpStatus.CREATED);
            return response;
        }




        return null;
    }

    @DeleteMapping("{cartId}/deleteCartItem/{cartItemId}")
    public ResponseEntity<CartDto> deleteCartItem(@PathVariable(name="cartId") int cartId,@PathVariable(name="cartItemId") int cartItemid) {

        var cart=cartService.removeCartItem(cartId,cartItemid);
        CartItemDto  cartItemDtoTemp;
        if(cart!=null){

            var cartDto=new CartDto();
            cartDto.setId(cartId);
            List<CartItemDto> cartItemDtoList=cart.getCartItemDtos(cartItemMapper);
            cartDto.setItems(cartItemDtoList);
//            cartDto.addItem(cartItemDto);
            cartDto.totalCartPrice();
            ResponseEntity<CartDto> response = new ResponseEntity<>(cartDto, HttpStatus.NO_CONTENT);
            return response;
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<Void> updateCart(@PathVariable(name="cartId") int cartId) {
        if (cartService.deleteCart(cartId)) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }
}
