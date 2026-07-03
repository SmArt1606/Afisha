package org.example;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MovieManagerTest {

    @Test
    public void shouldFindAllWhenEmpty() {
        MovieManager manager = new MovieManager();

        String[] expected = {};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldAddOneMovie() {
        MovieManager manager = new MovieManager();

        manager.add("Бладшот");

        String[] expected = {"Бладшот"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindAllInAddedOrder() {
        MovieManager manager = new MovieManager();

        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель «Белград»");

        String[] expected = {"Бладшот", "Вперёд", "Отель «Белград»"};
        String[] actual = manager.findAll();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenLessThanDefaultLimit() {
        MovieManager manager = new MovieManager();

        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель «Белград»");

        String[] expected = {"Отель «Белград»", "Вперёд", "Бладшот"};
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenEqualDefaultLimit() {
        MovieManager manager = new MovieManager();

        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель «Белград»");
        manager.add("Джентльмены");
        manager.add("Человек-невидимка");

        String[] expected = {
                "Человек-невидимка",
                "Джентльмены",
                "Отель «Белград»",
                "Вперёд",
                "Бладшот"
        };
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWhenMoreThanDefaultLimit() {
        MovieManager manager = new MovieManager();

        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель «Белград»");
        manager.add("Джентльмены");
        manager.add("Человек-невидимка");
        manager.add("Тролли. Мировой тур");
        manager.add("Номер один");

        String[] expected = {
                "Номер один",
                "Тролли. Мировой тур",
                "Человек-невидимка",
                "Джентльмены",
                "Отель «Белград»"
        };
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWithCustomLimit() {
        MovieManager manager = new MovieManager(3);

        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель «Белград»");
        manager.add("Джентльмены");
        manager.add("Человек-невидимка");

        String[] expected = {
                "Человек-невидимка",
                "Джентльмены",
                "Отель «Белград»"
        };
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindLastWithCustomLimitMoreThanMoviesCount() {
        MovieManager manager = new MovieManager(7);

        manager.add("Бладшот");
        manager.add("Вперёд");
        manager.add("Отель «Белград»");

        String[] expected = {
                "Отель «Белград»",
                "Вперёд",
                "Бладшот"
        };
        String[] actual = manager.findLast();

        Assertions.assertArrayEquals(expected, actual);
    }
}