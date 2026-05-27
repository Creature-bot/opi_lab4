package se.ifmo.lab3web.jmx;

import javax.management.Notification;
import javax.management.NotificationBroadcasterSupport;
import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicLong;

public class PointStats extends NotificationBroadcasterSupport implements PointStatsMBean {

    private final AtomicLong totalPoints = new AtomicLong();
    private final AtomicLong hitsInArea = new AtomicLong();
    private final AtomicLong counterFalseHit = new AtomicLong();
    private final AtomicLong notifSeq = new AtomicLong();

    public void recordPoint(BigDecimal x, BigDecimal y, BigDecimal r, boolean hitStatus) {
        totalPoints.incrementAndGet();
        if (hitStatus) {
            hitsInArea.incrementAndGet();
        } else {
            counterFalseHit.incrementAndGet();
        }
        if (counterFalseHit.get() == 4) {
            Notification n = new Notification(
                    "user_has_4_miss",
                    this,
                    notifSeq.incrementAndGet(),
                    System.currentTimeMillis(),
                    "Проиграли(("
            );
            sendNotification(n);
            counterFalseHit.set(0);
        }
    }

    @Override
    public long getTotalPoints() {
        return totalPoints.get();
    }

    @Override
    public long getHitsInArea() {
        return hitsInArea.get();
    }
}
