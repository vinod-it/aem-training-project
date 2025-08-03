package com.adobe.aem.training.core.servlets;


import com.adobe.aem.training.core.services.Activities;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.ServletResolverConstants;
import org.apache.sling.api.servlets.SlingSafeMethodsServlet;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;


import javax.servlet.Servlet;
import java.io.IOException;
import java.io.PrintWriter;

@Component(service = {Servlet.class}, // property attribute takes values in key-value pair so,
                                        //ServletResolverConstants.SLING_SERVLET_METHODS = key
                                        // HttpConstants.METHOD_GET = value
 property = { ServletResolverConstants.SLING_SERVLET_METHODS+"="+ HttpConstants.METHOD_GET, // this servlet resolves the GET call
             ServletResolverConstants.SLING_SERVLET_PATHS+"="+"/bin/training_project"// the output can be seen here (after 4502)
 })


//SlingSafeMethodsServlet, this class is getting used for http get method
// SlingAllMethodsServlet, for all remaining http methods (post,put,delete..)
public class ActivitesServletPathbase extends SlingSafeMethodsServlet {

    private static final long serialVersionUID = 1L; // should be always here while creating
                                                        // a OSGI servlet

    @Reference// this annotation is to call other services or components here
    private transient Activities activitiesServlet; // transient is used for security purpose


    @Override
    protected void doGet(final SlingHttpServletRequest request , final SlingHttpServletResponse response)throws SecurityException, IOException{

        PrintWriter out = response.getWriter();
       // out.println("Random activity servlet working");\
        response.setContentType("application/json");

       // we can get the ResourceResolver's object by request obj
        ResourceResolver resourceResolver = request.getResourceResolver();



        JsonObject jsonObject = new JsonObject(); // should belongs to com.google.Json
        jsonObject.addProperty("Random-activity",activitiesServlet.getRandomArray());
        jsonObject.addProperty("Resolver User id :",resourceResolver.getUserID());


        Gson gson =  new GsonBuilder().setPrettyPrinting().create();
        out.println(gson.toJson(jsonObject));
        response.flushBuffer();




    }
}
