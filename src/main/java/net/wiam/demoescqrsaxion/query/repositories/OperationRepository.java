package net.wiam.demoescqrsaxion.query.repositories;

import net.wiam.demoescqrsaxion.query.entities.AccountOperation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OperationRepository extends JpaRepository<AccountOperation, Long> {
    List<AccountOperation> findByAccountId(String Id);
}
