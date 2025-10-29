package org.demo.service;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Service
public class FileProcessingServiceImpl implements FileProcessingService {
    private final NthElementFinder nthElementFinder;

    @Autowired
    public FileProcessingServiceImpl(NthElementFinder nthElementFinder) {
        this.nthElementFinder = nthElementFinder;
    }

    @Override
    public int findNthMinimum(String filePath, int n) throws IOException {
        // Шаг 1: Читаем все числа из файла
        List<Integer> numbers = readNumbersFromXlsx(filePath);

        if (numbers.isEmpty()) {
            throw new IllegalArgumentException("Файл пуст или не содержит чисел");
        }

        // Шаг 2: Вызываем наш алгоритм
        return nthElementFinder.findNthMinimum(numbers, n);
    }

    private List<Integer> readNumbersFromXlsx(String filePath) throws IOException {
        List<Integer> numbers = new ArrayList<>();
        File file = new File(filePath);

        try (FileInputStream fis = new FileInputStream(file);
             XSSFWorkbook workbook = new XSSFWorkbook(fis)) {

            XSSFSheet sheet = workbook.getSheetAt(0);

            for (Row row : sheet) {
                Cell cell = row.getCell(0);

                if (cell != null && cell.getCellType() == CellType.NUMERIC) {
                    numbers.add((int) cell.getNumericCellValue());
                }
            }
        }
        return numbers;
    }
}
