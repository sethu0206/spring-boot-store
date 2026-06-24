CREATE TABLE orders (
                                  id BIGINT auto_increment NOT NULL,
                                  customer_id BIGINT NOT NULL,
                                  total_price DECIMAL NOT NULL,
                                  status varchar(20) NOT NULL,
                                  created_at DATETIME NULL,
                                  CONSTRAINT orders_pk PRIMARY KEY (id),
                                  CONSTRAINT orders_users_FK FOREIGN KEY (customer_id) REFERENCES users(id)
);

-- store_api.order_items definition

CREATE TABLE order_items (
                                       id BIGINT auto_increment NOT NULL,
                                       order_id BIGINT NOT NULL,
                                       product_id BIGINT NULL,
                                       quantity INT NULL,
                                       total_price DECIMAL NULL,
                                       CONSTRAINT order_items_pk PRIMARY KEY (id),
                                       CONSTRAINT order_items_products_FK FOREIGN KEY (product_id) REFERENCES products(id),
                                       CONSTRAINT order_items_orders_FK FOREIGN KEY (order_id) REFERENCES orders(id)
)
