package com.deliveryhero.perseus.data.local.db.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfo;", "", "oldestMessageTimestamp", "", "backlogSize", "", "backlogMetadata", "", "Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfoMetadata;", "<init>", "(JILjava/util/List;)V", "getOldestMessageTimestamp", "()J", "getBacklogSize", "()I", "getBacklogMetadata", "()Ljava/util/List;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DatabaseEventInfo {
    private final List<DatabaseEventInfoMetadata> backlogMetadata;
    private final int backlogSize;
    private final long oldestMessageTimestamp;

    public DatabaseEventInfo(long j10, int i10, List<DatabaseEventInfoMetadata> backlogMetadata) {
        Intrinsics.d(backlogMetadata, "backlogMetadata");
        this.oldestMessageTimestamp = j10;
        this.backlogSize = i10;
        this.backlogMetadata = backlogMetadata;
    }

    public final List<DatabaseEventInfoMetadata> getBacklogMetadata() {
        return this.backlogMetadata;
    }

    public final int getBacklogSize() {
        return this.backlogSize;
    }

    public final long getOldestMessageTimestamp() {
        return this.oldestMessageTimestamp;
    }
}
