package org.teamcubation.service;

import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.teamcubation.entities.Post;
import org.teamcubation.repositories.PostRepository;

import java.util.List;

public class TesteDoteste {

    @Autowired
    private PostRepository postRepository;
    private GibiRepository gibiRepository;


    public void teste1(){
        teste();
        teste2();
    }

    @Transactional
    public void teste (){
        try {
            gibiRepository.save(null);
            postRepository.save(null);
            paralelepipedoRepository.save(null);
        } catch (InterruptedException e) {

        }
    }

    public void  teste2(){
        aRepository.save(null);
        bRepository.save(null);
        cRepository.save(null);
    }
}
