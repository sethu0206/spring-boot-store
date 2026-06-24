create table cart
(
    id           int auto_increment
        primary key,
    created_date date not null
);

create table cart_items
(
    cart_id    int    not null,
    quantity   int    not null,
    product_id bigint not null,
    constraint cart_items_pk
        primary key (cart_id, product_id),
    constraint cart_items___fk_cart
        foreign key (cart_id) references cart (id),
    constraint cart_items___product_fk
        foreign key (product_id) references products (id)
);

