package com.freelance.orders;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class OrderDto implements Comparable<OrderDto> {

    private String clientName;

    private String description;

    private LocalDate deadline;

    private Integer estimatedHours;

    private String orderTypeName;  // Tylko nazwa zamiast całego OrderType

    @Override
    public int compareTo(OrderDto other) {
        return this.orderTypeName.compareTo(other.orderTypeName);
    }
}
