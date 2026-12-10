package com.royal.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.royal.bean.StudentBean;
import com.royal.dao.StudentDao;
import com.royal.util.StringUtils;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class InsertStudentServlet extends HttpServlet
{
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		System.out.println("InsertStudentServlet : doGet()");
	
		boolean flag = false;
		
		StudentBean sbean = new StudentBean();
		
		
		// Backend Validation
		response.setContentType("text/html");
		
		PrintWriter out = response.getWriter();
		
		String fullName	= request.getParameter("fullName");
		
		if(StringUtils.isValidString(fullName)) 
		{
			sbean.setFullName(fullName);
		}
		else 
		{
			flag = true;
			request.setAttribute("fullNameError", "<font color='red'>Please enter valid FullName.</font>");
		}
		
		String age	= request.getParameter("age");
		
		if(StringUtils.isValidString(age)) 
		{
			sbean.setAge(Integer.parseInt(age));
		}
		else 
		{
			flag = true;
			request.setAttribute("ageError", "<font color='red'>Please enter valid Age.</font>");
		}
		
		String course	= request.getParameter("course");
		
		if(StringUtils.isValidString(course)) 
		{
			sbean.setCourse(course);
		}
		else 
		{
			flag = true;
			request.setAttribute("courseError", "<font color='red'>Please enter valid Course.</font>");
		}

		String gender	= request.getParameter("gender");
		
		if(StringUtils.isValidString(gender)) 
		{
			sbean.setGender(gender);
		}
		else 
		{
			flag = true;
			request.setAttribute("genderError", "<font color='red'>Please enter valid Gender.</font>");
		}
		
		String hobby[]	= request.getParameterValues("hobby");
		
		if(hobby != null) 
		{
			sbean.setHobbies(hobby);
		}
		else 
		{
			flag = true;
			request.setAttribute("hobbyError", "<font color='red'>Please select Hobbies.</font>");
		}

		String dob	= request.getParameter("dob");
		
		if(StringUtils.isValidString(dob)) 
		{
			sbean.setDob(dob);
		}
		else 
		{
			flag = true;
			request.setAttribute("dobError", "<font color='red'>Please enter valid DOB.</font>");
		}
		
		String email	= request.getParameter("email");
		
		if(StringUtils.isValidString(email)) 
		{
			sbean.setEmail(email);
		}
		else 
		{
			flag = true;
			request.setAttribute("emailError", "<font color='red'>Please enter valid Email.</font>");
		}
		
		String mobile	= request.getParameter("mobile");
		
		if(StringUtils.isValidString(mobile)) 
		{
			sbean.setMobile(mobile);
		}
		else 
		{
			flag = true;
			request.setAttribute("mobileError", "<font color='red'>Please enter valid Mobile.</font>");
		}

		String address	= request.getParameter("address");
		
		if(StringUtils.isValidString(address)) 
		{
			sbean.setAddress(address);
		}
		else 
		{
			flag = true;
			request.setAttribute("addressError", "<font color='red'>Please enter valid Address.</font>");
		}
		
		
		// store sbean into request
		
		request.setAttribute("sbean", sbean);
		
		RequestDispatcher rd = null;
		
		if(flag) 
		{
			rd = request.getRequestDispatcher("studregi.jsp");
			
		} 
		else 
		{
			StudentDao studentDao = new StudentDao();
			
			int rowsAffected = studentDao.insertStudent(sbean);
			
			if (rowsAffected > 0) 
			{
				rd = request.getRequestDispatcher("ListStudentServlet");
			} 
			else 
			{
				rd = request.getRequestDispatcher("studregi.jsp");
			}
		}
		
		rd.forward(request, response);
		
//		out.println("FullName : "+ fullName+"<br>");
//		out.println("Age : "+ age+"<br>");
//		out.println("Course : "+ course+"<br>");
//		out.println("Gender : "+ gender+"<br>");
//		out.println("Hobbies : ");
//		for (int i = 0; i < hobby.length; i++) 
//		{
//			out.println("hobby["+ i +"] : " + hobby[i]+"<br>");
//		}
//		out.println("Dob : "+ dob+"<br>");
//		out.println("Email : "+ email+"<br>");
//		out.println("Mobile : "+ mobile+"<br>");
//		out.println("Address : "+ address+"<br>");
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		doGet(request, response);
	}
}