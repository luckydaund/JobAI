package com.jobai.jobai.service;



import java.util.List;

import org.springframework.stereotype.Service;

import com.jobai.jobai.dto.CandidateResponseDTO;
import com.jobai.jobai.entity.Candidate;
import com.jobai.jobai.repository.CandidateRepository;

@Service
public class CandidateService {

   private final CandidateRepository candidate;

   public CandidateService(CandidateRepository candidate) {
	super();
	this.candidate = candidate;
   }
    
   public List<CandidateResponseDTO> getAllCandidates(){
	   List<Candidate> candi = candidate.findAll();
	   return candi.stream()
			   .map(candidates -> new CandidateResponseDTO(
					   candidates.getCandidateId(),
					   candidates.getUser().getUserId(),
					   candidates.getUser().getName(),
					   candidates.getUser().getEmail(),
					   candidates.getQualification(),
					   candidates.getExperienceYears(),
					   candidates.getCurrentJobTitle(),
					   candidates.getSkillsSummary(),
					   candidates.getLinkedinUrl(),
					   candidates.getGithubUrl())
					   )
			   .toList();
    }
   
}
