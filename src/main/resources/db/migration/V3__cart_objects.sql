


alter table cart_items
    drop foreign key cart_items___fk_cart;

alter table cart_items
    drop foreign key cart_items___product_fk;

alter table cart_items
    drop primary key;

drop index cart_items___product_fk on cart_items;


alter table cart_items
    add id int auto_increment
        primary key;



alter table cart_items
    add constraint cart_items___carts_fk
        foreign key (cart_id) references cart (id);



alter table cart_items
    add constraint cart_items___products_fk
        foreign key (product_id) references products (id);



