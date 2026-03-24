package pageobject;

import org.openqa.selenium.By;
import static keywords.WebUI.*;

public class LoginPO {

    //User name
    private By username = By.xpath("//input[@id='username']");

    //Password
    private By password = By.xpath("//input[@id='password']");

    //BtnLogin
    private By btnSubmit = By.xpath("//input[@id='kc-login']");

    public void clickUsername(){
        clickElement(username, 3);
    }

    public void setInputUsername(String textUsername){
        setText(username, textUsername);
    }

    public void clickPassword(){
        clickElement(password,3);
    }

    public void setInputPassword(String textPassword){
        setText(password, textPassword);
    }

    public MenuPO clickBtnSubmit() {
        clickElement(btnSubmit);
        return new MenuPO();
    }

}
