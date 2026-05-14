import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class homework17 extends BaseTest {

    @Test
    public void AddNewFavoriteSongs() throws InterruptedException{
        navigatingToPage();
        provideEmail("andrey.klimov@testpro.io");
        providePassword("W*836553466485uh");
        clickOnLoginButton();
        Thread.sleep(2000);

        searchSong("pluto");
        Thread.sleep(5000);

        viewAllbtn();
        selectsong();

        clickAddtoBtn();
        Thread.sleep(2000);

        choosePlaylist("Test Fav Songs");
        Thread.sleep(2000);

        String expectedMsg = "Added 1 song into \"Test Fav Songs.\"";
        String actualMsg = getNotification();

        Assert.assertEquals(actualMsg, expectedMsg);


    }

    private String getNotification() {
        WebElement notification = driver.findElement(By.xpath("/html/body/div[2]/div"));
        return notification.getText();
    }

    private void choosePlaylist(String playlistName) {
        WebElement playlist = driver.findElement(By.xpath("//*[@id=\'songResultsWrapper\']/header/div[3]/div/section[1]/ul/li[5]"));
        playlist.click();
    }

    private void clickAddtoBtn() {
        WebElement addToBtn = driver.findElement(By.cssSelector("button.btn-add-to"));
        addToBtn.click();
    }

    private void selectsong() {
        WebElement songselected = driver.findElement(By.xpath("//*[@id='songResultsWrapper']/div/div/div[1]/table/tr/td[2]"));
        songselected.click();
    }

    private void viewAllbtn() {
        WebElement ViewAllbtnIcon = driver.findElement(By.xpath("//*[@id='searchExcerptsWrapper']/div/div/section[1]/h1/button"));
        ViewAllbtnIcon.click();

    }

    private void searchSong(String song) {
        WebElement searchfield = driver.findElement(By.xpath("//*[@id='searchForm']/input"));
        searchfield.click();
        searchfield.clear();
        searchfield.sendKeys(song);
    }
}
