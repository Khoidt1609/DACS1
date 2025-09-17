package dao;


import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import model.Customer;

import util.HibernateUtil;

public class CustomerDAO implements DAOInterface<Customer> {

	@Override
	public int insert(Customer customer) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.save(customer);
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

	@Override
	public int update(Customer customer) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.update(customer);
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

	@Override
	public int delete(Customer customer) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			Customer custToDelete = session.get(Customer.class, customer.getcID());
			if (custToDelete != null) {
				session.delete(custToDelete);
			}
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

	@Override
	public List<Customer> selectAll() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.createQuery("FROM Customer", Customer.class).list();
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	@Override
	public Customer selectById(String cID) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.get(Customer.class, cID);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public synchronized int getNextCustomerNumber() {
		
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			String prefix = "KH";
			
			Query<String> query = session.createNativeQuery("SELECT MAX(CAST(SUBSTRING(cID, " + (prefix.length() + 1)
					+ ") AS UNSIGNED)) FROM customer WHERE cID LIKE :prefix");
			query.setParameter("prefix", prefix + "%");
			Object result = query.uniqueResult();
			if (result != null) {
				return ((Number) result).intValue() + 1;
			} else {
				return 1; 
			}

					} catch (Exception e) {
			e.printStackTrace();
			return 1; 
		}
	}

	@Override
	public ArrayList<Customer> searchByCondition(String condition, String keyword) {
		List<Customer> results = new ArrayList<>();
		String hql = "";
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			switch (condition) {
			case "Mã":
				hql = "FROM Customer WHERE cID LIKE :keyword";
				break;
			case "Tên":
				hql = "FROM Customer WHERE fullName LIKE :keyword";
				break;
			case "Tuổi":
				try {
					int age = Integer.parseInt(keyword);
					hql = "FROM Customer WHERE age = :ageKeyword";
					Query<Customer> query = session.createQuery(hql, Customer.class);
					query.setParameter("ageKeyword", age);
					results = (ArrayList<Customer>) query.list();
					return (ArrayList<Customer>) results;
				} catch (NumberFormatException e) {
					// Nếu keyword không phải là số, không tìm thấy gì theo tuổi
					return new ArrayList<>();
				}
			case "Giới Tính":
				hql = "FROM Customer WHERE gender LIKE :keyword";
				break;
			case "SĐT":
				hql = "FROM Customer WHERE phoneNumber LIKE :keyword";
				break;
			case "CCCD":
				hql = "FROM Customer WHERE idCard LIKE :keyword";
				break;
			default:
				return new ArrayList<>(); // Trường hợp không hỗ trợ điều kiện
			}

			Query<Customer> query = session.createQuery(hql, Customer.class);
			if (!condition.equals("Tuổi")) { // Đã xử lý riêng cho Tuổi
			    query.setParameter("keyword", "%" + keyword + "%"); // Sử dụng LIKE cho tìm kiếm rộng hơn
			}
			results = (ArrayList<Customer>) query.list();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return (ArrayList<Customer>) results;
	}
}


