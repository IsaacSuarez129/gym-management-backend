package com.tecnm.merida.gym_management_backend.web.controller;

import com.tecnm.merida.gym_management_backend.domain.Membership;
import com.tecnm.merida.gym_management_backend.domain.service.MembershipService;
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
@RequestMapping("/memberships")
@Tag(name = "Membership", description = "Manage memberships (Master-Detail)")
@SecurityRequirement(name = "bearerAuth")
public class MembershipController {

    @Autowired
    private MembershipService membershipService;

    @GetMapping("")
    @Operation(summary = "Get all memberships",
            description = "Return a list of all memberships with their plan items")
    @ApiResponse(responseCode = "200",
            description = "Successful retrieval of memberships")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    public ResponseEntity<List<Membership>> getAll() {
        return new ResponseEntity<>(membershipService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/member/{memberId}")
    @Operation(summary = "Get memberships by member ID",
            description = "Return all memberships of a specific member")
    @ApiResponse(responseCode = "200",
            description = "Membership(s) found for the member")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "404",
            description = "Membership(s) not found for the member")
    public ResponseEntity<List<Membership>> getByMember(
            @Parameter(description = "Member ID",
                    example = "1", required = true)
            @PathVariable("memberId") Integer memberId) {
        return membershipService.getByMember(memberId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("")
    @Operation(
            summary = "Create a new membership (Master-Detail)",
            description = "Register a new membership header and its plan items in a single transaction",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Membership",
                                    value =
                                            """
                                            {
                                               "memberId": 1,
                                               "startDate": "2026-12-01T08:00:00",
                                               "endDate": "2026-12-31T23:59:00",
                                               "paymentMethod": "CARD",
                                               "notes": "Monthly access plus spinning classes",
                                               "status": "ACTIVE",
                                               "items": [
                                                  {
                                                     "planId": 1,
                                                     "quantity": 1,
                                                     "total": 599.00,
                                                     "active": true
                                                  },
                                                  {
                                                     "planId": 2,
                                                     "quantity": 1,
                                                     "total": 250.00,
                                                     "active": true
                                                  }
                                               ]
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201",
            description = "Membership created successfully")
    @ApiResponse(responseCode = "400",
            description = "Invalid membership data")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "409",
            description = "Conflict - the member or a plan does not exist")
    public ResponseEntity<Membership> save(@RequestBody Membership membership) {
        return new ResponseEntity<>(membershipService.save(membership), HttpStatus.CREATED);
    }
}