package com.adobe.aem.training.core.models;

import com.day.cq.wcm.api.Page;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.Optional;

import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

@Model(adaptables = SlingHttpServletRequest.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class BreadcrumbModel {

    @Inject
    @Optional
    private int startLevel = 0; // Default: start from /content

    @Inject @Optional
    private boolean showHidden = false;

    @Inject @Optional
    private boolean hideCurrent = false;

    @Inject @Optional
    private boolean disableShadowing = false;

    @Inject @Optional
    private String id; // HTML ID attribute

    @Inject
    private Page currentPage;

    public List<Page> getItems() {
        List<Page> items = new ArrayList<>();
        Page rootPage = currentPage.getAbsoluteParent(startLevel);

        // Traverse from startLevel to current page
        Page iterPage = rootPage;
        while (iterPage != null && !iterPage.equals(currentPage)) {
            if (showHidden || !isHiddenInNav(iterPage)) {
                items.add(iterPage);
            }
            iterPage = iterPage.getParent();
        }

        // Add current page if not hidden
        if (!hideCurrent && (!isHiddenInNav(currentPage) || showHidden)) {
            items.add(currentPage);
        }

        return items;
    }

    private boolean isHiddenInNav(Page page) {
        return page.getProperties().get("hideInNav", false);
    }

    // Getters for dialog properties
    public String getId() { return id; }
    public boolean isDisableShadowing() { return disableShadowing; }

}
