package org.example.features.search;


import net.serenitybdd.junit.runners.SerenityParameterizedRunner;
import net.thucydides.core.annotations.Issue;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import net.thucydides.junit.annotations.Qualifier;
import net.thucydides.junit.annotations.UseTestDataFrom;
import org.example.steps.serenity.EndUserSteps;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import java.util.Objects;

@RunWith(SerenityParameterizedRunner.class)
@UseTestDataFrom("src/test/resources/WikiTestDataUBB.csv")
public class SearchByKeywordStoryDDT {
    @Managed(uniqueSession = true)
    public WebDriver webdriver;


    @Steps
    public EndUserSteps endUser;

    public String name;
    public String definition;
    public String sortBy;
    public String result;

    @Qualifier
    public String getQualifier() {
        return name;
    }


    @Issue("#WIKI-1")
    @Test
    public void searchWikiByKeywordTestDDT() {
        webdriver.manage().deleteAllCookies();
        switch (getSortBy()) {
            case "null":
                endUser.is_the_home_page();
                endUser.looks_for(getName());
                if (Objects.equals(getResult(), "failure"))
                    endUser.should_see_failure();
                else
                    endUser.should_see_definition(getDefinition());
                break;
            case "relevance":
                endUser.is_the_home_page();
                endUser.looks_for(getName());
                endUser.ballerinacappucina(webdriver);
                if (Objects.equals(getResult(), "failure"))
                    endUser.should_see_failure();
                else
                    endUser.should_see_definition(getDefinition());
                break;
            case "date":
                endUser.is_the_home_page();
                endUser.looks_for(getName());
                endUser.tungtungtungtungsahur(webdriver);
                if (Objects.equals(getResult(), "failure"))
                    endUser.should_see_failure();
                else
                    endUser.should_see_definition(getDefinition());
                break;
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDefinition() {
        return definition;
    }

    public void setDefinition(String definition) {
        this.definition = definition;
    }

    public String getSortBy() {
        return sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}
