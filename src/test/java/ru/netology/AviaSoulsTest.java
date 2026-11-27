
package ru.netology;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AviaSoulsTest {

    // 1. Проверяем сравнение билетов по цене
    @Test
    public void shouldCompareTicketsByPrice() {
        Ticket cheap = new Ticket("MOW", "LED", 5000, 900, 1200);
        Ticket expensive = new Ticket("MOW", "LED", 8000, 1000, 1300);

        assertTrue(cheap.compareTo(expensive) < 0);
        assertTrue(expensive.compareTo(cheap) > 0);
        assertEquals(0, cheap.compareTo(
                new Ticket("MOW", "LED", 5000, 900, 1200)
        ));
    }

    // 2. Проверяем поиск и сортировку по цене
    @Test
    public void shouldSearchAndSortTicketsByPrice() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("MOW", "LED", 8000, 900, 1200);
        Ticket ticket2 = new Ticket("MOW", "LED", 5000, 1000, 1300);
        Ticket ticket3 = new Ticket("MOW", "LED", 7000, 1100, 1400);
        Ticket ticket4 = new Ticket("MOW", "KZN", 3000, 800, 1000);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        Ticket[] expected = {ticket2, ticket3, ticket1};
        Ticket[] actual = manager.search("MOW", "LED");

        assertArrayEquals(expected, actual);
    }

    // 3. Проверяем компаратор по времени перелёта
    @Test
    public void shouldCompareTicketsByFlightTime() {
        Ticket ticket1 = new Ticket("MOW", "LED", 5000, 900, 1300);
        Ticket ticket2 = new Ticket("MOW", "LED", 6000, 1000, 1200);

        TicketTimeComparator comparator = new TicketTimeComparator();

        assertTrue(comparator.compare(ticket1, ticket2) > 0);
        assertTrue(comparator.compare(ticket2, ticket1) < 0);
        assertEquals(0, comparator.compare(
                ticket1,
                new Ticket("MOW", "LED", 7000, 800, 1200)
        ));
    }

    // 4. Проверяем поиск и сортировку по времени перелёта
    @Test
    public void shouldSearchAndSortTicketsByFlightTime() {
        AviaSouls manager = new AviaSouls();

        Ticket ticket1 = new Ticket("MOW", "LED", 8000, 900, 1300);
        Ticket ticket2 = new Ticket("MOW", "LED", 5000, 1000, 1200);
        Ticket ticket3 = new Ticket("MOW", "LED", 7000, 1100, 1400);
        Ticket ticket4 = new Ticket("MOW", "KZN", 3000, 800, 1000);

        manager.add(ticket1);
        manager.add(ticket2);
        manager.add(ticket3);
        manager.add(ticket4);

        // Правильный порядок: 2 часа, 3 часа, 4 часа
        Ticket[] expected = {ticket2, ticket3, ticket1};

        Ticket[] actual = manager.searchAndSortBy(
                "MOW",
                "LED",
                new TicketTimeComparator()
        );

        assertArrayEquals(expected, actual);
    }

    // 5. Проверяем пустой результат поиска
    @Test
    public void shouldReturnEmptyArrayIfNoTicketsFound() {
        AviaSouls manager = new AviaSouls();

        manager.add(new Ticket("MOW", "LED", 5000, 900, 1200));

        Ticket[] actual = manager.search("MOW", "KZN");

        assertArrayEquals(new Ticket[0], actual);
    }
}
