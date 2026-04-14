package org.example.session08_bai2.config;



import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;


public class AppInitializer implements WebApplicationInitializer {

    @Override
    public void onStartup(ServletContext servletContext) throws ServletException {


        AnnotationConfigWebApplicationContext context =
                new AnnotationConfigWebApplicationContext();
        context.register(WebConfig.class);


        DispatcherServlet dispatcher = new DispatcherServlet(context);


        ServletRegistration.Dynamic registration =
                servletContext.addServlet("dispatcher", dispatcher);

        registration.setLoadOnStartup(1);
        registration.addMapping("/");
    }
}
