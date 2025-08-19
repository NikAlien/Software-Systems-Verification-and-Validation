package org.example.pages;

import net.thucydides.core.annotations.DefaultUrl;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import net.serenitybdd.core.pages.WebElementFacade;

import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import net.serenitybdd.core.annotations.findby.FindBy;

import net.thucydides.core.pages.PageObject;

import java.util.List;

//@DefaultUrl("http://en.wiktionary.org/wiki/Wiktionary")
@DefaultUrl("https://www.ubbcluj.ro/ro/")
public class DictionaryPage extends PageObject {

    @FindBy(className="ccc")
    private WebElementFacade searchTerms;

    @FindBy(className="gsc-search-button searchsubmit")
    private WebElementFacade lookupButton;

    public void enter_keywords(String keyword) {

        //searchTerms.type(keyword);
        searchTerms.typeAndEnter(keyword);
    }

    public void lookup_terms() {

        //lookupButton.click();
    }

    public List<String> getDefinitions() {

        WebElementFacade searchList = find(By.className("gsc-wrapper"));
       // return searchList.findElements(By.id("post-57228")).stream().map(element->element.getText()).collect(Collectors.toList());
        return searchList.findElements(By.className("gs-title")).stream().map(element->element.getText()).collect(Collectors.toList());

        /*
        WebElementFacade definitionList = find(By.tagName("ol"));
        return definitionList.findElements(By.tagName("li")).stream()
                .map( element -> element.getText() )
                .collect(Collectors.toList());
      */
    }

    public boolean getFailure() {
        WebElementFacade searchList = find(By.className("gsc-wrapper"));
        // return searchList.findElements(By.id("post-57228")).stream().map(element->element.getText()).collect(Collectors.toList());
        return !searchList.findElements(By.className("gs-snippet")).stream().map(element -> element.getText()).collect(Collectors.toList()).isEmpty();
    }

    public void sorting_lalaland_relevance(WebDriver driver) {
        WebElementFacade sortbutton = find(By.className("gsc-orderby"));
        evaluateJavascript("window.scrollBy(0, 500)");
        WebElementFacade currentoption = sortbutton.find(By.className("gsc-option-selector"));
        currentoption.click();

        WebElementFacade sortlist = find(By.className("gsc-option-menu"));
        sortlist.findElements(By.className("gsc-option-menu-item")).get(1).click();
    }

    public void sorting_lalaland_date(WebDriver driver) {
        WebElementFacade sortbutton = find(By.className("gsc-orderby"));
        evaluateJavascript("window.scrollBy(0, 500)");
        WebElementFacade currentoption = sortbutton.find(By.className("gsc-option-selector"));
        currentoption.click();

        WebElementFacade sortlist = find(By.className("gsc-option-menu"));
        sortlist.findElements(By.className("gsc-option-menu-item")).get(1).click();
    }
}