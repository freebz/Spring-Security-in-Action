// 예제 16.6 보호된 메서드를 정의하는 NameService 클래스

package com.freebz.ssia.services;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Service;

import javax.annotation.security.RolesAllowed;
import java.util.List;
import java.util.Map;

@Service
public class NameService {

    private Map<String, List<String>> secretNames =
        Map.of(
            "natalie", List.of("Energico", "Perfecto"),
            "emma", List.of("Fantastico"));

    // @PreAuthorize("hasAuthority('write')")
    // @RolesAllowed("ROLE_ADMIN")
    @Secured("ROLE_ADMIN")
    public String getName() {
        return "Fantastico";
    }

    @PreAuthorize
        ("#name == authentication.principal.username")
    public List<String> getSecretnames(String name) {
        return secretNames.get(name);
    }
}