import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework18 extends BaseTest {

    @Test
    public void playSong() throws InterruptedException {
        navigatingToPage();
        provideEmail("andrey.klimov@testpro.io");
        providePassword("W*836553466485uh");
        clickOnLoginButton();
        Thread.sleep(5000);

        clickNextSong();
        clickPlay();

        Assert.assertTrue(isSongPlaying(), "The song is not playing!");

    }
}
