package com.freelance.orders;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ForkJoinPool;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // Z2
        // Kategorie
        OrderType wordpress = OrderType.builder()
                .name("WordPress Development")
                .hourlyRate(150)
                .build();

        OrderType woocommerce = OrderType.builder()
                .name("WooCommerce Integration")
                .hourlyRate(180)
                .build();

        OrderType bugFix = OrderType.builder()
                .name("Bug Fixing")
                .hourlyRate(120)
                .build();

        // Zlecenia
        Order order1 = Order.builder()
                .clientName("Piekarnia Pączek")
                .description("Nowa strona WordPress")
                .deadline(LocalDate.of(2025, 11, 15))
                .estimatedHours(20)
                .orderType(wordpress)  // Przypisanie do kategorii
                .build();

        Order order2 = Order.builder()
                .clientName("Sklep Zoologiczny")
                .description("Naprawa motywu")
                .deadline(LocalDate.of(2025, 10, 30))
                .estimatedHours(5)
                .orderType(wordpress)
                .build();

        Order order3 = Order.builder()
                .clientName("E-sklep 24/7")
                .description("Integracja z BaseLinker")
                .deadline(LocalDate.of(2025, 12, 1))
                .estimatedHours(15)
                .orderType(woocommerce)
                .build();

        Order order4 = Order.builder()
                .clientName("TechStore")
                .description("Ustawienie bramki płatności")
                .deadline(LocalDate.of(2025, 11, 10))
                .estimatedHours(12)
                .orderType(woocommerce)
                .build();

        Order order5 = Order.builder()
                .clientName("Blog ProCamera")
                .description("Naprawa błędu 404")
                .deadline(LocalDate.of(2025, 10, 25))
                .estimatedHours(3)
                .orderType(bugFix)
                .build();

        // Dwustronna relacja - dodajemy zlecenia do kategorii
        wordpress.getOrders().add(order1);
        wordpress.getOrders().add(order2);
        woocommerce.getOrders().add(order3);
        woocommerce.getOrders().add(order4);
        bugFix.getOrders().add(order5);

        // Kolekcja wszystkich kategorii dla zlecen
        List<OrderType> orderTypes = new ArrayList<>();
        orderTypes.add(wordpress);
        orderTypes.add(woocommerce);
        orderTypes.add(bugFix);

        // Wypisanie wszystkich zlecen i kategorii
        System.out.println("WSZYSTKIE KATEGORIE I ZLECENIA");
        orderTypes.forEach(type -> {
            System.out.println("\n" + type);
            type.getOrders().forEach(order -> {
                System.out.println("  -> " + order);
            });
        });

        // Z3
        Set<Order> allOrders = orderTypes.stream()
                // flatMap laczy wszsytko w jeden strumien
                .flatMap(type -> type.getOrders().stream())
                // collect zbiera wszystkie elementy ze strumienia
                .collect(Collectors.toSet());

        System.out.println("\nWSZYSTKIE ZLECENIA (Set)");
        allOrders.forEach(order -> System.out.println(order));

        // Z4
        System.out.println("\nZLECENIA WordPress (posortowane po deadline)");
        allOrders.stream()
                .filter(order -> order.getOrderType().getName().equals("WordPress Development"))  // filtr po kategorii
                .sorted()  // sort po DEADLINE, wywolanie metody
                .forEach(order -> System.out.println(order));

        // Z5
        List<OrderDto> sortedDTO = allOrders.stream()
                .map(Order::toDto)
                .sorted()
                .toList();

        System.out.println("\nDTO posortowane po typie zlecenia");
        sortedDTO.forEach(dto -> System.out.println(dto));

        // Z6
        // Zapis
        try {
            FileOutputStream fileOut = new FileOutputStream("orders.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(orderTypes);
            out.close();
            fileOut.close();
            System.out.println("\nZapisano do pliku");
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Odczyt
        try {
            FileInputStream fileIn = new FileInputStream("orders.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            List<OrderType> loaded = (List<OrderType>) in.readObject();
            in.close();
            fileIn.close();

            System.out.println("\nOdczytano z pliku");
            loaded.forEach(type -> {
                System.out.println("\n" + type);
                type.getOrders().forEach(order -> System.out.println("  -> " + order));
            });

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }

        // Z7
        System.out.println("\nTest 1: Pula z 2 wątkami");
        testParallelProcessing(orderTypes, 2);

        System.out.println("\nTest 2: Pool z 4 wątkami");
        testParallelProcessing(orderTypes, 4);
    }

    private static void testParallelProcessing(List<OrderType> types, int threadCount) {
        ForkJoinPool pool = new ForkJoinPool(threadCount);

        try {
            pool.submit(() -> {
                types.parallelStream().forEach(type -> {
                    System.out.println("\n[" + Thread.currentThread().getName() + "] Przetwarzam: " + type.getName());

                    type.getOrders().forEach(order -> {
                        try {
                            Thread.sleep(500);  // symulacja pracy
                            System.out.println("  [" + Thread.currentThread().getName() + "] -> " + order.getClientName());
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    });
                });
            }).get();  // Czeka aż się skończy

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            pool.shutdown();  // zamykamy pule
        }
    }
}