package ru.netology.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Comparator;

public class AviaSoulsTest {

    @Test
    public void shouldCompareTicketsByPrice() {
        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12);
        Ticket ticket2 = new Ticket("MSK", "SPB", 3000, 14, 16);

        Assertions.assertTrue(ticket1.compareTo(ticket2) > 0);
        Assertions.assertTrue(ticket2.compareTo(ticket1) < 0);
    }

    @Test
    public void shouldCompareEqualPriceTickets() {
        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12);
        Ticket ticket2 = new Ticket("MSK", "SPB", 5000, 14, 16);

        Assertions.assertEquals(0, ticket1.compareTo(ticket2));
    }

    @Test
    public void shouldSearchAndSortByPrice() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12);
        Ticket ticket2 = new Ticket("MSK", "SPB", 3000, 14, 16);
        Ticket ticket3 = new Ticket("MSK", "SPB", 7000, 8, 10);
        Ticket ticket4 = new Ticket("MSK", "KZN", 4000, 6, 9);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {ticket2, ticket1, ticket3};
        Ticket[] actual = manager.search("MSK", "SPB");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldSearchWhenNoTicketsFound() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12);
        Ticket ticket2 = new Ticket("MSK", "KZN", 4000, 6, 9);

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] expected = {};
        Ticket[] actual = manager.search("MSK", "NSK");

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldCompareByTime() {
        TicketTimeComparator comparator = new TicketTimeComparator();

        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12); // 2 часа
        Ticket ticket2 = new Ticket("MSK", "SPB", 3000, 14, 19); // 5 часов

        Assertions.assertTrue(comparator.compare(ticket1, ticket2) < 0);
        Assertions.assertTrue(comparator.compare(ticket2, ticket1) > 0);
    }

    @Test
    public void shouldCompareEqualTimeTickets() {
        TicketTimeComparator comparator = new TicketTimeComparator();

        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12); // 2 часа
        Ticket ticket2 = new Ticket("MSK", "SPB", 3000, 14, 16); // 2 часа

        Assertions.assertEquals(0, comparator.compare(ticket1, ticket2));
    }

    @Test
    public void shouldSearchAndSortByTime() {
        AviaSouls manager = new AviaSouls();
        Comparator<Ticket> comparator = new TicketTimeComparator();

        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12); // 2 часа
        Ticket ticket2 = new Ticket("MSK", "SPB", 3000, 14, 19); // 5 часов
        Ticket ticket3 = new Ticket("MSK", "SPB", 7000, 8, 9);  // 1 час
        Ticket ticket4 = new Ticket("MSK", "KZN", 4000, 6, 9);  // не подходит

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {ticket3, ticket1, ticket2}; // по возрастанию времени
        Ticket[] actual = manager.searchAndSortBy("MSK", "SPB", comparator);

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddAndFindAll() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("MSK", "SPB", 5000, 10, 12);
        Ticket ticket2 = new Ticket("MSK", "KZN", 4000, 6, 9);

        manager.add(ticket1);
        manager.add(ticket2);

        Ticket[] expected = {ticket1, ticket2};
        Ticket[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }
}