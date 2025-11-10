package com.base;

import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.imageio.ImageIO;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class Base_Class {

	public static WebDriver driver;
//1.LaunchBrowser	
	protected static void getBrowser(String browserName ) {
		try {
			if(browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			}else if(browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			}else if(browserName.equalsIgnoreCase("Edge")) {
				driver = new EdgeDriver();
			}
		} catch (Exception e) {
		Assert.fail("ERROR OCCURS DURING BROWSER LAUNCH");
		}
		driver.manage().window().maximize();
		
		}
	//2.GetUrl
	protected static void getUrl(String link) {
		try {
			driver.get(link);
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING GETTING URL");	
		}
	}
//	3.close Browser
	protected static void quitBrowser() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING BROWSER CLOSURE");	
		}
	}
// 4.Quit Browser	
	protected static void closeBrowser() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING BROWSER CLOSURE");	
		}
	}
	//5.SendKeys Method
	protected static void passInput(WebElement element,String value) {
		try {
			element.sendKeys(value);
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING SENDKEY METHOD");	
		}
	}
	//6.click Method
	protected static void clickElelement(WebElement element) {
		try {
			element.click();
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING CLICK ELEMENT");	
		}
	}
	//7.Drop down Method
	protected static void selectByValue(WebElement element,String value,String type) {
		try {
			Select select = new Select(element);
			if (type.equalsIgnoreCase("text")) {
				select.selectByVisibleText(value);
			}else if (type.equalsIgnoreCase("index")) {
				select.selectByIndex(Integer.parseInt(value));
			}else if (type.equalsIgnoreCase("value")) {
				select.selectByValue(value);
			}
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING SELECTING VALUE");	
		}
	}
	//8. De-Select Method
	protected static void DeselectByValue(WebElement element,String value,String type) {
		try {
			Select select = new Select(element);
			if (type.equalsIgnoreCase("text")) {
				select.deselectByVisibleText(value);
			}else if (type.equalsIgnoreCase("index")) {
				select.deselectByIndex(Integer.parseInt(value));
			}else if (type.equalsIgnoreCase("value")) {
				select.deselectByValue(value);
			}
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING DESELECTING VALUE");	
		}
	}
	//9.windowHandles
	protected static void handlesWindow( int num) {
		try {
			//Set<String> handles = driver.getWindowHandles();
			List<String> list =new ArrayList<String>(driver.getWindowHandles());
			driver.switchTo().window(list.get(num));
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING HANDLING WINDOWS");	
		}
	}
	//10.NavigateTo Method
	protected static void NavigateToMultiplePages(String url) {
	    try {
	        driver.navigate().to(url);

	    } catch (Exception e) {
	        Assert.fail("ERROR OCCURS DURING BROWSER NAVIGATION: " + e.getMessage());
	    }
	}
	//11. Navigate forward
	protected static void navigateForward() {
		try {
			 driver.navigate().forward();
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING FORWARD NAVIGATION");	
		}
	}
	
	//12. Navigate BACK
		protected static void navigateBack() {
			try {
				 driver.navigate().back();
			} catch (Exception e) {
				Assert.fail("ERROR OCCURS DURING BACK NAVIGATION");	
			}
		}
		
	//13. Navigate refresh
		protected static void navigateRefresh() {
			try {
				 driver.navigate().refresh();
			} catch (Exception e) {
				Assert.fail("ERROR OCCURS DURING REFRESH NAVIGATION");	
			}
		}
	//14. Get title
	protected static void getTitle() {
		try {
			driver.getTitle();
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING GET TITLE");	
		}
	}
	//15. Get current Url
	protected static void getCurrentUrl() {
		try {
			String currentUrl = driver.getCurrentUrl();
			System.out.println(currentUrl);
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING GET CURRENT URL");	
		}
	}
	//16.Get text
	protected static String getText(WebElement element) {
	    try {
	        String text = element.getText();
	        System.out.println("Element text: " + text);
	        return text;
	    } catch (Exception e) {
	        Assert.fail("ERROR OCCURS DURING GET TEXT: " + e.getMessage());
	        return null;
	    }
	}

	//17.Implicit Wait
	protected static void implicitWait(int seconds) {
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		} catch (Exception e) {
			Assert.fail("ERROR OCCURS DURING IMPLICIT WAIT CONDITION");	
		}
	}
	//18. Explicit Wait
		protected static void explicitWait(By locator, int sec, String conditionType) {
		    try {
		        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(sec));
		        
		        switch (conditionType.toLowerCase()) {
		            case "visible":
		                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		                break;
		            case "clickable":
		                wait.until(ExpectedConditions.elementToBeClickable(locator));
		                break;
		            case "present":
		                wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		                break;
		            case "selected":
		                wait.until(ExpectedConditions.elementToBeSelected(locator));
		                break;
		            default:
		                throw new IllegalArgumentException("Unsupported condition type: " + conditionType);
		        }

		    } catch (Exception e) {
		        Assert.fail("EXPLICIT WAIT FAILED [" + conditionType + "] for locator " + locator.toString() + ": " + e.getMessage());
		    }
		}

	//19. Snapshot Method
	protected static void snapMethods(String fileName) {
	    try {
	    	Date currentdate = new Date();
			System.out.println(currentdate);
			String datefile = currentdate.toString().replace(" ","_").replace(":","_");
//			File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
//			FileHandler.copy(screenshot, new File(".//screenshots//" + datefile + ".png"));
			
			Robot robot = new Robot();
			Rectangle fullimage = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
			BufferedImage desktopimage  = robot.createScreenCapture(fullimage);
			File desktopfile = new File (".//screenshots//" + datefile + fileName+".png");
			ImageIO.write(desktopimage,"png",desktopfile);
	    } catch (Exception e) {
	        Assert.fail("ERROR OCCURS DURING TAKING SNAPSHOT");
	    }
	}
	// 20. Robot
	protected static void keyboardActions() {
	    try {
	    	 Robot r = new Robot();	 		
     		r.keyPress(KeyEvent.VK_ENTER);
     		r.delay(1000);
     		r.keyRelease(KeyEvent.VK_ENTER);
	    } catch (Exception e) {
	        Assert.fail("ERROR OCCURS DURING KEYBOARD ACTION: " + e.getMessage());
	    }
	}
	
	// 21.Handle Alert
		protected static void handleAlert(String action) {
		    try {
		    	
		    	Alert alert = driver.switchTo().alert();
		    	if(action.equalsIgnoreCase("accept")) {
		    		alert.accept();
		    	}else if (action.equalsIgnoreCase("dismiss")) {
		    		alert.dismiss();
		    	}else {
		    		System.out.println("Alert text:" + alert.getText());
		    	}
		    	
		    } catch (Exception e) {
		        Assert.fail("ERROR OCCURS DURING ALERT: " + e.getMessage());
		    }
		}
	//22. Handle Frames
		protected static void handleFrame(String type, Object value) {
		    try {

		    	if(type.equalsIgnoreCase("index")) {
		    		driver.switchTo().frame((int)value);
		    	}else if (type.equalsIgnoreCase("id")) {
		    		driver.switchTo().frame((String)value);
		    	}else if (type.equalsIgnoreCase("element")) {
		    		driver.switchTo().frame((WebElement)value);
		    	}
		    	
		    } catch (Exception e) {
		        Assert.fail("ERROR OCCURS DURING SWITCH TO FRAMES");
		    }
		}
		//23. MOUSE ACTIONS
		 protected static void handleMouseAction(String actionType, WebElement element) {
		        try {
		            Actions actions = new Actions(driver);
		            switch (actionType.toLowerCase()) {
		                case "hover":
		                    actions.moveToElement(element).perform();
		                    break;
		                case "click":
		                    actions.click(element).perform();
		                    break;
		                case "doubleclick":
		                    actions.doubleClick(element).perform();
		                    break;
		                case "rightclick":
		                    actions.contextClick(element).perform();
		                    break;
		                case "clickandhold":
		                    actions.clickAndHold(element).perform();
		                    break;
		                case "release":
		                    actions.release(element).perform();
		                    break;
		                default:
		                    Assert.fail("Invalid mouse action type: " + actionType);
		            }
		        } catch (Exception e) {
		            Assert.fail("Error occurred during mouse action: " + e.getMessage());
		        }

		 }
		 //24. CHECKBOX
		 protected static void handleCheckbox(WebElement checkboxElement, boolean shouldBeChecked) {
			    try {
			        boolean isChecked = checkboxElement.isSelected();
			        if (shouldBeChecked && !isChecked) {
			            checkboxElement.click();
			        } else if (!shouldBeChecked && isChecked) {
			            checkboxElement.click();
			        }
			    } catch (Exception e) {
			        Assert.fail("Error handling checkbox: " + e.getMessage());
			    }
			}
       //25. isDisplayed
		 protected static void checkIsDisplayed(WebElement element) {
			    try {
			        if (!element.isDisplayed()) {
			            Assert.fail("Element is not displayed.");
			        }
			    } catch (Exception e) {
			        Assert.fail("Error during isDisplayed check: " + e.getMessage());
			    }
			}
      //26. isEnabled
		 protected static void checkIsEnabled(WebElement element) {
			    try {
			        if (!element.isEnabled()) {
			            Assert.fail("Element is not enabled.");
			        }
			    } catch (Exception e) {
			        Assert.fail("Error during isEnabled check: " + e.getMessage());
			    }
			}

      //27. isSelected	
		 protected static void checkIsSelected(WebElement element) {
			    try {
			        if (!element.isSelected()) {
			            Assert.fail("Element is not selected.");
			        }
			    } catch (Exception e) {
			        Assert.fail("Error during isSelected check: " + e.getMessage());
			    }
			}
     //28. Get options
		 protected static void printDropdownOptions(WebElement dropdownElement) {
			    try {
			        Select select = new Select(dropdownElement);
			        List<WebElement> options = select.getOptions();
			        System.out.println("Dropdown options:");
			        for (WebElement option : options) {
			            System.out.println(option.getText());
			        }
			    } catch (Exception e) {
			        Assert.fail("Error retrieving dropdown options: " + e.getMessage());
			    }
			}
    //29. Get Attribute
		 protected static String getAttributeValue(WebElement element, String attributeName) {
			    try {
			        return element.getAttribute(attributeName);
			    } catch (Exception e) {
			        Assert.fail("Error retrieving attribute '" + attributeName + "': " + e.getMessage());
			        return null;
			    }
			}
   //30.getFirstSelectedOption
		 protected static String getFirstSelectedOptionText(WebElement dropdownElement) {
			    try {
			        Select select = new Select(dropdownElement);
			        return select.getFirstSelectedOption().getText();
			    } catch (Exception e) {
			        Assert.fail("Error retrieving first selected option: " + e.getMessage());
			        return null;
			    }
			}
  //31.getAllSelectedOptions
		 protected static List<String> getAllSelectedOptionTexts(WebElement dropdownElement) {
			    try {
			        Select select = new Select(dropdownElement);
			        List<WebElement> selectedOptions = select.getAllSelectedOptions();
			        List<String> optionTexts = new ArrayList<>();
			        for (WebElement option : selectedOptions) {
			            optionTexts.add(option.getText());
			        }
			        return optionTexts;
			    } catch (Exception e) {
			        Assert.fail("Error retrieving all selected options: " + e.getMessage());
			        return null;
			    }
			}
        //32.Is multiple
		 protected static boolean isDropdownMultiple(WebElement dropdownElement) {
			    try {
			        Select select = new Select(dropdownElement);
			        return select.isMultiple();
			    } catch (Exception e) {
			        Assert.fail("Error checking if dropdown is multiple: " + e.getMessage());
			        return false;
			    }
			}
		 //33. JavaScriptExecutor Utilities
		    protected static void scrollToElement(WebElement element) {
		        try {
		            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
		        } catch (Exception e) {
		            Assert.fail("Scroll error: " + e.getMessage());
		        }
		    }

		    protected static void clickElementByJS(WebElement element) {
		        try {
		            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
		        } catch (Exception e) {
		            Assert.fail("JS click error: " + e.getMessage());
		        }
		    }

		    protected static void setValueByJS(WebElement element, String value) {
		        try {
		            ((JavascriptExecutor) driver).executeScript("arguments[0].value='" + value + "';", element);
		        } catch (Exception e) {
		            Assert.fail("JS set value error: " + e.getMessage());
		        }
		    }

		    protected static String getPageTitleByJS() {
		        try {
		            return ((JavascriptExecutor) driver).executeScript("return document.title;").toString();
		        } catch (Exception e) {
		            Assert.fail("JS get title error: " + e.getMessage());
		            return null;
		        }
		    }

		    protected static void scrollToBottom() {
		        try {
		            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
		        } catch (Exception e) {
		            Assert.fail("Scroll to bottom error: " + e.getMessage());
		        }
		    }

      //34.RadiButton
		    protected static void selectRadioButton(WebElement radioButton) {
		        try {
		            if (!radioButton.isSelected()) {
		                radioButton.click();
		            }
		        } catch (Exception e) {
		            Assert.fail("Error selecting radio button: " + e.getMessage());
		        }
		    }
		    
	 //35.Scroll up and down
		    protected static void scrollDown() {
		        try {
		            JavascriptExecutor js = (JavascriptExecutor) driver;
		            js.executeScript("window.scrollBy(0,500);"); // Scrolls down by 500 pixels
		        } catch (Exception e) {
		            Assert.fail("Error scrolling down: " + e.getMessage());
		        }
		    }

	//36.handleAlertWithSendKeys
		    protected static void handleAlertWithSendKeys(String inputText) {
		        try {
		            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		            wait.until(ExpectedConditions.alertIsPresent());
		            Alert alert = driver.switchTo().alert();
		            System.out.println("Alert text before input: " + alert.getText());
		            alert.sendKeys(inputText);
		            alert.accept();
		        } catch (Exception e) {
		            Assert.fail("ERROR OCCURS DURING ALERT SENDKEYS: " + e.getMessage());
		        }
		    }
		 private void demo() {
			// TODO Auto-generated method stub

		}
		 
}

