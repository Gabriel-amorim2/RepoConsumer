package Santtos.gitRepository.client;

import Santtos.gitRepository.model.RepositoryGit;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;


import java.util.List;

public interface GitClient {

    @GetExchange("/repositories")
    public List<RepositoryGit> listRepos (@RequestHeader("Authorization") String token,
                                          @RequestHeader(value = "X-GitHub-Api-Version", defaultValue = "2022-11-28") String version,
                                          @RequestParam ("visibility") String visibility);
}
