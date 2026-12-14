package com.chubb.apac.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record InformationRequest(@NotBlank String actor, @NotBlank @Size(max=2000) String information) {}
