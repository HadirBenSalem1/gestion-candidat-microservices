package com.sesame.mscandidature.client;

import com.sesame.mscandidature.dto.Job;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

/** Client OpenFeign vers le MS Job (adresse fournie par Eureka). */
@FeignClient(name = "ms-job")
public interface JobClient {

    @GetMapping("/jobs/{job-id}")
    Job getJobById(@PathVariable("job-id") Long jobId);
}
