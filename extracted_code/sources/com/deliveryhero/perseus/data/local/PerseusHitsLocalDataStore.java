package com.deliveryhero.perseus.data.local;

import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfo;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b`\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H¦@¢\u0006\u0002\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH&J\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&J\b\u0010\u000f\u001a\u00020\u0010H&¨\u0006\u0011À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/data/local/PerseusHitsLocalDataStore;", "", "getNextEvents", "", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteHitEvents", "", "events", "deleteEventsOlderThan", "", "utcTimestamp", "", "insertHitEvents", "hitEvents", "databaseEventInfo", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfo;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PerseusHitsLocalDataStore {
    DatabaseEventInfo databaseEventInfo();

    int deleteEventsOlderThan(long utcTimestamp);

    void deleteHitEvents(List<HitEvent> events);

    Object getNextEvents(Continuation<? super List<HitEvent>> continuation);

    List<Long> insertHitEvents(List<HitEvent> hitEvents);
}
