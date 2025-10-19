package com.freelance.orders;

import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "orders")

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(exclude = "orderType")
@ToString(exclude = "orderType")
public class Order implements Serializable, Comparable<Order> {

    @Id
    @Builder.Default
    private UUID id = UUID.randomUUID();

    @Column(name = "client_name", nullable = false)
    private String clientName;

    private String description;

    private LocalDate deadline;

    @Column(name = "estimated_hours")
    private Integer estimatedHours;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_type_id", nullable = false)
    private OrderType orderType;

    public OrderDto toDto() {
        return OrderDto.builder()
                .clientName(clientName)
                .description(description)
                .deadline(deadline)
                .estimatedHours(estimatedHours)
                .orderTypeName(orderType.getName())
                .build();
    }

    @Override
    public int compareTo(Order other) {
        return this.deadline.compareTo(other.deadline);  // Sortujemy po deadline
    }
}
