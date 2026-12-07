package com.screenplay.core.elements;

import org.openqa.selenium.By;

/**
 * The kind of locator an element is defined by. Each constant knows how to turn
 * its {@code content} into a Selenium {@link By}, so the element enums only need
 * to declare a type and a string, never build the {@code By} themselves.
 */
public enum SelectorType {

    ID {
        @Override
        public By by(String content) {
            return By.id(content);
        }
    },
    CSS {
        @Override
        public By by(String content) {
            return By.cssSelector(content);
        }
    },
    XPATH {
        @Override
        public By by(String content) {
            return By.xpath(content);
        }
    },
    CLASS_NAME {
        @Override
        public By by(String content) {
            return By.className(content);
        }
    },
    NAME {
        @Override
        public By by(String content) {
            return By.name(content);
        }
    };

    public abstract By by(String content);
}
