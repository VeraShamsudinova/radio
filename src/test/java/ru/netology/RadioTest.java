package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class RadioTest {

    @Test
    void shouldHaveDefaultStationAndVolume() {
        Radio radio = new Radio();

        Assertions.assertEquals(0, radio.getCurrentStation());
        Assertions.assertEquals(0, radio.getCurrentVolume());
    }

    @ParameterizedTest
    @CsvSource({
            "-1, 5",
            "0, 0",
            "1, 1",
            "8, 8",
            "9, 9",
            "10, 5"
    })
    void shouldSetCurrentStation(int station, int expected) {
        Radio radio = new Radio();
        radio.setCurrentStation(5);

        radio.setCurrentStation(station);

        Assertions.assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "5, 6",
            "8, 9",
            "9, 0"
    })
    void shouldSwitchToNextStation(int station, int expected) {
        Radio radio = new Radio();
        radio.setCurrentStation(station);

        radio.next();

        Assertions.assertEquals(expected, radio.getCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 9",
            "1, 0",
            "5, 4",
            "9, 8"
    })
    void shouldSwitchToPreviousStation(int station, int expected) {
        Radio radio = new Radio();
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
