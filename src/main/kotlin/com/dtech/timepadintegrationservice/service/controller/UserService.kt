package com.dtech.timepadintegrationservice.service.controller

import com.dtech.timepadintegrationservice.component.exceptions.outputExceptions.OutputExceptionHandler
import com.dtech.timepadintegrationservice.model.dto.userData.UserDataDto
import com.dtech.timepadintegrationservice.model.entity.users.UserData
import com.dtech.timepadintegrationservice.repository.local.UserDataRepo
import org.springframework.stereotype.Service
import com.dtech.timepadintegrationservice.model.dto.controller.Result
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatus
import org.springframework.web.client.HttpClientErrorException

@Service
class UserService (
    val userDataRepo: UserDataRepo,
    val handler: OutputExceptionHandler,
){
    fun postUser(userDataDto: UserDataDto): Result<String>{
        try{
            userDataRepo.save(UserData(
                firstName = userDataDto.firstName,
                lastName = userDataDto.lastName,
                email = userDataDto.email,
                phone = userDataDto.phone,
            ))
            return Result.Success("Пользователь создан успешно")
        } catch (e: Exception){
            return handler.handleOutputException(e)
        }
    }

    fun deleteUser(userId: Long): Result<String>{
        try {
            if(userDataRepo.existsById(userId)) {
                userDataRepo.deleteById(userId)
                return Result.Success("Пользователь удален")
            }
            else{
                throw HttpClientErrorException.create(
                    HttpStatus.NOT_FOUND,
                    "User not found",
                    HttpHeaders(),
                    "User not found".toByteArray(),
                    Charsets.UTF_8
                )
            }
        }catch (e: Exception){
            return handler.handleOutputException(e)
        }
    }

    fun getUserList(): List<UserDataDto> =
        userDataRepo.findAll().map { it.toDto() }

    fun getUserById(userId: Long): Result<UserDataDto> {

        try {
            val user = userDataRepo.getUserDataByUserId(userId)?.toDto()
                ?: throw HttpClientErrorException.create(
                    HttpStatus.NOT_FOUND,
                    "User not found",
                    HttpHeaders(),
                    "User not found".toByteArray(),
                    Charsets.UTF_8
                )
            return Result.Success(user)
        } catch (e: Exception) {
            return handler.handleOutputException(e)
        }
    }
}