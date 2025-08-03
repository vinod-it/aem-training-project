package com.adobe.aem.training.core.services.impl;


import com.adobe.aem.training.core.models.CardModel;
import com.adobe.aem.training.core.models.TestModel;
import com.adobe.aem.training.core.services.Activities;
import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.metatype.annotations.AttributeDefinition;
import org.osgi.service.metatype.annotations.AttributeType;
import org.osgi.service.metatype.annotations.Designate;
import org.osgi.service.metatype.annotations.ObjectClassDefinition;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Random;

// @Component  To make a normal java class into OSGI Component
// "service = Activities.class" is to make OSGI Component a osgi service
// "immediate = true" it should be true always as it should not be lazy and start in once
@Component(service = Activities.class, immediate = true)
@Designate(ocd = ActivitiesImpt.Config.class)
public class ActivitiesImpt  implements Activities {

        private  String[] randomArray;

        private  int randomSeed;

    private static final Logger logger = LoggerFactory.getLogger(ActivitiesImpt.class);

    @ObjectClassDefinition(
            name = "Training Activities Configuration",
            description = "Configure Random Activity"
    )
    @interface Config {

        @AttributeDefinition(name = "List of Activities", description = "activities", type = AttributeType.STRING)
        String[] randomactivites() default {"Camping","Skiing","Swimming"};

        @AttributeDefinition (name = "Random seed", description = "random seed", type = AttributeType.STRING)
        int randomseed () default 20;
    }


    // private final int randomIndex = new Random().nextInt(randomArray.length);

      private final Random random = new Random();


      // Component lifecycle - modified (dynamic rebinding)



        public String getRandomArray(){
            int randomIndex = random.nextInt(randomArray.length);
            return randomArray[randomIndex];
        }


        @Activate // Life cycle of a OSGI component
        protected void activate(Config config){
            this.randomArray = config.randomactivites();
            this.randomSeed = config.randomseed();
            logger.debug("ActivitiesImpt Service has ACTIVATED with randomArray : [{}] " ,
                    String.join(" , ",this.randomArray));
            logger.debug(" Active Service life cycle working");
            logger.debug("Random seed : {}",randomSeed);
        }

        @Deactivate
        protected void deactivate(){
            logger.debug("Component is deactivate now...byy byy");
        }
}
