package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class RadioTest {

    @Test
    void shouldHaveDefaultStationCount() {
        Radio radio = new Radio();

        Assertions.assertEquals(10, radio.getStationCount());
        Assertions.assertEquals(0, radio.getCurrentStation());
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @ParameterizedTest
    @CsvSource({
            "1",
            "5",
            "30"
    })
    void shouldSetStationCount(int stationCount) {
        Radio radio = new Radio(stationCount);

        Assertions.assertEquals(stationCount, radio.getStationCount());
        Assertions.assertEquals(0, radio.getCurrentStation());
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @ParameterizedTest
    @CsvSource({
            "30, 5, -1, 5",
            "30, 5, 0, 0",
            "30, 5, 1, 1",
            "30, 5, 28, 28",
            "30, 5, 29, 29",
            "30, 5, 30, 5",
            "5, 2, 4, 4",
            "5, 2, 5, 2",
            "1, 0, 1, 0"
    })
    void shouldSetCurrentStation(
            int stationCount,
            int initialStation,
            int station,
            int expected
    ) {
        Radio radio = new Radio(stationCount);
        radio.setCurrentStation(initialStation);

        radio.setCurrentStation(station);

        Assertions.assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 6",
            "10, 9, 0",
            "30, 0, 1",
            "30, 28, 29",
            "30, 29, 0",
            "5, 4, 0",
            "1, 0, 0"
    })
    void shouldSwitchToNextStation(
            int stationCount,
            int station,
            int expected
    ) {
        Radio radio = new Radio(stationCount);
        radio.setCurrentStation(station);

        radio.next();

        Assertions.assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "10, 5, 4",
            "10, 0, 9",
            "30, 1, 0",
            "30, 29, 28",
            "30, 0, 29",
            "5, 0, 4",
            "1, 0, 0"
    })
    void shouldSwitchToPreviousStation(
            int stationCount,
            int station,
            int expected
    ) {
        Radio radio = new Radio(stationCount);
        radio.setCurrentStation(station);

        radio.prev();

        Assertions.assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "50, 51",
            "99, 100",
            "100, 100"
    })
    void shouldIncreaseVolume(int volume, int expected) {
        Radio radio = new Radio();

        for (int i = 0; i < volume; i++) {
            radio.increaseVolume();
        }

        radio.increaseVolume();

        Assertions.assertEquals(expected, radio.getCurrentVolume());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 0",
            "1, 0",
            "50, 49",
            "100, 99"
    })
    void shouldDecreaseVolume(int volume, int expected) {
        Radio radio = new Radio();

        for (int i = 0; i < volume; i++) {
            radio.increaseVolume();
        }

        radio.decreaseVolume();

        Assertions.assertEquals(expected, radio.getCurrentVolume());
    }
}