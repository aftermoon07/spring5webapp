package guru.springframework.didemo.services;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component // ➔ Puts this tracker into the warehouse
public class LifeCycleDemoBean implements InitializingBean, DisposableBean, BeanNameAware, BeanFactoryAware, ApplicationContextAware {

    public LifeCycleDemoBean() {
       // System.out.println("## 1. LIFECYCLE: I am the Constructor - The bean is born in memory!");
    }

    @Override
    public void setBeanName(String name) {
        //System.out.println("## 2. LIFECYCLE: My text name inside the warehouse is set to: " + name);
    }

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        //System.out.println("## 3. LIFECYCLE: Factory Awareness - I am connected to the main bean factory.");
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        //System.out.println("## 4. LIFECYCLE: Context Awareness - I can see the entire warehouse environment now.");
    }

    @PostConstruct
    public void postConstruct() {
    //    System.out.println("## 5. LIFECYCLE: @PostConstruct - Spring has fully built me, running my custom setup code now!");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
      //  System.out.println("## 6. LIFECYCLE: afterPropertiesSet - Properties are wired up, I am officially READY for work.");
    }

    @PreDestroy
    public void preDestroy() {
        //System.out.println("## 7. LIFECYCLE: @PreDestroy - The stop button was clicked! Running cleanup code right before I am killed...");
    }

    @Override
    public void destroy() throws Exception {
        //System.out.println("## 8. LIFECYCLE: destroy() - I am officially dead and removed from memory.");
    }

}