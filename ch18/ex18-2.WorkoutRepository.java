// 예제 18.2 WorkoutRepository 인터페이스

public interface WorkoutRepository
    extends JpaRepository<Workout, Integer> {

    @Query("SELECT w FROM Workout w WHERE w.user = ?#{authentication.name}")
    List<Workout> findAllByUser();
}