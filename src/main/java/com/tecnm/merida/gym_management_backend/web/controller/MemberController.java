package com.tecnm.merida.gym_management_backend.web.controller;

import com.tecnm.merida.gym_management_backend.domain.Member;
import com.tecnm.merida.gym_management_backend.domain.service.MemberService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
@Tag(name = "Member", description = "Manage gym members")
@SecurityRequirement(name = "bearerAuth")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @GetMapping("")
    @Operation(summary = "Get all members",
            description = "Return a list of all registered members")
    @ApiResponse(responseCode = "200",
            description = "Successful retrieval of members")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    public ResponseEntity<List<Member>> getAll() {
        return new ResponseEntity<>(memberService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get member by ID",
            description = "Return a member by its ID if it exists")
    @ApiResponse(responseCode = "200",
            description = "Member found")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "404",
            description = "Member not found")
    public ResponseEntity<Member> getMember(
            @Parameter(description = "ID of the member to be retrieved",
                    example = "1", required = true)
            @PathVariable("id") Integer id) {
        return memberService.getMember(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("")
    @Operation(
            summary = "Create a new member",
            description = "Register a new member (the password is stored encrypted) and return it",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Member",
                                    value =
                                            """
                                            {
                                               "firstName": "Carlos",
                                               "lastName": "Ramirez",
                                               "cellPhone": 9991234567,
                                               "email": "carlos.ramirez@gym.com",
                                               "password": "Carlos2026*",
                                               "active": true
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201",
            description = "Member created successfully")
    @ApiResponse(responseCode = "400",
            description = "Invalid member data")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "409",
            description = "Conflict - email already registered")
    public ResponseEntity<Member> save(@RequestBody Member member) {
        return new ResponseEntity<>(memberService.save(member), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing member",
            description = "Update a member by its ID. If the password is omitted, the current one is kept",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Update Member",
                                    value =
                                            """
                                            {
                                               "firstName": "Carlos Alberto",
                                               "lastName": "Ramirez Lopez",
                                               "cellPhone": 9997654321,
                                               "email": "carlos.ramirez@gym.com",
                                               "active": true
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "200",
            description = "Member updated successfully")
    @ApiResponse(responseCode = "400",
            description = "Invalid member data")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "404",
            description = "Member not found")
    @ApiResponse(responseCode = "409",
            description = "Conflict - email already registered")
    public ResponseEntity<Member> update(
            @Parameter(description = "ID of the member to be updated",
                    example = "2", required = true)
            @PathVariable("id") Integer id,
            @RequestBody Member member) {
        return memberService.update(id, member)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a member",
            description = "Delete a member by its ID")
    @ApiResponse(responseCode = "200",
            description = "Member deleted successfully")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "404",
            description = "Member not found")
    @ApiResponse(responseCode = "409",
            description = "Conflict - the member has memberships")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID of the member to be deleted",
                    example = "2", required = true)
            @PathVariable("id") Integer id) {
        if (memberService.delete(id)) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}