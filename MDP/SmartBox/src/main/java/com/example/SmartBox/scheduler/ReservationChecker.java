package com.example.SmartBox.scheduler;

import com.example.SmartBox.model.Reservation;
import com.example.SmartBox.model.WeightLog;
import com.example.SmartBox.repository.ReservationRepository;
import com.example.SmartBox.repository.WeightLogRepository;
import com.example.SmartBox.service.AlarmService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component @RequiredArgsConstructor
public class ReservationChecker {

    private final ReservationRepository reservationRepo;
    private final WeightLogRepository weightRepo;
    private final AlarmService alarmService;

    // 1분마다 종료된 예약 점검
    @Scheduled(fixedRate = 60_000)
    public void check() {
        LocalDateTime now = LocalDateTime.now();
        List<Reservation> ended = reservationRepo.findByEndTimeBeforeAndCheckedFalse(now);

        for (Reservation r : ended) {
            Long itemId = r.getItem().getId();

            WeightLog start = weightRepo.findFirstByItemIdAndTimestampAfterOrderByTimestampAsc(
                    itemId, r.getStartTime());

            WeightLog end = weightRepo.findFirstByItemIdAndTimestampBeforeOrderByTimestampDesc(
                    itemId, r.getEndTime());

            if (start != null && end != null && Double.compare(start.getWeight(), end.getWeight()) == 0) {
                if (!r.isAlarmTriggered()) {
                    alarmService.trigger(r.getItem(), "예약 시간 내 무게 변화 없음");
                    r.setAlarmTriggered(true);
                }
            }
            r.setChecked(true);
            reservationRepo.save(r);
        }
    }
}
