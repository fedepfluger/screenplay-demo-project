package com.federico.screenplay.ui;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class DataTablesPage {

    public static final Target SEARCH_FIELD = Target.the("table search field")
            .located(By.id("dt-search-0"));

    public static final Target COLUMN_HEADERS = Target.the("table column headers")
            .located(By.cssSelector("table#example thead th"));

    public static final Target TABLE_ROWS = Target.the("table rows")
            .located(By.cssSelector("table#example tbody tr"));

    public static final Target AGE_CELLS = Target.the("Age column cells")
            .located(By.cssSelector("table#example tbody tr td:nth-child(4)"));
}
