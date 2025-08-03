package com.adobe.aem.training.core.models;

import com.adobe.aem.training.core.beans.Card;
import org.apache.commons.lang3.StringUtils;
import org.apache.sling.api.resource.Resource;
import org.apache.sling.api.resource.ValueMap;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;

import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Model(adaptables = Resource.class, defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class NestedListOfCardModel {

    @ChildResource
    private Resource cards;


    // Initializing List of bean class(ListOfCard)
    private List<Card> cardList;



    // steps to implement multi-fields component in sling model
    // 1. Get the multi-filed data in a sling model
    // 2. Store the data in java bean class
    // 3. Send the data back to the HTL/Sightly and render it using Sly attributes

    @PostConstruct
    protected void init(){
        cardList = new ArrayList<>();
        if(cards != null){
            cards.listChildren().forEachRemaining(item -> {

                // we are reteriving the data from item0, item1...
                ValueMap valuemap = item.getValueMap();
                String image = valuemap.get("image", StringUtils.EMPTY);
                String fullname =  valuemap.get("fullname", StringUtils.EMPTY);
                String description = valuemap.get("description", StringUtils.EMPTY);

                List<String> fooditemList = new ArrayList<>();

                Resource fooditemResource = item.getChild("fooditems");

                if(fooditemResource !=null){
                    fooditemResource.listChildren().forEachRemaining(child ->{

                        ValueMap childValue = child.getValueMap();
                        String fooditem = childValue.get("fooditem", StringUtils.EMPTY);
                        fooditemList.add(fooditem);
                    });
                }

                //storing the data in java bean
                Card listcards = new Card(image,fullname,description,fooditemList);

                // add card to List
                cardList.add(listcards);

            });

        }
    }


    public List<Card> getCardList() {
        return cardList;
    }
}