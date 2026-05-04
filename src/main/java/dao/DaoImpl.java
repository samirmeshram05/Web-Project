package dao;



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import entity.Student;
import factory.ConnectionFactory;


public  class DaoImpl implements StdDao {

	Connection con=ConnectionFactory.getcon();
	
	@Override
	public String addStudent(Student std) {
		
		try {
			
			String sql= "insert into student values(?,?,?,?,?)";
			
			System.out.println("sql  "+sql);
		
			PreparedStatement st = con.prepareStatement(sql);
			
			System.out.println("st  "+st);
			st.setInt(1, std.getId());
			st.setString(2,std.getName());
			st.setString(3,std.getEmail());
			st.setString(4,std.getCourse());
			st.setString(5,std.getTime());
			
			System.out.println("st2  "+st);
			int ex = st.executeUpdate();
			System.out.println(ex);
			if(ex>0) {
				System.out.println("successfully insert data");
			}
		} catch (Exception e) {
			
		e.printStackTrace();
		}
		return "execute ";
	}

	@Override
	public ArrayList<Student> getdata() {
		
		ArrayList<Student> stdlist= new ArrayList<>();		
		try {
			
			String sql = "select * from student order by id asc";			
			PreparedStatement st = con.prepareStatement(sql);
			
			ResultSet ex = st.executeQuery();
			
			while(ex.next()) {
				
				Student stu=new Student();
				
				stu.setId(ex.getInt("id"));
				stu.setName(ex.getString("name"));
				stu.setEmail(ex.getString("email"));
				stu.setCourse(ex.getString("course"));
				stu.setTime(ex.getString("time"));
				
				stdlist.add(stu);
			}	
		} catch (Exception e) {
			e.printStackTrace();
		}
		return stdlist;
	}

	/*@Override
	public Student searchStudent(Integer id)  {
		System.out.println("id dao"+ id);
		
		Student s=new Student();
		try {
		
			String sql = "select * from student where id=?";
			System.out.println("Sql is seraching");
			
			PreparedStatement ps = con.prepareStatement(sql);
			  ps.setInt(1,s.getId());
			  ResultSet rs = ps.executeQuery();
				
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				s.setCourse(rs.getString("course"));
				s.setTime(rs.getString("time"));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return s;
	}*/
	
	@Override
	public Student searchStudent(Integer id) {

	    Student s = null;

	    try {
	        String sql = "select * from student where id=?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, id);

	        ResultSet rs = ps.executeQuery();

	        // ✅ MUST check this
	        if (rs.next()) {

	            s = new Student();

	            s.setId(rs.getInt("id"));
	            s.setName(rs.getString("name"));
	            s.setEmail(rs.getString("email"));
	            s.setCourse(rs.getString("course"));
	            s.setTime(rs.getString("time"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return s;
	}

	public String updateStudent(Student std) {

	    try {
	        String sql = "update student set name=?, email=?, course=?, time=? where id=?";
	        
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, std.getName());
	        ps.setString(2, std.getEmail());
	        ps.setString(3, std.getCourse());
	        ps.setString(4, std.getTime());
	        ps.setInt(5, std.getId());

	        int i = ps.executeUpdate();

	        System.out.println("Rows updated: " + i);

	        if (i > 1) {
	            return "success";
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return "fail";
	}

	@Override
	public String deleteStudent(Integer id) {
		  try {
		        String sql = "delete from student where id=?";
		        
		        PreparedStatement ps = con.prepareStatement(sql);
		        ps.setInt(1, id);

		        int i = ps.executeUpdate();

		        System.out.println("Rows deleted: " + i);

		        if (i > 0) {
		            return "success";
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		    }

		    return "fail";
	}
	
	public ArrayList<Student> searchByName(String name) {

	    ArrayList<Student> list = new ArrayList<>();

	    try {
	        String sql = "select * from student where name like ?";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, "%" + name + "%");

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            Student s = new Student();

	            s.setId(rs.getInt("id"));
	            s.setName(rs.getString("name"));
	            s.setEmail(rs.getString("email"));
	            s.setCourse(rs.getString("course"));
	            s.setTime(rs.getString("time"));

	            list.add(s);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}

}
