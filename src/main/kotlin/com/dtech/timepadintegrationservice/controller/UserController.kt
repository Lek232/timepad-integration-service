package com.dtech.timepadintegrationservice.controller

import com.dtech.timepadintegrationservice.model.dto.userData.UserDataDto
import com.dtech.timepadintegrationservice.model.entity.users.UserData
import com.dtech.timepadintegrationservice.repository.local.UserDataRepo
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/users")
class UserController(
    val userDataRepo: UserDataRepo,
) {

    @PostMapping
    fun postUser(@RequestBody userDataDto: UserDataDto){
        userDataRepo.save(UserData(
                    firstName = userDataDto.firstName,
                    lastName = userDataDto.lastName,
                    email = userDataDto.email,
                    phone = userDataDto.phone,
        ))
    }

    @DeleteMapping("/{userId}")
    fun deleteUser(@PathVariable("userId") userId: Long): ResponseEntity<Map<String, String>>{
        userDataRepo.deleteById(userId)
        return ResponseEntity.ok(mapOf("result" to "deleted"))
    }

    @GetMapping
    fun getUsers(): ResponseEntity<Any>{
        val userDto: List<UserDataDto> = userDataRepo.findAll().map { it.toDto() }
        return ResponseEntity.ok(userDto)
    }

    @GetMapping("/{userId}")
    fun getUserById(@PathVariable("userId") userId: Long): ResponseEntity<Any>{
        val userDto = userDataRepo.getUserDataByUserId(userId)?.toDto()
            ?: return ResponseEntity.notFound().build()
        return ResponseEntity.ok(userDto)
    }
}