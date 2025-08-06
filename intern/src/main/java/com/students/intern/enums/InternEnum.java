package com.students.intern.enums;

public enum InternEnum {
  ENROLLED("Student is currently enrolled"),
  GRADUATED("Student has graduated"),
  DROPPED("Student has dropped out"),
  APPLIED("Internship application submitted"),
  SELECTED("Internship selected"),
  COMPLETED("Internship completed"),
  REJECTED("Internship rejected");
  private final String description;
  InternEnum(String description) {
   this.description = description;
  }
  public String getDescription() {
   return description;
  }
 }


