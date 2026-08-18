package org.example.taxcalendar.tasksingle.dto;

import java.time.LocalDate;
import org.example.taxcalendar.parenttasks.dto.ParentTaskResponse;

/**
 * Response DTO for a single task.
 *
 * @param id               the unique identifier of the task
 * @param name         the name or description of the task
 * @param dateCompletion   the date when the task was completed, or null if not yet completed
 * @param deadline         the deadline for completing the task
 * @param parentTask       the parent task this single task belongs to
 */
public record TaskSingleResponse(
    Long id,
    String name,
    LocalDate dateCompletion,
    LocalDate deadline,
    ParentTaskResponse parentTask) {

}
