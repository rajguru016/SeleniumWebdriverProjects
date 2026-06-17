package com.framework.interfaces;

/**
 * Every Page Object must implement this interface.
 * This is how we apply Abstraction — we define what a page MUST do,
 * without saying HOW it does it. Each page decides that for itself.
 */
public interface IPage {

    /**
     * Returns true when the page is fully loaded and in the expected state.
     * Each concrete page class defines what "loaded" means for itself.
     */
    boolean isPageLoaded();

    /**
     * Returns the current browser page title.
     */
    String getPageTitle();
}