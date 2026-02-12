package com.rkt.app.convertor;

import com.rkt.app.exception.GeneralException;
import org.apache.commons.math3.util.Precision;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;

public class TaskExcelConvertor {
    private static final String[] headers = {
            "TASK ID",
            "USERNAME",
            "TASK DATE",
            "BILLABLE | NON BILLABLE",
            "TIME SPEND",
            "TASK TITLE",
            "TASK DESCRIPTION"
    };

    public static ByteArrayInputStream dataToExcel(String projectName, List<Object []> allTasksOfProject) {

        try {

            Workbook workbook = new XSSFWorkbook();

            Sheet sheet = workbook.createSheet(projectName);

            // **** CREATING HEADER ROW ****
            Row row = sheet.createRow(0);

            for(int i = 0 ; i < headers.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(headers[i]);
            }
            // =====================================

            // **** MAIN CONTENT ROWS ******

            int rowIndex = 1;
            for(Object [] obj : allTasksOfProject) {

                Row containtRow = sheet.createRow(rowIndex);
                rowIndex++;

                for(int i = 0; i < obj.length; i++) {
                    Cell cell = containtRow.createCell(i);
                    // i=3 for bill | non-bill...
                    if(i == 3) cell.setCellValue((boolean) obj[i] ? "BILLABLE" : "NON BILLABLE");

                        // i=4 for time spend ...
                    else if (i==4) {
                        double time = (double) (int) obj[i] / 60;

                        time = Precision.round(time, 3);
                        cell.setCellValue(time);

                    }
                    else cell.setCellValue( obj[i].toString());
                }

            }

            // ======================================

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            workbook.write(out); // writing the excel to output stream...

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            e.printStackTrace();
            throw new GeneralException("Error occurred while downloading excel");
        }

    }

    public static ByteArrayInputStream dataToExcel(List<Object []> allMonthlyProjectTask) {

        try {
            String[] headers = {
                    "PROJECT NAME",
                    "TASK DATE",
                    "DEPARTMENT",
                    "MANAGER NAME",
                    "NAME",
                    "EMP ID",
                    "TASK TITLE",
                    "TASK DESCRIPTION",
                    "MINUTES",
                    "BILLABLE/BILLABLE"
            };

            Workbook workbook = new XSSFWorkbook();

            Sheet sheet = workbook.createSheet("AllUserMonthlyTask");

            // **** CREATING HEADER ROW ****
            Row row = sheet.createRow(0);

            for(int i = 0 ; i < headers.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(headers[i]);
            }
            // =====================================

            // **** MAIN CONTENT ROWS ******

            int rowIndex = 1;
            for(Object [] obj : allMonthlyProjectTask) {

                Row containtRow = sheet.createRow(rowIndex);
                rowIndex++;

                for(int i = 0; i < obj.length; i++) {
                    Cell cell = containtRow.createCell(i);
                    cell.setCellValue(obj[i] != null ?  obj[i].toString() : "");
                }

            }

            // ======================================

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            workbook.write(out); // writing the Excel to output stream...

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            e.printStackTrace();
            throw new GeneralException("Error occurred while downloading excel");
        }

    }

    public static ByteArrayInputStream userDataToExcel(List<Object []> allUserInfo) {

        try {
            String[] headers = {
                    "EMP ID",
                    "NAME",
                    "EMAIL",
                    "PHONE",
                    "DEPARTMENT",
                    "DOB",
                    "ADDRESS",
                    "STATE",
                    "COUNTRY",
                    "ZIP CODE",
                    "MANAGER"
            };

            Workbook workbook = new XSSFWorkbook();

            Sheet sheet = workbook.createSheet("AllUserInfo");

            // **** CREATING HEADER ROW ****
            Row row = sheet.createRow(0);

            for(int i = 0 ; i < headers.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(headers[i]);
            }
            // =====================================

            // **** MAIN CONTENT ROWS ******

            int rowIndex = 1;
            for(Object [] obj : allUserInfo) {

                Row containtRow = sheet.createRow(rowIndex);
                rowIndex++;

                for(int i = 0; i < obj.length; i++) {
                    Cell cell = containtRow.createCell(i);
                    cell.setCellValue(obj[i] != null ? obj[i].toString() : "NA");
//                    cell.setCellValue( obj[i].toString());
                }

            }

            // ======================================

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            workbook.write(out); // writing the Excel to output stream...

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            e.printStackTrace();
            throw new GeneralException("Error occurred while downloading excel");
        }

    }

    public static ByteArrayInputStream customerDataToExcel(List<Object[]> allCustomerInfo) {
        try {
            String[] headers = {
                    "Customer Name",
                    "Customer Code",
                    "Contact Person",
                    "Contact Mail",
                    "Contact phone",
            };

            Workbook workbook = new XSSFWorkbook();

            Sheet sheet = workbook.createSheet("AllCustomerInfo");

            // **** CREATING HEADER ROW ****
            Row row = sheet.createRow(0);

            for(int i = 0 ; i < headers.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(headers[i]);
            }
            // =====================================

            // **** MAIN CONTENT ROWS ******

            int rowIndex = 1;
            for(Object [] obj : allCustomerInfo) {

                Row containtRow = sheet.createRow(rowIndex);
                rowIndex++;

                for(int i = 0; i < obj.length; i++) {
                    Cell cell = containtRow.createCell(i);
                    cell.setCellValue( obj[i].toString());
                }

            }

            // ======================================

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            workbook.write(out); // writing the Excel to output stream...

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            e.printStackTrace();
            throw new GeneralException("Error occurred while downloading excel");
        }
    }

    public static ByteArrayInputStream AssetDataToExcel(List<Object[]> allAsset) {
        try {
            String[] headers = {
                    "Emp Name",
                    "Emp Code",
                    "Issued Date",
                    "Location",
                    "Country",
                    "Category",
                    "Asset Code",
                    "Status",
                    "Model",
                    "manufacturer",
                    "Serial No.",
                    "Memory",
                    "HDD",
                    "CPU",
                    "OS",
                    "Vendor",
                    "Purchase Date",
                    "Cost",
                    "Accessories",
                    "Remarks",
                    "Warranty Ex. Date",
                    "Warranty Ex. Status"

            };

            Workbook workbook = new XSSFWorkbook();

            Sheet sheet = workbook.createSheet("AllCustomerInfo");

            // **** CREATING HEADER ROW ****
            Row row = sheet.createRow(0);

            for(int i = 0 ; i < headers.length; i++) {
                Cell cell = row.createCell(i);
                cell.setCellValue(headers[i]);
            }
            // =====================================

            // **** MAIN CONTENT ROWS ******

            int rowIndex = 1;
            for(Object [] obj : allAsset) {

                Row containtRow = sheet.createRow(rowIndex);
                rowIndex++;

                for(int i = 0; i < obj.length; i++) {
                    Cell cell = containtRow.createCell(i);
                    cell.setCellValue( obj[i]==null?"":obj[i].toString());
                }

            }

            // ======================================

            ByteArrayOutputStream out = new ByteArrayOutputStream();

            workbook.write(out); // writing the Excel to output stream...

            return new ByteArrayInputStream(out.toByteArray());

        } catch (Exception e) {
            e.printStackTrace();
            throw new GeneralException("Error occurred while downloading excel");
        }
    }
}
