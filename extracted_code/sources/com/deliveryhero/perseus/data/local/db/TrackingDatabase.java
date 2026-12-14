package com.deliveryhero.perseus.data.local.db;

import androidx.room.H;
import com.deliveryhero.perseus.data.local.db.dao.CachedHitEventsDao;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b!\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;", "Landroidx/room/H;", "<init>", "()V", "Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao;", "cachedHitEventsDao", "()Lcom/deliveryhero/perseus/data/local/db/dao/CachedHitEventsDao;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public abstract class TrackingDatabase extends H {
    public abstract CachedHitEventsDao cachedHitEventsDao();
}
