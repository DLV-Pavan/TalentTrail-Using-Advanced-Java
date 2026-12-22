package com.talenttrail.ats.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.talenttrail.ats.entity.Application;
import com.talenttrail.ats.entity.Interview;
import com.talenttrail.ats.entity.Job;
import com.talenttrail.ats.entity.Scorecard;
import com.talenttrail.ats.entity.StageHistory;
import com.talenttrail.ats.entity.User;
import com.talenttrail.ats.repository.ApplicationRepository;
import com.talenttrail.ats.repository.InterviewRepository;
import com.talenttrail.ats.repository.JobRepository;
import com.talenttrail.ats.repository.ScorecardRepository;
import com.talenttrail.ats.repository.StageHistoryRepository;
import com.talenttrail.ats.repository.UserRepository;

/**
 * Seeds initial demo data into MySQL on first startup so the application
 * works immediately for live HR, Candidate, and Interviewer demonstrations.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final JobRepository jobRepository;
    private final ApplicationRepository applicationRepository;
    private final InterviewRepository interviewRepository;
    private final ScorecardRepository scorecardRepository;
    private final StageHistoryRepository stageHistoryRepository;

    public DataSeeder(
            UserRepository userRepository,
            JobRepository jobRepository,
            ApplicationRepository applicationRepository,
            InterviewRepository interviewRepository,
            ScorecardRepository scorecardRepository,
            StageHistoryRepository stageHistoryRepository
    ) {
        this.userRepository = userRepository;
        this.jobRepository = jobRepository;
        this.applicationRepository = applicationRepository;
        this.interviewRepository = interviewRepository;
        this.scorecardRepository = scorecardRepository;
        this.stageHistoryRepository = stageHistoryRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (userRepository.count() > 0) {
            return;
        }

        User hr = userRepository.save(new User(
                "Sarah Jenkins", "hr@talenttrail.com", "hr123", "hr",
                "Lead Technical Recruiter", "Human Resources", null
        ));
        User ravi = userRepository.save(new User(
                "Ravi Kumar", "ravi@developer.com", "ravi123", "candidate",
                "Frontend Engineer", null, "+91 98765 43210"
        ));
        User ananya = userRepository.save(new User(
                "Ananya Sharma", "ananya@developer.com", "ananya123", "candidate",
                "Full Stack Developer", null, "+91 91234 56789"
        ));
        User david = userRepository.save(new User(
                "David Chen", "david.lead@talenttrail.com", "tech123", "interviewer",
                "Staff Software Engineer / Tech Lead", "Engineering", null
        ));
        userRepository.save(new User(
                "Elena Rostova", "admin@talenttrail.com", "admin123", "admin",
                "VP of Engineering & Operations", "Executive Management", null
        ));

        Job job1 = createJob(
                "Senior Frontend Engineer (React)", "Engineering", "Hyderabad (Hybrid)",
                "Full-time", "4-7 years", "₹16,00,000 - ₹24,00,000",
                "We are seeking an experienced React.js Developer to build responsive, component-driven enterprise web dashboards.",
                List.of("React 18", "JavaScript ES6+", "Redux / Context API", "Bootstrap 5", "REST APIs"),
                "open", String.valueOf(hr.getId()), "2026-11-10"
        );
        Job job2 = createJob(
                "Java Backend Developer (Spring Boot)", "Engineering", "Vizag (On-site)",
                "Full-time", "0-2 years (Fresher)", "₹1,92,000 - ₹2,85,000",
                "Looking for a Java Backend Engineer with strong knowledge of Core Java, Servlets, JDBC, Hibernate, Spring Boot, MVC, HTML, CSS, JavaScript, and SQL.",
                List.of("Java 21", "Spring Boot", "Hibernate / JPA", "Spring MVC", "JDBC", "MySQL", "HTML/CSS/JS"),
                "open", String.valueOf(hr.getId()), "2026-11-12"
        );
        Job job3 = createJob(
                "Cloud DevOps & Kubernetes Engineer", "Infrastructure", "Remote (India)",
                "Full-time", "3-5 years", "₹18,00,000 - ₹26,00,000",
                "Manage AWS cloud infrastructure, CI/CD pipelines with GitHub Actions, Terraform IaC, and Kubernetes orchestration.",
                List.of("AWS", "Docker", "Kubernetes (K8s)", "Terraform", "CI/CD", "Linux"),
                "open", String.valueOf(hr.getId()), "2026-11-14"
        );
        Job job4 = createJob(
                "QA Automation Lead (Cypress / Selenium)", "Quality Assurance", "Hyderabad (On-site)",
                "Full-time", "3-6 years", "₹12,00,000 - ₹18,00,000",
                "Design and execute automated end-to-end testing frameworks across web and API platforms.",
                List.of("Cypress", "Selenium", "JavaScript", "API Testing", "Postman"),
                "open", String.valueOf(hr.getId()), "2026-11-15"
        );
        Job job5 = createJob(
                "Product UI/UX Designer", "Product Design", "Remote",
                "Contract", "2-5 years", "₹10,00,000 - ₹15,00,000",
                "Transform complex enterprise workflows into intuitive SaaS product journeys and high-fidelity Figma prototypes.",
                List.of("Figma", "Design Systems", "Wireframing", "Prototyping"),
                "open", String.valueOf(hr.getId()), "2026-11-16"
        );

        Application app1 = createApplication(
                job1, ravi,
                "https://drive.google.com/file/d/ravi_resume_senior_react.pdf",
                "https://github.com/ravikumar-dev",
                "I have 5 years of production experience in React, TypeScript, and state management.",
                "Rejected", "2026-11-12", "2026-11-25"
        );
        Application app2 = createApplication(
                job2, ananya,
                "https://drive.google.com/file/d/ananya_sharma_backend_java.pdf",
                "https://github.com/ananya-fullstack",
                "Strong hands-on experience in Core Java, Spring Boot, Hibernate, JDBC, and MySQL.",
                "Interview", "2026-11-14", "2026-11-26"
        );
        Application app3 = createApplication(
                job1, ananya,
                "https://drive.google.com/file/d/ananya_sharma_react.pdf",
                "https://github.com/ananya-fullstack",
                "Also applying for Frontend role given my strong React & UI background.",
                "Screening", "2026-11-15", "2026-11-26"
        );
        Application app4 = createApplication(
                job3, ananya,
                "https://drive.google.com/file/d/ananya_devops_resume.pdf",
                "https://github.com/ananya-fullstack",
                "Managed production EKS clusters, Terraform modules, and GitHub Actions CI/CD.",
                "Offer", "2026-11-16", "2026-11-28"
        );
        Application app5 = createApplication(
                job4, ravi,
                "https://drive.google.com/file/d/ravi_qa_lead_resume.pdf",
                "https://github.com/ravikumar-dev",
                "Built zero-regression Cypress and Selenium E2E test suites.",
                "Hired", "2026-11-11", "2026-12-06"
        );

        Interview inv1 = createInterview(app1, david, "2026-11-18", "14:30", "Google Meet", "https://meet.google.com/xyz-tech-round", "completed");
        createInterview(app2, david, "2026-12-20", "11:00", "Google Meet", "https://meet.google.com/tt-java-architecture", "scheduled");
        Interview inv3 = createInterview(app5, david, "2026-11-20", "15:00", "Zoom", "https://zoom.us/j/994827162", "completed");

        createScorecard(inv1, app1, david, 4.5, 4.0, 4.5,
                "Solid grasp of React lifecycle, hooks, and clean architecture.", "Hire", "2026-11-18");
        createScorecard(inv3, app5, david, 5.0, 4.5, 4.5,
                "Demonstrated deep mastery of Selenium, Cypress fixtures, and API testing.", "Strong Hire", "2026-11-20");

        stageHistoryRepository.saveAll(List.of(
                new StageHistory(app1, "None", "Applied", "Ravi Kumar", "2026-11-12 09:30:00"),
                new StageHistory(app1, "Applied", "Screening", "Sarah Jenkins", "2026-11-13 10:15:00"),
                new StageHistory(app1, "Screening", "Interview", "Sarah Jenkins", "2026-11-15 16:40:00"),
                new StageHistory(app1, "Interview", "Rejected", "Sarah Jenkins", "2026-11-25 17:10:00"),
                new StageHistory(app2, "None", "Applied", "Ananya Sharma", "2026-11-14 11:00:00"),
                new StageHistory(app2, "Applied", "Interview", "Sarah Jenkins", "2026-11-26 14:20:00"),
                new StageHistory(app3, "None", "Applied", "Ananya Sharma", "2026-11-15 10:05:00"),
                new StageHistory(app3, "Applied", "Screening", "Sarah Jenkins", "2026-11-26 15:00:00"),
                new StageHistory(app4, "None", "Applied", "Ananya Sharma", "2026-11-16 12:30:00"),
                new StageHistory(app4, "Applied", "Offer", "Sarah Jenkins", "2026-11-28 16:45:00"),
                new StageHistory(app5, "None", "Applied", "Ravi Kumar", "2026-11-11 09:15:00"),
                new StageHistory(app5, "Applied", "Hired", "Sarah Jenkins", "2026-12-06 18:10:00")
        ));
    }

    private Job createJob(
            String title, String department, String location, String type,
            String experience, String salary, String description, List<String> skills,
            String status, String postedBy, String postedOn
    ) {
        Job job = new Job();
        job.setTitle(title);
        job.setDepartment(department);
        job.setLocation(location);
        job.setType(type);
        job.setExperience(experience);
        job.setSalary(salary);
        job.setDescription(description);
        job.setSkills(skills);
        job.setStatus(status);
        job.setPostedBy(postedBy);
        job.setPostedOn(postedOn);
        return jobRepository.save(job);
    }

    private Application createApplication(
            Job job, User candidate, String resumeLink, String portfolioLink,
            String coverNote, String stage, String appliedOn, String updatedOn
    ) {
        Application app = new Application();
        app.setJob(job);
        app.setCandidate(candidate);
        app.setCandidateName(candidate.getName());
        app.setCandidateEmail(candidate.getEmail());
        app.setCandidatePhone(candidate.getPhone());
        app.setJobTitle(job.getTitle());
        app.setDepartment(job.getDepartment());
        app.setResumeLink(resumeLink);
        app.setPortfolioLink(portfolioLink);
        app.setCoverNote(coverNote);
        app.setStage(stage);
        app.setAppliedOn(appliedOn);
        app.setUpdatedOn(updatedOn);
        return applicationRepository.save(app);
    }

    private Interview createInterview(
            Application app, User interviewer, String date, String time,
            String mode, String meetingLink, String status
    ) {
        Interview inv = new Interview();
        inv.setApplication(app);
        inv.setInterviewer(interviewer);
        inv.setInterviewerName(interviewer.getName());
        inv.setCandidateName(app.getCandidateName());
        inv.setJobTitle(app.getJobTitle());
        inv.setDate(date);
        inv.setTime(time);
        inv.setMode(mode);
        inv.setMeetingLink(meetingLink);
        inv.setStatus(status);
        return interviewRepository.save(inv);
    }

    private void createScorecard(
            Interview inv, Application app, User interviewer,
            double tech, double problem, double comm,
            String comments, String recommendation, String submittedOn
    ) {
        Scorecard sc = new Scorecard();
        sc.setInterview(inv);
        sc.setApplication(app);
        sc.setInterviewer(interviewer);
        sc.setTechnicalScore(tech);
        sc.setProblemSolvingScore(problem);
        sc.setCommunicationScore(comm);
        sc.setComments(comments);
        sc.setRecommendation(recommendation);
        sc.setSubmittedOn(submittedOn);
        scorecardRepository.save(sc);
    }
}
