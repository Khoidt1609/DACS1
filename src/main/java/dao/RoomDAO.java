package dao;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;

import model.Room;
import util.HibernateUtil;

public class RoomDAO implements DAOInterface<Room> {

	@Override
	public int insert(Room room) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.save(room);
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
	public int update(Room room) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			session.update(room);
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
	public int delete(Room room) {
		Transaction transaction = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			transaction = session.beginTransaction();
			Room roomToDelete = session.get(Room.class, room.getrID());
			if (roomToDelete != null) {
				session.delete(roomToDelete);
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
	public List<Room> selectAll() {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.createQuery("FROM Room", Room.class).list();
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	@Override
	public Room selectById(String rID) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.get(Room.class, rID);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public BigDecimal getPrice(String rID) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			Room room = session.get(Room.class, rID);
			if (room != null) {
				return room.getPrice();
			}
			return BigDecimal.ZERO;
		} catch (Exception e) {
			e.printStackTrace();
			return BigDecimal.ZERO;
		}
	}

	@Override
	public ArrayList<Room> searchByCondition(String condition, String keyword) {
		// TODO Auto-generated method stub
		return null;
	}

}
