package com.example.report.infrastructure.entrypoints;

import com.example.report.infrastructure.entrypoints.dto.BootcampReportRequestDTO;
import com.example.report.infrastructure.entrypoints.dto.BootcampReportResponseDTO;
import com.example.report.infrastructure.entrypoints.dto.EnrollmentRequestDTO;
import com.example.report.infrastructure.entrypoints.dto.MessageResponseDTO;
import com.example.report.infrastructure.entrypoints.handler.ReportHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class RouterRest {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/reports",
                    method = RequestMethod.POST,
                    beanClass = ReportHandler.class,
                    beanMethod = "createBootcampReport",
                    operation = @Operation(
                            summary = "Generar un nuevo reporte de Bootcamp",
                            description = "Recibe los datos consolidados del bootcamp y los almacena en la base de datos documental.",
                            operationId = "createBootcampReport",
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = BootcampReportRequestDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Reporte persistido correctamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BootcampReportResponseDTO.class)
                                            )
                                    ),
                                    @ApiResponse(responseCode = "400", description = "Esquema o payload inválido")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/reports/enroll",
                    method = RequestMethod.POST,
                    beanClass = ReportHandler.class,
                    beanMethod = "enrollPerson",
                    operation = @Operation(
                            summary = "Inscribir una persona a múltiples bootcamps",
                            description = "Asocia una persona a una lista de reportes de bootcamp incrementando contadores de forma idempotente.",
                            operationId = "enrollPerson",
                            requestBody = @RequestBody(
                                    required = true,
                                    content = @Content(schema = @Schema(implementation = EnrollmentRequestDTO.class))
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Proceso de inscripción completado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = MessageResponseDTO.class)
                                            )
                                    ),
                                    @ApiResponse(responseCode = "400", description = "Payload inválido")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/reports/most-popular",
                    method = RequestMethod.GET,
                    beanClass = ReportHandler.class,
                    beanMethod = "getMostPopularBootcamps",
                    operation = @Operation(
                            summary = "Obtener los bootcamps más populares",
                            description = "Retorna el o los bootcamps con la mayor cantidad de personas inscritas. Soporta empates.",
                            operationId = "getMostPopularBootcamps",
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Operación exitosa",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = BootcampReportResponseDTO.class)
                                            )
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> routerFunction(ReportHandler reportHandler) {
        return route(
                POST("/reports").and(accept(MediaType.APPLICATION_JSON)),
                reportHandler::createBootcampReport
        ).andRoute(
                POST("/reports/enroll").and(accept(MediaType.APPLICATION_JSON)),
                reportHandler::enrollPerson
        ).andRoute(
                GET("/reports"),
                reportHandler::getMostPopularBootcamps
        );
    }
}