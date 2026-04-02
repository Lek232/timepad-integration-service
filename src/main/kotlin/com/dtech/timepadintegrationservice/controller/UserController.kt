package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.model.dto.userData.UserDataDto
import com.dtech.timepadintegrationservice.service.controller.UserService
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.media.Schema
import io.swagger.v3.oas.annotations.responses.ApiResponse
import io.swagger.v3.oas.annotations.responses.ApiResponses
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import jakarta.validation.constraints.Positive
import org.springframework.validation.annotation.Validated

@RestController
@RequestMapping("/api/users")
@Validated
@Tag(name = "User controller", description = "Операции с пользователями")
class UserController(
    val userService: UserService,
) {

    @PostMapping
    @Operation(summary = "Создать пользователя")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "409", description = "Пользователь с таким email уже существует"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun postUser(
        @Schema(
            description = "Данные для создания пользователя",
            required = true,
            example =
                """
               {
	                "firstName":"firstName",
	                "lastName":"lastName",
	                "email":"some@mail.ru",
	                "phone":"12354435"
                }
                """
        )
        @Valid
        @RequestBody
        userDataDto: UserDataDto
    ): ResponseEntity<*>{
            val user = userService.postUser(userDataDto)
            return user.toResponseEntity()
    }

    @DeleteMapping("/{userId}")
    @Operation(summary = "Удалить пользователя")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Пользователь удален"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Пользователь не найден"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
        ]
    )
    fun deleteUser(
        @Parameter(
            description = "id пользователя",
            example = "12345",
            required = true,
        )
        @PathVariable("userId")
        @Positive(message = "userId must be positive")
        userId: Long
    ): ResponseEntity<*>{
        val delete = userService.deleteUser(userId)
        return delete.toResponseEntity()
    }

    @GetMapping
    @Operation(summary = "Получить список всех пользователей")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun getUsers(): ResponseEntity<*>{
        val userDto = userService.getUserList()
        return ResponseEntity.ok(userDto)
    }

    @GetMapping("/{userId}")
    @Operation(summary = "Получить пользователя по id")
    @ApiResponses(
        value = [
            ApiResponse(responseCode = "200", description = "Успешно"),
            ApiResponse(responseCode = "400", description = "Некорректный запрос"),
            ApiResponse(responseCode = "404", description = "Пользователь не найден"),
            ApiResponse(responseCode = "500", description = "Внутренняя ошибка сервера"),
            ApiResponse(responseCode = "503", description = "Сервис временно недоступен"),
            ApiResponse(responseCode = "504", description = "Сервис не ответил вовремя"),
        ]
    )
    fun getUserById(
        @Parameter(
            description = "id пользователя",
            example = "12345",
            required = true,
        )
        @PathVariable("userId")
        @Positive(message = "userId must be positive")
        userId: Long
    ): ResponseEntity<*>{
        val userDto = userService.getUserById(userId)
        return userDto.toResponseEntity()
    }
}