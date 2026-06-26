package org.teamcubation.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.teamcubation.entities.Post;
import org.teamcubation.entities.User;

import java.util.List;

public interface PostRepository extends JpaRepository<Post, Long> {

    @Query(nativeQuery = true, value = "select * from POST_TB p where p.contet = 'action'")
    Post findByTitleAndContentAction (String title);
}
