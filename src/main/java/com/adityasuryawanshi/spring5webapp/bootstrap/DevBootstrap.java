package com.adityasuryawanshi.spring5webapp.bootstrap;
import com.adityasuryawanshi.spring5webapp.author;
import com.adityasuryawanshi.spring5webapp.book;
import com.adityasuryawanshi.spring5webapp.repositories.authorrepositories;
import com.adityasuryawanshi.spring5webapp.repositories.bookrepositories;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

@Component
public class DevBootstrap implements ApplicationListener<ContextRefreshedEvent> {

    private authorrepositories authorRepository;
    private bookrepositories bookRepository;

    public DevBootstrap(authorrepositories authorRepository, bookrepositories bookRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
    }

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        initData();
    }

    private void initData() {
        // Eric Evans
        author eric = new author();
        eric.setFirstName("Eric");
        eric.setLastName("Evans");

        book ddd = new book();
        ddd.setTitle("Domain Driven Design");
        ddd.setIsbn("1234");
        ddd.setPublisher("Harper Collins");

        eric.getBooks().add(ddd);
        authorRepository.save(eric);
        bookRepository.save(ddd);

        // Rod Johnson
        author rod = new author();
        rod.setFirstName("Rod");
        rod.setLastName("Johnson");

        book noEJB = new book();
        noEJB.setTitle("J2EE Development Without EJB");
        noEJB.setIsbn("5678");
        noEJB.setPublisher("Wrox");

        rod.getBooks().add(noEJB);
        authorRepository.save(rod);
        bookRepository.save(noEJB);
    }
}