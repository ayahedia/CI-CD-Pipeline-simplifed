package com.sample.bean;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
public class EmployeeBeanTest {

	@Test
	public void testGetterSetter() {
		EmployeeBean employeeBean = new EmployeeBean();
		employeeBean.setName("name");
		assertEquals("Setter not returning right name", "name", employeeBean.getName());
	}

}
