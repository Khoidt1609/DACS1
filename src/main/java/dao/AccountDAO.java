package dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import model.Account;
import util.HashUtil;
import util.HibernateUtil;

public class AccountDAO {
	public int register(String account, String password) {
		if (isAccountExist(account)) {
            System.out.println("Tài khoản đã tồn tại: " + account);
            return -1;
        }
		 Transaction transaction = null;
         try (Session session = HibernateUtil.getSessionFactory().openSession()) {
             transaction = session.beginTransaction();
             Account newAccount = new Account(account, HashUtil.hashPassword(password));
             session.save(newAccount);
             transaction.commit();
             return 1;
         } catch (Exception e) {
             if (transaction != null) {
                 transaction.rollback();
             }
             e.printStackTrace();
             return 0;
         }
     
	}
	
	public boolean isAccountExist(String accountUsername) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Account> query = session.createQuery("FROM Account WHERE account = :username", Account.class);
            query.setParameter("username", accountUsername);
            return query.uniqueResult() != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false; 
        }
    }
	
	
	public boolean checkLogin(String accountUsername, String hashedPassword) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Account> query = session.createQuery("FROM Account WHERE account = :username AND password = :password", Account.class);
            query.setParameter("username", accountUsername);
            query.setParameter("password", hashedPassword); 
            return query.uniqueResult() != null;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
