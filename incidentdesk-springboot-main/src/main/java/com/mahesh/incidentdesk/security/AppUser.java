package com.mahesh.incidentdesk.security;

import com.mahesh.incidentdesk.domain.Role;

/** Authenticated principal derived from the JWT (mirrors the Node req.user). */
public record AppUser(String id, Role role) {
}
