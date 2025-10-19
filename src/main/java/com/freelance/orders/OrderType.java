package com.freelance.orders;

import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "order_types")

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(exclude = "orders") // zeby nie robic nieskonczonego wywolywania (stackoverflow error)
@ToString(exclude = "orders")
public class OrderType implements Serializable, Comparable<OrderType> {

    @Id
    @Builder.Default
    private UUID id = UUID.randomUUID();

    @Column(nullable = false)
    private String name;

    @Column(name = "hourly_rate", nullable = false)
    private int hourlyRate;

    @OneToMany(mappedBy = "orderType", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
    @Builder.Default // Zeby nie wstawil nulla tylko new ArrayList - bo inaczej nie wywoła metody
    private List<Order> orders = new ArrayList<>();

    @Override
    public int compareTo(OrderType other) {
        return this.name.compareTo(other.name);
    }

}