package com.adobe.aem.training.core.models;


import com.adobe.aem.training.core.services.Activities;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.OSGiService;
import org.osgi.resource.Resource;

import javax.annotation.PostConstruct;

@Model(adaptables = {Resource.class, SlingHttpServletRequest.class}, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class ActivitesModel {

    @OSGiService
    private Activities activitiesServies;

    private String randomActivites;

    @PostConstruct
    protected void inti(){
       randomActivites =  activitiesServies.getRandomArray();
    }

    public String getRandomActivites(){
        return randomActivites;
    }

}
