package com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.repository;

import com.example.SPRING_BOOT_REST_API_CRUD_JPA_ORACLE.domain.model.entity.User;
import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
    @PersistenceContext
    protected EntityManager entityManager;

    @Override
    public User create(User user) throws Exception {
        entityManager.persist(user);
        return user;
    }

    @Override
    public User edit(User user) throws Exception {
        entityManager.merge(user);
        return user;
    }

    @Override
    public void remove(User user) throws Exception {
        entityManager.remove(user);
    }

    @Override
    public User findById(Long id) throws Exception {

        // User user = entityManager.find(User.class, id);

        User user = null;

        try {
            CriteriaBuilder cb = entityManager.getCriteriaBuilder();
            CriteriaQuery<User> cq = cb.createQuery(User.class);
            Root<User> root = cq.from(User.class);

            cq.select(root);

            cq.where(cb.equal(root.get("id"), id));

            Query query = entityManager.createQuery(cq);

            user = (User) query.getSingleResult();

        } catch (NoResultException e) {
            return user;

        } catch (NonUniqueResultException e) {
            throw e;
        }

        return user;
    }

    @Override
    public List<User> findAll() throws Exception {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery criteriaQuery = criteriaBuilder.createQuery(User.class);
        Root<User> userRoot = criteriaQuery.from(User.class);

        criteriaQuery.select(userRoot);
        Query query = entityManager.createQuery(criteriaQuery);

        List<User> users = query.getResultList();
        return users;
    }
}
