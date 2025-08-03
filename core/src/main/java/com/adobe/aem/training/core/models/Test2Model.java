package com.adobe.aem.training.core.models;


import com.day.cq.wcm.api.PageManager;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ScriptVariable;
import org.apache.sling.models.annotations.injectorspecific.Self;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;

@Model(adaptables = SlingHttpServletRequest.class,defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class Test2Model {

    @Self
    private SlingHttpServletRequest slingHttpServletRequest;

    @ScriptVariable
     PageManager pageManager;



    private String resPath;
    private String pgManager;

    @PostConstruct
    protected void init(){
        resPath = slingHttpServletRequest.getRequestPathInfo().getResourcePath();
        pgManager = pageManager.getClass().getName();
    }


    public String getResPath(){
        return resPath;
    }

    public String getPgManager(){
        return pgManager;
    }
}
