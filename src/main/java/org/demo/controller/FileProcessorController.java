package org.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.demo.service.FileProcessingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.FileNotFoundException;
import java.io.IOException;

@RestController
@RequestMapping("/api/v1/xlsx")
@Tag(name = "XLSX File Processor", description = "Поиск N-ного минимума в XLSX файле")
public class FileProcessorController {

    private final FileProcessingService fileProcessingService;

    public FileProcessorController(FileProcessingService fileProcessingService) {
        this.fileProcessingService = fileProcessingService;
    }

    @GetMapping("/find-nth-min")
    @Operation(summary = "Найти N-ное минимальное число в файле",
            description = "Принимает путь к локальному XLSX файлу и число N")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "N-ное минимальное число в файле найдено",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Integer.class))), // Уточняем, что вернется число

            @ApiResponse(responseCode = "400", description = "Неверный запрос (Bad Request).<br>"
                    + "Возможные причины:<br>"
                    + "1. Файл пуст или не содержит чисел.<br>"
                    + "2. Номер N отрицательный или больше количества чисел в файле.",
                    content = @Content(mediaType = "text/plain",
                            schema = @Schema(example = "Ошибка: N выходит за пределы списка"))),

            @ApiResponse(responseCode = "404", description = "Файл не найден по указанному пути",
                    content = @Content(mediaType = "text/plain",
                            schema = @Schema(example = "Ошибка: Файл не найден по пути: C:/temp/data.xlsx"))),

            @ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера.<br>"
                    + "Возможные причины:<br>"
                    + "1. Ошибка чтения файла (IO Exception).<br>"
                    + "2. Непредвиденная внутренняя ошибка.",
                    content = @Content(mediaType = "text/plain",
                            schema = @Schema(example = "Внутренняя ошибка сервера: ...")))
    })
    public ResponseEntity<?> findNthMinimum(
            @Parameter(description = "Абсолютный путь к XLSX файлу на сервере",
                    example = "C:/temp/data.xlsx")
            @RequestParam String filePath,

            @Parameter(description = "Порядковый номер минимума (N)",
                    example = "3")
            @RequestParam int n) {

        try {
            int result = fileProcessingService.findNthMinimum(filePath, n);
            return ResponseEntity.ok(result);

        } catch (FileNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Ошибка: Файл не найден по пути: " + filePath);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Ошибка чтения файла: " + e.getMessage());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Внутренняя ошибка сервера: " + e.getMessage());
        }
    }
}
