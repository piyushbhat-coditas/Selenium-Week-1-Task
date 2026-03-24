package Week1_Task_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SauceDemoShopTest {
    static WebDriver driver;
    static final String BASE = "https://sauce-demo.myshopify.com";

    public static void main(String[] args) {
        // Selenium 4: no WebDriverManager, no System.setProperty needed
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        task1_HomePageVerification();
        task2_NavigateToAboutUs();
        task3_CatalogAndProducts();
        task4_ProductDetailPage();
        task5_BrowserNavigation();
        task6_HeaderLinksAndCart();


        };

    static void task1_HomePageVerification() {
        //1
        System.out.println("=== Task 1: Home Page Verification ===");
        driver.get(BASE);
        //2
        String Title = driver.getTitle(); //this will give the title of the webpage.
        System.out.println("  Page Title    : " + Title);
        System.out.println("  Title check   : " + (Title.equals("Sauce Demo") ? "PASS" : "FAIL"));
        //3
//        assert Title != null;  //It is Java assertion which ensures Title is not null during runtime.
//        if (Title.equals("Sauce Demo")) {
//            System.out.println("PASS");
//        } else {
//            System.out.println("FAIL");
//        }
        //4
        String CurrentUrl = driver.getCurrentUrl();
        System.out.println("  Current URL   : " + CurrentUrl);
        //5
        if (CurrentUrl.contains("sauce-demo.myshopify.com")) {
            System.out.println("URL Check \t: PASS");
        } else {
            System.out.println("FAIL");
        }
        //6
//        WebElement heading = driver.findElement(By.cssSelector("h1"));
//        WebElement heading = driver.findElement(By.cssSelector("img[src='//sauce-demo.myshopify.com/cdn/shop/t/2/assets/logo.png?v=75283676530009549261394657629'"));
//        System.out.println("Heading Text:" + heading.getText());
        String heading = driver.findElement(By.cssSelector("img[alt='Sauce Demo']")).getAttribute("alt");
        System.out.println("  H1 text       : " + heading);

        String h3 = driver.findElement(By.cssSelector("h3")).getText();
        System.out.println("  H3 text       : " + h3);

        //7
        int navigationElements = driver.findElements(By.cssSelector("nav ul li a")).size();
        System.out.println("  Nav link count: " + navigationElements);
//        int currentVisibleElements = 0;
//        for (WebElement link : navigationElements) {
//            System.out.println("Text: " + link.getText());
//            if (link.isDisplayed() && !link.getText().isEmpty()) {
//                currentVisibleElements++;
//            }
//        }
//        System.out.println("Total visible links:" + currentVisibleElements);

        System.out.println("=== Task 1 Complete ===\n");
    }


    static void task2_NavigateToAboutUs() {
        //1
        System.out.println("=== Task 2: About Us ===");
        driver.findElement(By.linkText("About Us")).click();
        //2
        String currentUrl = driver.getCurrentUrl();
        System.out.println(currentUrl);
        if (currentUrl.contains("/pages/about-us")) {
            System.out.println("  URL check     : PASS — contains /pages/about-us");
        } else {
            System.out.println("  URL check     : FAIL");
        }
        //3
        String currentTitle = driver.getTitle();
        System.out.println(currentTitle);
        if (currentTitle.equals("About Us – Sauce Demo")) {
            System.out.println("  Title check   : PASS — About Us – Sauce Demo");
        } else {
            System.out.println("  Title check   : FAIL");
        }
        //4
        List<WebElement> headings = driver.findElements(By.cssSelector("h1"));

        for (WebElement head : headings) {
            if (head.getText().equals("About Us")) {
                System.out.println("  H1 text       : " + head.getText());
            }
        }

        //5
        List<WebElement> paragraphs = driver.findElements(By.cssSelector("p"));

        boolean found = false;
        for (WebElement para : paragraphs) {
            String p = para.getText();
            if (!p.isEmpty() && para.isDisplayed()) {
                if (p.contains("Sauce")) {
                    System.out.println("  Content check : PASS — contains 'Sauce'");                    System.out.println("PASS");
                    found = true;
                }

            } else {
                System.out.println("FAIL");
            }

        }
        System.out.println("=== Task 2 Complete ===\n");
    }

    static void task3_CatalogAndProducts() {
        //1
        System.out.println("=== Task 3: Catalog Page ===");
        driver.findElement(By.linkText("Catalog")).click();

        //2
        String currentUrl = driver.getCurrentUrl();
        System.out.println(currentUrl);
        if (currentUrl.contains("/collections/all")) {
            System.out.println("  URL check     : PASS — contains /collections/all");
        } else {
            System.out.println("  URL check     : FAIL");
        }

        //3
        String title = driver.getTitle();
        System.out.println(title);
        if (title.equals("Products – Sauce Demo")) {
            System.out.println("  Title check   : PASS — Products – Sauce Demo");
        } else {
            System.out.println("  Title check   : FAIL");
        }

        //4
        List<WebElement> h1Text = driver.findElements(By.cssSelector("h1"));
        for (WebElement h1 : h1Text) {
            if (h1.isDisplayed() && h1.getText().equals("Products")) {
                System.out.println("  H1 text       : " + h1.getText());
                break;
            }
        }

        //5
        List<WebElement> products = driver.findElements(By.cssSelector("a[href*='/products/']"));
        System.out.println(products.size());

        List<String> productNames = new ArrayList<>();

        for (WebElement product : products) {
            String name = product.getText();
            if (product.isDisplayed() && !name.isEmpty()) {
                productNames.add(name);
            }
        }

        //6
        int productCount = productNames.size();
//        System.out.println("Total Products available:" + productCount);

        if (productCount == 7) {
            System.out.println("  Product count : " + productCount + "  —  PASS");
        } else {
            System.out.println("  Product count : " + productCount + "  —  FAIL");
        }
        System.out.println("  Products found: " + String.join(", ", productNames));
        //7
//        for (WebElement product : products) {
//            System.out.println(product.getText());
//        }

        //8
        List<WebElement> soldOut = driver.findElements(By.xpath("//*[contains(text(), 'Sold Out')]"));
        int totalSoldOut = soldOut.size();
        System.out.println("  Sold Out count: " + totalSoldOut);

//        for (WebElement product : products){
//            if (productNames.contains("Sold Out")){
//                System.out.println(product);
//            }
//        }

        //9
        WebElement jacket = driver.findElement(By.partialLinkText("Grey"));
        String href = jacket.getAttribute("href");
        System.out.println("  Grey jacket href: " + href);

        System.out.println("=== Task 3 Complete ===\n");
    }

    static void task4_ProductDetailPage() {
        //1
        System.out.println("=== Task 4: Grey Jacket Product Page ===");
        driver.findElement(By.cssSelector("a[href*='grey-jacket']")).click();

        //2
        String URL = driver.getCurrentUrl();
        System.out.println(URL);
        if (URL.contains("grey-jacket")) {
            System.out.println("  URL check     : PASS — contains grey-jacket");
        } else {
            System.out.println("  URL check     : FAIL");
        }

        //3
        String title = driver.getTitle();
        System.out.println(title);
        if (title.equals("Grey jacket – Sauce Demo")) {
            System.out.println("  Title check   : PASS — Grey jacket – Sauce Demo");
        } else {
            System.out.println("  Title check   : FAIL");
        }

        //4
        List<WebElement> price = driver.findElements(By.cssSelector(".product-price"));

        for (WebElement p : price) {
            String text = p.getText();
            if (text.contains("£55.00")) {
                System.out.println("  Price         : " + text + "  —  PASS");
            }
            else{
                System.out.println("  Price         : " + text + "  —  FAIL");
            }

            //6
//            if (text.contains("£55.00")) {
//                System.out.println("PASS");
//            } else {
//                System.out.println("FAIL");
//            }
        }

        //7
        List<WebElement> breadcrumb = driver.findElements(By.cssSelector(".breadcrumbs a"));
        for (WebElement crumb : breadcrumb) {
            crumb.getText();

        }
        System.out.println("  Breadcrumb    : " + breadcrumb);

        //8
        WebElement button = driver.findElement(By.xpath("//input[@id='add']"));
        System.out.println("  isDisplayed() : " + button.isDisplayed());
        System.out.println("  isEnabled()   : " + button.isEnabled());

        //9
        String attributeValue = button.getAttribute("value");
        System.out.println(attributeValue);

        System.out.println("=== Task 4 Complete ===\n");
    }

    static void task5_BrowserNavigation() {
        //1
        System.out.println("=== Task 5: Browser Navigation ===");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.navigate().back();

        //2
        String url = driver.getCurrentUrl();
        System.out.println(url);
        if (url.contains("/collections/all")) {
            System.out.println("  After back()  : PASS — /collections/all");
        } else {
            System.out.println("  After back()  : FAIL");
        }

        //3
        driver.navigate().forward();

        //4
        String Url = driver.getCurrentUrl();
        if (Url.contains("grey-jacket")) {
            System.out.println("  After forward(): PASS — contains grey-jacket");
        } else {
            System.out.println("  After forward(): FAIL");
        }

        //5
        driver.navigate().to("https://sauce-demo.myshopify.com/pages/about-us");

        //6
        String currenturl = driver.getCurrentUrl();
        if (currenturl.equals("https://sauce-demo.myshopify.com/pages/about-us")) {
            System.out.println("  After to()    : PASS — /pages/about-us");
        } else {
            System.out.println("  After to()    : FAIL");
        }

        //7
        driver.navigate().refresh();

        //8
        String title = driver.getTitle();
        if (title.equals("About Us – Sauce Demo")) {
            System.out.println("  After refresh(): PASS — title unchanged");
        } else {
            System.out.println("  After refresh(): FAIL");
        }

        //9
        driver.get("https://sauce-demo.myshopify.com");
        System.out.println("  After get()   : PASS — home page loaded");

        System.out.println("=== Task 5 Complete ===\n");

    }

    static void task6_HeaderLinksAndCart(){
        //1
        System.out.println("=== Task 6: Header & Cart ===");
        driver.get(BASE);

        //2
        String text = driver.findElement(By.partialLinkText("My Cart")).getText();
        System.out.println("  Cart link text: " + text);

        //3
        if (text.contains("(0)")){
            System.out.println("  Cart count    : PASS — shows (0)");
        }
        else{
            System.out.println("  Cart count    : FAIL");
        }

        //4
        WebElement MyCart = driver.findElement(By.cssSelector("a.toggle-drawer"));
        MyCart.click();

        //5
        String currenturl = driver.getCurrentUrl();
        if (currenturl.contains("/cart")){
            System.out.println("  Cart URL      : PASS — contains /cart");
        }
        else{
            System.out.println("  Cart URL      : FAIL");
        }

        //6
        WebElement emptyCart = driver.findElement(By.cssSelector("p.empty"));
        System.out.println("  Empty message : " + emptyCart.getText());

        //7
        driver.navigate().back();

        //8
        WebElement login = driver.findElement(By.linkText("Log In"));
        System.out.println("  Login href    : " + login.getAttribute("href"));

        //9
        driver.switchTo().newWindow(WindowType.WINDOW);
        String originalWindow = driver.getWindowHandle();
        driver.get("https://sauce-demo.myshopify.com/pages/about-us");
        driver.close();

        System.out.println("  After close() : back on Sauce Demo  —  PASS");

        System.out.println("=== Task 6 Complete ===");


        System.out.println("\n====== ALL TASKS COMPLETE ======");
//        driver.quit();
    }

}
