package com.freelance.orders;

import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor // do zadania 6
@AllArgsConstructor
@EqualsAndHashCode(exclude = "orders") // zeby nie robic nieskonczonego wywolywania = stackoverflow
@ToString(exclude = "orders")
public class OrderType implements Serializable, Comparable<OrderType> {

    private String name;

    private int hourlyRate;

    @Builder.Default // Zeby nie wstawil nulla tylko new ArrayList - bo inaczej nie wywoła metody
    private List<Order> orders = new ArrayList<>();

    @Override
    public int compareTo(OrderType other) {
        return this.name.compareTo(other.name);
    }

}