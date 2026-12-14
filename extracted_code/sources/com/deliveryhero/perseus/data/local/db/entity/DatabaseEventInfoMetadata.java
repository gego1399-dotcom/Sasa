package com.deliveryhero.perseus.data.local.db.entity;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/perseus/data/local/db/entity/DatabaseEventInfoMetadata;", "", "eventAction", "", "totalEventCount", "", RemoteMessageConst.Notification.PRIORITY, "<init>", "(Ljava/lang/String;II)V", "getEventAction", "()Ljava/lang/String;", "getTotalEventCount", "()I", "getPriority", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DatabaseEventInfoMetadata {
    private final String eventAction;
    private final int priority;
    private final int totalEventCount;

    public DatabaseEventInfoMetadata(String eventAction, int i10, int i11) {
        Intrinsics.d(eventAction, "eventAction");
        this.eventAction = eventAction;
        this.totalEventCount = i10;
        this.priority = i11;
    }

    public final String getEventAction() {
        return this.eventAction;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final int getTotalEventCount() {
        return this.totalEventCount;
    }
}
