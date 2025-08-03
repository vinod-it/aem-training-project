package com.adobe.aem.training.core.servlets;

import com.adobe.aem.training.core.services.Activities;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.apache.sling.api.SlingHttpServletRequest;
import org.apache.sling.api.SlingHttpServletResponse;
import org.apache.sling.api.resource.ResourceResolver;
import org.apache.sling.api.servlets.HttpConstants;
import org.apache.sling.api.servlets.ServletResolverConstants;
import org.apache.sling.api.servlets.SlingAllMethodsServlet;
import org.apache.sling.servlets.annotations.SlingServletResourceTypes;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;
import org.osgi.service.component.propertytypes.ServiceDescription;

import javax.servlet.Servlet;
import java.io.IOException;
import java.io.PrintWriter;


@Component(service = {Servlet.class})
@SlingServletResourceTypes(
        resourceTypes = "aem_trainings/components/page",  // taken from /content/aem_training/us/en/assignment/jcr:resourceType
        methods = HttpConstants.METHOD_GET, // for get method , can work for POST method as well
        extensions = "txt"
)
@ServiceDescription("Resource type servlet for random activities")
public class ActivitiesServletResourcebase extends SlingAllMethodsServlet {


        private static final long serialVersionUID = 1L;


        @Reference
        private transient Activities activitiesServlet;


        @Override
        protected void doGet(final SlingHttpServletRequest request , final SlingHttpServletResponse response)throws SecurityException, IOException {

            PrintWriter out = response.getWriter();
            // out.println("Random activity servlet working");\
            response.setContentType("application/json");


            ResourceResolver resourceResolver = request.getResourceResolver();


            //String fname = request.getParameter("fname");



            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("Random-activity",activitiesServlet.getRandomArray());
            jsonObject.addProperty("Resolver User id ",resourceResolver.getUserID());

            //jsonObject.addProperty("First name is : ",fname);


            Gson gson = new Gson();
            out.println(gson.toJson(jsonObject));
            response.flushBuffer();




        }



}
