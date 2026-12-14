package com.deliveryhero.perseus.data.local.db.dao;

import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfo;
import com.deliveryhero.perseus.data.local.db.entity.DatabaseEventInfoMetadata;
import com.deliveryhero.perseus.data.local.db.entity.HitEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\tH'J\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\rH§@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\tH'J\u0016\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\tH'J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0005H'J\b\u0010\u0016\u001a\u00020\u0005H'J\b\u0010\u0017\u001a\u00020\rH'J\b\u0010\u0018\u001a\u00020\u0019H\u0017¨\u0006\u001a"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao;", "", "<init>", "()V", "insertEventTimestamp", "", "event", "Lcom/deliveryhero/perseus/data/local/db/entity/HitEvent;", "insertEventTimestamps", "", "events", "getHitEvents", "batchSize", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDatabaseEventInfoMetadata", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfoMetadata;", "deleteHitEvents", "", "hitEvents", "deleteEventsOlderThan", "timestamp", "oldestEventTimestamp", "sizeOfBacklog", "loggingInformation", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfo;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class CachedHitEventsDao {
    public abstract int deleteEventsOlderThan(long timestamp);

    public abstract void deleteHitEvents(List<HitEvent> hitEvents);

    public abstract List<DatabaseEventInfoMetadata> getDatabaseEventInfoMetadata();

    public abstract Object getHitEvents(int i10, Continuation<? super List<HitEvent>> continuation);

    public abstract long insertEventTimestamp(HitEvent event);

    public abstract List<Long> insertEventTimestamps(List<HitEvent> events);

    public DatabaseEventInfo loggingInformation() {
        return new DatabaseEventInfo(oldestEventTimestamp(), sizeOfBacklog(), getDatabaseEventInfoMetadata());
    }

    public abstract long oldestEventTimestamp();

    public abstract int sizeOfBacklog();
}
