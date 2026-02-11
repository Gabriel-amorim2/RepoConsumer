package Santtos.gitRepository.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record RepositoryGit(String id,
        @JsonProperty("html_url")
        String htmlUrl,
        @JsonProperty("private") boolean isPrivate

) {
}
