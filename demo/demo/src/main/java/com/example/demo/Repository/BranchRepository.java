package com.example.demo.Repository;


import com.example.demo.Entity.BranchDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface BranchRepository extends JpaRepository<BranchDetails , Long> {

    public BranchDetails findByBranchCode(long branchCode);

    public BranchDetails findByIFSCCode(String IFSCCode);

    public Boolean existsByBranch(String branch);

    public Boolean existsByBranchCode(long branchCode);

    @Query("SELECT MAX(b.branchCode) from BranchDetails b")
    public Long findMaxBranchCode();
}
