package com.ssg.pjt.core.utils;

import jakarta.servlet.http.HttpServletResponse;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;

public class ExcelUtils {

    /**
     * 엑셀 파일을 생성하고 HTTP 응답으로 전송합니다.
     *
     * @param filename      파일명 (확장자 없이)
     * @param sheetName     엑셀 시트 이름
     * @param headers       컬럼 헤더 목록 (표시할 제목들)
     * @param dataList      데이터 목록 (Map 형태, key=컬럼명, value=값)
     * @param response      HttpServletResponse 객체
     * @throws Exception    예외 발생 시
     *
     * <pre>
     * 사용 예시:
     *
     * List<String> headers = Arrays.asList("ID", "이름", "나이");
     *
     * List<Map<String, Object>> data = new ArrayList<>();
     * Map<String, Object> row1 = new HashMap<>();
     * row1.put("ID", 1);
     * row1.put("이름", "홍길동");
     * row1.put("나이", 30);
     * data.add(row1);
     *
     * ExcelUtil.createExcel("사용자목록", "회원정보", headers, data, response);
     * </pre>
     */
    public static void createExcel(String filename, String sheetName,
                                   List<String> headers,
                                   List<Map<String, Object>> dataList,
                                   HttpServletResponse response) throws Exception {

        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet(sheetName);

        // 스타일
        CellStyle headStyle = wb.createCellStyle();
        headStyle.setAlignment(HorizontalAlignment.CENTER);
        headStyle.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
        headStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headStyle.setBorderBottom(BorderStyle.THIN);

        // 헤더
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < headers.size(); i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers.get(i));
            cell.setCellStyle(headStyle);
        }

        // 데이터
        for (int i = 0; i < dataList.size(); i++) {
            Row row = sheet.createRow(i + 1);
            Map<String, Object> rowData = dataList.get(i);
            int colIndex = 0;
            for (String key : rowData.keySet()) {
                Cell cell = row.createCell(colIndex++);
                Object value = rowData.get(key);
                cell.setCellValue(value == null ? "" : value.toString());
            }
        }

        // 컬럼 자동크기
        for (int i = 0; i < headers.size(); i++) {
            sheet.autoSizeColumn(i);
        }

        // 다운로드 처리
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        String encodedFilename = URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
        response.setHeader("Content-Disposition", "attachment; filename=" + encodedFilename + ".xlsx");

        try (OutputStream os = response.getOutputStream()) {
            wb.write(os);
        }

        wb.close();
    }
}