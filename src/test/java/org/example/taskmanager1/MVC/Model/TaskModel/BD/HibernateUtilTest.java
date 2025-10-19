package org.example.taskmanager1.MVC.Model.TaskModel.BD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class HibernateUtilTest {

    private static SessionFactory sessionFactory;

    @BeforeAll
    static void setUpAll() {
        // HibernateUtil уже должен быть инициализирован статическим блоком
        sessionFactory = HibernateUtil.getSessionFactory();
    }

    @AfterAll
    static void tearDownAll() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }

    @Test
    @DisplayName("Should create SessionFactory successfully")
    void shouldCreateSessionFactory() {
        // When & Then
        assertThat(sessionFactory).isNotNull();
        assertThat(sessionFactory.isClosed()).isFalse();
    }

    @Test
    @DisplayName("Should open session from SessionFactory")
    void shouldOpenSessionFromSessionFactory() {
        // When
        try (Session session = sessionFactory.openSession()) {
            // Then
            assertThat(session).isNotNull();
            assertThat(session.isOpen()).isTrue();
            assertThat(session.isConnected()).isTrue();
        }
    }

    @Test
    @DisplayName("Should return same SessionFactory instance")
    void shouldReturnSameSessionFactoryInstance() {
        // When
        SessionFactory anotherInstance = HibernateUtil.getSessionFactory();

        // Then
        assertThat(anotherInstance).isSameAs(sessionFactory);
    }

    @Test
    @DisplayName("Session should be able to begin and commit transaction")
    void shouldBeginAndCommitTransaction() {
        try (Session session = sessionFactory.openSession()) {
            // When
            var transaction = session.beginTransaction();

            // Then
            assertThat(transaction).isNotNull();
            assertThat(transaction.isActive()).isTrue();

            transaction.commit();
            assertThat(transaction.isActive()).isFalse();
        }
    }

    @Test
    @DisplayName("Should work with multiple sessions")
    void shouldWorkWithMultipleSessions() {
        // When
        try (Session session1 = sessionFactory.openSession();
             Session session2 = sessionFactory.openSession()) {

            // Then
            assertThat(session1).isNotSameAs(session2);
            assertThat(session1.isOpen()).isTrue();
            assertThat(session2.isOpen()).isTrue();
        }
    }

    @Test
    @DisplayName("Should have correct Hibernate properties")
    void shouldHaveCorrectHibernateProperties() {
        // When
        var properties = sessionFactory.getProperties();

        // Then - проверяем ключевые свойства
        assertThat(properties).isNotNull();
        assertThat(properties.get("hibernate.connection.driver_class"))
                .isEqualTo("org.h2.Driver");
        assertThat(properties.get("hibernate.dialect"))
                .isEqualTo("org.hibernate.dialect.H2Dialect");
    }

    @Test
    @DisplayName("Should close SessionFactory without errors")
    void shouldCloseSessionFactoryWithoutErrors() {
        // Given - создаем временный SessionFactory для этого теста
        SessionFactory tempFactory = null;
        try {
            var configuration = new org.hibernate.cfg.Configuration();
            configuration.setProperty("hibernate.connection.driver_class", "org.h2.Driver");
            configuration.setProperty("hibernate.connection.url", "jdbc:h2:mem:dbForTests;DB_CLOSE_DELAY=-1");
            configuration.setProperty("hibernate.connection.username", "postgres");
            configuration.setProperty("hibernate.connection.password", "ololopnmbzas32");
            configuration.setProperty("hibernate.dialect", "org.hibernate.dialect.H2Dialect");
            configuration.setProperty("hibernate.hbm2ddl.auto", "create-drop");

            tempFactory = configuration.buildSessionFactory();

            // When & Then
            assertThat(tempFactory.isClosed()).isFalse();
            SessionFactory finalTempFactory = tempFactory;
            assertDoesNotThrow(finalTempFactory::close);
            assertThat(tempFactory.isClosed()).isTrue();

        } finally {
            if (tempFactory != null && !tempFactory.isClosed()) {
                tempFactory.close();
            }
        }
    }
}
