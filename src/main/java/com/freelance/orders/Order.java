package com.freelance.orders;

import lombok.*;

import java.io.Serializable;
import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(exclude = "orderType")
@ToString(exclude = "orderType")
public class Order implements Serializable, Comparable<Order> {

    private String clientName;

    private String description;

    private LocalDate deadline;

    private Integer estimatedHours;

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
