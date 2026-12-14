package com.chubb.apac.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ActionRequest(@NotBlank String actor, @Size(max=2000) String note) {}
