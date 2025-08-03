package com.adobe.aem.training.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Default;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.PostConstruct;
import javax.inject.Inject;
import javax.inject.Named;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class CardModel {

    private static final Logger LOG = LoggerFactory.getLogger(CardModel.class);

    @ValueMapValue
    private String image;

    @ValueMapValue
    private String fullname;

    @ValueMapValue
    @Default(values = "Blank Description")
    private String description;


    @ValueMapValue
    @Named("sling:resourceType")
    private String resourceType;

    @PostConstruct
    protected void init() {
        LOG.debug("Initializing CardModel");

        if (fullname != null) {
            fullname = fullname.toUpperCase();
            LOG.debug("Updated full name: {}", fullname);
        }

        LOG.debug("Card image: {}", image);
        LOG.debug("Description: {}", description);
    }

    public String getImage() {
        return image;
    }

    public String getFullname() {
        return fullname;
    }

    public String getDescription() {
        return description;
    }

    public String getResourceType(){
        return resourceType;
    }
}





