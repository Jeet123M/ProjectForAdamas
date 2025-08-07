package com.example.Adamas.dto;
//
//import lombok.AllArgsConstructor;
//import lombok.Data;
//import lombok.NoArgsConstructor;
//import java.util.List;
//
//@Data
//@AllArgsConstructor
//@NoArgsConstructor
//public class StudentResponseDto {
//    private List<String> successRecords;
//    private List<String> errorRecords;
//}


import java.util.List;

public class StudentResponseDto {
    private List<String> successRecords;
    private List<String> errorRecords;

    public StudentResponseDto() { }
    public StudentResponseDto(List<String> successRecords, List<String> errorRecords) {
        this.successRecords = successRecords;
        this.errorRecords = errorRecords;
    }
    public List<String> getSuccessRecords() { return successRecords; }
    public void setSuccessRecords(List<String> successRecords) { this.successRecords = successRecords; }
    public List<String> getErrorRecords() { return errorRecords; }
    public void setErrorRecords(List<String> errorRecords) { this.errorRecords = errorRecords; }
}

