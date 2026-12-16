package base;

import com.microsoft.playwright.*;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import utils.ConfigReader;

public class BrowserFactory {

    private static final Logger logger =
            LoggerFactory.getLogger(BrowserFactory.class);

    private static final ThreadLocal<Playwright> playwright =
            new ThreadLocal<>();

    private static final ThreadLocal<Browser> browser =
            new ThreadLocal<>();

    private static final ThreadLocal<BrowserContext> context =
            new ThreadLocal<>();

    private static final ThreadLocal<Page> page =
            new ThreadLocal<>();

    public static void initBrowser() {
        logger.info("Thread name: {} | Thread ID: {}",
                Thread.currentThread().getName(),
                Thread.currentThread().getId());

        String browserName = ConfigReader.get("browser");

        logger.info("Starting browser: {}", browserName);

        try {
            playwright.set(Playwright.create());

            BrowserType.LaunchOptions options =
                    new BrowserType.LaunchOptions()
                            .setHeadless(
                                    ConfigReader.getBoolean("headless")
                            )
                            .setSlowMo(
                                    ConfigReader.getInt("slow.mo")
                            );

            switch (browserName.toLowerCase()) {

                case "chromium":
                    browser.set(
                            playwright.get().chromium().launch(options)
                    );
                    break;

                case "firefox":
                    browser.set(
                            playwright.get().firefox().launch(options)
                    );
                    break;

                case "webkit":
                    browser.set(
                            playwright.get().webkit().launch(options)
                    );
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browserName
                    );
            }

            context.set(
                    browser.get().newContext(
                            new Browser.NewContextOptions()
                                    .setViewportSize(
                                            ConfigReader.getInt("viewport.width"),
                                            ConfigReader.getInt("viewport.height")
                                    )
                    )
            );

            page.set(context.get().newPage());

            page.get().setDefaultTimeout(
                    ConfigReader.getInt("timeout")
            );

            logger.info("Browser initialized");

        } catch (RuntimeException e) {

            try {
                closeBrowser();
            } catch (RuntimeException cleanupError) {
                e.addSuppressed(cleanupError);
            }

            throw e;
        }
    }

    public static Page getPage() {
        return page.get();
    }

    public static BrowserContext getContext() {
        return context.get();
    }

    public static Browser getBrowser() {
        return browser.get();
    }

    public static void closeBrowser() {

        try {

            if (context.get() != null) {
                context.get().close();
            }

        } finally {

            try {

                if (browser.get() != null) {
                    browser.get().close();
                }

            } finally {

                try {

                    if (playwright.get() != null) {
                        playwright.get().close();
                    }

                } finally {

                    page.remove();
                    context.remove();
                    browser.remove();
                    playwright.remove();

                    logger.info("Browser resources released");
                }
            }
        }
    }
}
