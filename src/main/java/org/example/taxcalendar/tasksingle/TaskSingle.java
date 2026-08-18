package org.example.taxcalendar.tasksingle;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.taxcalendar.parenttasks.ParentTask;

/**
 * This is model used to represent single task in the database.
 */
@Entity
@NoArgsConstructor
@Table(name = "liabilities-single")
@Getter
@Setter
public class TaskSingle {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;
  private String name;
  private LocalDate dateCompletion;
  private LocalDate deadline;
  @ManyToOne
  @JoinColumn(name = "liability_id")
  private ParentTask parentTask;

}
