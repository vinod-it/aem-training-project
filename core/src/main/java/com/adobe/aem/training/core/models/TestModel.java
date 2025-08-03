package com.adobe.aem.training.core.models;


import com.adobe.cq.wcm.core.components.models.Page;
import com.day.cq.wcm.api.PageManager;
import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.apache.sling.api.resource.Resource;

import javax.annotation.PostConstruct;


// we can use adaptables for Request and Resource as well.
// @Model(adaptables = {SlingHttpServletRequest.class, Resource.class}
@Model(adaptables = {Resource.class,SlingHttpServletRequest.class}, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class TestModel {

    // to check if the TestModel.class is working or not
    private static final Logger logger = LoggerFactory.getLogger(TestModel.class);

    // to access/inject any sightly global object
    @ScriptVariable
    private Page currentPage; // should always give same object name to variable

    @ScriptVariable
    private PageManager pageManager;

    @ScriptVariable
    private Resource resource;

    @ScriptVariable
    private ValueMap pageProperties;

    // to call ResourceResolver API, we use @SlingObject
    @SlingObject
    private ResourceResolver resourceResolver;


    @Self // It is used to call resource of adaptable which is used in 24th line with @Model
    private SlingHttpServletRequest request;

//    @Self    // can not use self 2 times
//    private Resource resources;


    @RequestAttribute
    private String link;


    @ResourcePath(path = "/content/aem_trainings/us/en/htl-practice-page")
    Resource resObj;

    @PostConstruct
    protected void init() {
        logger.debug("Sling test is working");
        if(currentPage != null){
            logger.debug("Current page path: {}", currentPage.getLastModifiedDate());
        }else{
            logger.warn("Current page path is null");
        }

        //logger.debug("Page manager : {}", pageManager.getContainingPage());
        logger.debug("Current resource path : {}",resource.getPath());
        logger.debug("Page properties : {}",pageProperties.get("jcr:title", StringUtils.EMPTY));
        Resource resolver = resourceResolver.getResource("/content/aem_trainings/us/en/custom-components-page/jcr:content/root/container/container/card");
         if(resolver != null){
             logger.debug("Resource Resolver path : {}",resolver.getPath());
         }else{
             logger.debug("Resource Resolver not working");
         }

        logger.debug("Resource resolver User : {}",resourceResolver.getUserID());
        logger.debug("Self Resource path : {}",request.getResource().getPath());

        logger.debug("Resource NAME : {}", resObj.getName());


        logger.debug("Request Attribute : {}",link);
        link = link.toUpperCase();

        }

        public String getLink(){
            return link;
        }
    }


