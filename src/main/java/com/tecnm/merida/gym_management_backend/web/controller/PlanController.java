package com.tecnm.merida.gym_management_backend.web.controller;

import com.tecnm.merida.gym_management_backend.domain.Plan;
import com.tecnm.merida.gym_management_backend.domain.service.PlanService;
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
@RequestMapping("/plans")
@Tag(name = "Plan", description = "Manage gym plans")
@SecurityRequirement(name = "bearerAuth")
public class PlanController {

    @Autowired
    private PlanService planService;

    @GetMapping("")
    @Operation(summary = "Get all plans",
            description = "Return a list of all available plans")
    @ApiResponse(responseCode = "200",
            description = "Successful retrieval of plans")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    public ResponseEntity<List<Plan>> getAll() {
        return new ResponseEntity<>(planService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get plan by ID",
            description = "Return a plan by its ID if it exists")
    @ApiResponse(responseCode = "200",
            description = "Plan found")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "404",
            description = "Plan not found")
    public ResponseEntity<Plan> getPlan(
            @Parameter(description = "ID of the plan to be retrieved",
                    example = "1", required = true)
            @PathVariable("id") Integer id) {
        return planService.getPlan(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("")
    @Operation(
            summary = "Create a new plan",
            description = "Register a new plan and return it",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Plan",
                                    value =
                                            """
                                            {
                                               "name": "Quarterly Gym Access",
                                               "description": "Unlimited gym access for 90 days",
                                               "price": 1599.00,
                                               "durationDays": 90,
                                               "active": true
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "201",
            description = "Plan created successfully")
    @ApiResponse(responseCode = "400",
            description = "Invalid plan data")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    public ResponseEntity<Plan> save(@RequestBody Plan plan) {
        return new ResponseEntity<>(planService.save(plan), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing plan",
            description = "Update a plan by its ID and return it",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    content = @Content(
                            examples = @ExampleObject(
                                    name = "Example Update Plan",
                                    value =
                                            """
                                            {
                                               "name": "Quarterly Gym Access",
                                               "description": "Unlimited gym access for 90 days with towel service",
                                               "price": 1499.00,
                                               "durationDays": 90,
                                               "active": true
                                            }
                                            """
                            )
                    )
            )
    )
    @ApiResponse(responseCode = "200",
            description = "Plan updated successfully")
    @ApiResponse(responseCode = "400",
            description = "Invalid plan data")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "404",
            description = "Plan not found")
    public ResponseEntity<Plan> update(
            @Parameter(description = "ID of the plan to be updated",
                    example = "5", required = true)
            @PathVariable("id") Integer id,
            @RequestBody Plan plan) {
        return planService.update(id, plan)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a plan",
            description = "Delete a plan by its ID")
    @ApiResponse(responseCode = "200",
            description = "Plan deleted successfully")
    @ApiResponse(responseCode = "401",
            description = "Unauthorized - missing or invalid token")
    @ApiResponse(responseCode = "403",
            description = "Forbidden - access denied")
    @ApiResponse(responseCode = "404",
            description = "Plan not found")
    @ApiResponse(responseCode = "409",
            description = "Conflict - the plan is used in memberships")
    public ResponseEntity<Void> delete(
            @Parameter(description = "ID of the plan to be deleted",
                    example = "5", required = true)
            @PathVariable("id") Integer id) {
        if (planService.delete(id)) {
            return new ResponseEntity<>(HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}