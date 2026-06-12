package com.sist.model;

import com.sist.controller.Controller;
import com.sist.controller.RequestMapping;

import java.util.*;
import com.sist.dao.*;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@Controller
public class EmpModel {
	@RequestMapping("emp/list.do")
	public String emp_list(HttpServletRequest request,HttpServletResponse response)
	{
		List<EmpVO> lsit=EmpDAO.empListData();
		request.setAttribute("list", lsit);
		return "../emp/list.jsp";
	}
}
