package com.techforge.jdbc;
import java.sql.*;
/** DAO class: all SQL operations for the students table. */
public class StudentDAO {
 public void displayAll(){
  String sql="SELECT student_id,full_name,email,age,course FROM students ORDER BY student_id";
  try(Connection c=DBConnection.getConnection(); PreparedStatement ps=c.prepareStatement(sql); ResultSet rs=ps.executeQuery()){
   System.out.printf("%-8s %-22s %-28s %-5s %-18s%n","ID","NAME","EMAIL","AGE","COURSE");
   while(rs.next()) System.out.printf("%-8d %-22s %-28s %-5d %-18s%n",rs.getInt("student_id"),rs.getString("full_name"),rs.getString("email"),rs.getInt("age"),rs.getString("course"));
  }catch(SQLException e){error(e);}
 }
 public void add(int id,String name,String email,int age,String course){
  String sql="INSERT INTO students(student_id,full_name,email,age,course) VALUES(?,?,?,?,?)";
  try(Connection c=DBConnection.getConnection();PreparedStatement ps=c.prepareStatement(sql)){
   ps.setInt(1,id);ps.setString(2,name);ps.setString(3,email);ps.setInt(4,age);ps.setString(5,course);
   System.out.println(ps.executeUpdate()+" student row(s) inserted.");
  }catch(SQLException e){error(e);}
 }
 public void updateCourse(int id,String course){
  String sql="UPDATE students SET course=? WHERE student_id=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement ps=c.prepareStatement(sql)){
   ps.setString(1,course);ps.setInt(2,id);int n=ps.executeUpdate();System.out.println(n+" student row(s) updated.");
  }catch(SQLException e){error(e);}
 }
 public void delete(int id){
  String sql="DELETE FROM students WHERE student_id=?";
  try(Connection c=DBConnection.getConnection();PreparedStatement ps=c.prepareStatement(sql)){
   ps.setInt(1,id);System.out.println(ps.executeUpdate()+" student row(s) deleted.");
  }catch(SQLException e){error(e);}
 }
 static void error(SQLException e){System.out.println("SQL error: "+e.getMessage());}
}