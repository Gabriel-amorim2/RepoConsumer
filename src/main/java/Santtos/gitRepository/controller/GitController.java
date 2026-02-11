package Santtos.gitRepository.controller;


import Santtos.gitRepository.client.GitClient;
import Santtos.gitRepository.model.RepositoryGit;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1")

public class GitController {
   private GitClient gitClient;

    public GitController(GitClient gitClient) {
        this.gitClient = gitClient;
    }

    @GetMapping("repos")
    public ResponseEntity<List<RepositoryGit>> listRepos (@RequestHeader String token){
       var repos = gitClient.listRepos(
                "Bearer " +token,
                null,
                "public"
       );


    return ResponseEntity.status(HttpStatus.OK).build();
    }
}
