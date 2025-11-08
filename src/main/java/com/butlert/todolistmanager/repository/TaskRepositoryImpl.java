package com.butlert.todolistmanager.repository;

import com.butlert.todolistmanager.entity.Task;
import com.butlert.todolistmanager.utils.JpaUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;


import java.util.List;
import java.util.Optional;

public class TaskRepositoryImpl implements TaskRepository {

    private final EntityManagerFactory emf = JpaUtil.getEmf();

    @Override
    public Task addTask(Task taskToAdd) {
        if (taskToAdd == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(taskToAdd);
            tx.commit();
            return taskToAdd;
        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean deleteTask(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("ID cannot be null");
        }

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Task managed = em.find(Task.class, id);
            if (managed == null) {
                tx.commit();
                return false;
            }
            em.remove(managed);
            tx.commit();
            return true;
        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }

    @Override
    public List<Task> getAllTasks() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery(
                            "select t from Task t " +
                                    "join fetch t.taskCategory " +
                                    "order by t.id", Task.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public Optional<Task> findTaskById(Integer id) {
        if (id == null) {
            throw new IllegalArgumentException("id cannot be null");
        }

        EntityManager em = emf.createEntityManager();
        try {
            List<Task> result = em.createQuery(
                            "select t from Task t " +
                                    "join fetch t.taskCategory " +
                                    "where t.id = :id", Task.class)
                    .setParameter("id", id)
                    .getResultList();
            return result.stream().findFirst();
        } finally {
            em.close();
        }
    }

    public Task update(Task task) {
        if (task == null) {
            throw new IllegalArgumentException("Task cannot be null");
        }

        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Task managed = em.merge(task);
            tx.commit();
            return managed;
        } catch (RuntimeException ex) {
            if (tx.isActive()) tx.rollback();
            throw ex;
        } finally {
            em.close();
        }
    }
}
