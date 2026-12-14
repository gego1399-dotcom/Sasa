package com.deliveryhero.adtechsdk.domain.model;

import Rh.C;
import java.util.Date;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J?\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/model/DebuggerMessage;", "", "creativeUuid", "", "date", "Ljava/util/Date;", "type", "data", "", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;Ljava/util/Map;)V", "getCreativeUuid", "()Ljava/lang/String;", "getDate", "()Ljava/util/Date;", "getType", "getData", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DebuggerMessage {
    private final String creativeUuid;
    private final Map<String, String> data;
    private final Date date;
    private final String type;

    public DebuggerMessage(String creativeUuid, Date date, String type, Map<String, String> map) {
        Intrinsics.d(creativeUuid, "creativeUuid");
        Intrinsics.d(date, "date");
        Intrinsics.d(type, "type");
        this.creativeUuid = creativeUuid;
        this.date = date;
        this.type = type;
        this.data = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DebuggerMessage copy$default(DebuggerMessage debuggerMessage, String str, Date date, String str2, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = debuggerMessage.creativeUuid;
        }
        if ((i10 & 2) != 0) {
            date = debuggerMessage.date;
        }
        if ((i10 & 4) != 0) {
            str2 = debuggerMessage.type;
        }
        if ((i10 & 8) != 0) {
            map = debuggerMessage.data;
        }
        return debuggerMessage.copy(str, date, str2, map);
    }

    /* renamed from: component1, reason: from getter */
    public final String getCreativeUuid() {
        return this.creativeUuid;
    }

    /* renamed from: component2, reason: from getter */
    public final Date getDate() {
        return this.date;
    }

    /* renamed from: component3, reason: from getter */
    public final String getType() {
        return this.type;
    }

    public final Map<String, String> component4() {
        return this.data;
    }

    public final DebuggerMessage copy(String creativeUuid, Date date, String type, Map<String, String> data) {
        Intrinsics.d(creativeUuid, "creativeUuid");
        Intrinsics.d(date, "date");
        Intrinsics.d(type, "type");
        return new DebuggerMessage(creativeUuid, date, type, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebuggerMessage)) {
            return false;
        }
        DebuggerMessage debuggerMessage = (DebuggerMessage) other;
        return Intrinsics.areEqual(this.creativeUuid, debuggerMessage.creativeUuid) && Intrinsics.areEqual(this.date, debuggerMessage.date) && Intrinsics.areEqual(this.type, debuggerMessage.type) && Intrinsics.areEqual(this.data, debuggerMessage.data);
    }

    public final String getCreativeUuid() {
        return this.creativeUuid;
    }

    public final Map<String, String> getData() {
        return this.data;
    }

    public final Date getDate() {
        return this.date;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int e10 = C.e((this.date.hashCode() + (this.creativeUuid.hashCode() * 31)) * 31, 31, this.type);
        Map<String, String> map = this.data;
        return e10 + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        return "DebuggerMessage(creativeUuid=" + this.creativeUuid + ", date=" + this.date + ", type=" + this.type + ", data=" + this.data + ")";
    }

    public /* synthetic */ DebuggerMessage(String str, Date date, String str2, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, date, str2, (i10 & 8) != 0 ? null : map);
    }
}
