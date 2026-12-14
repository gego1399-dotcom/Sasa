package com.deliveryhero.adtechsdk.domain.processor;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.t;
import kotlin.collections.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u0014J\u001a\u0010#\u001a\u00020!2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005J\u000e\u0010%\u001a\u00020!2\u0006\u0010&\u001a\u00020\u0012J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0015\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00101\u001a\u00020\u0012HÖ\u0001J\t\u00102\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR&\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u001a\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00128F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\u0006\u001a\u0004\b(\u0010\u000bR\u0014\u0010)\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010\t¨\u00063"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/TraceData;", "", "operationName", "", "extras", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "getOperationName", "()Ljava/lang/String;", "getExtras", "()Ljava/util/Map;", "setExtras", "(Ljava/util/Map;)V", "_startTime", "Ljava/util/Date;", "_endTime", "_retryCount", "", "_status", "Lcom/deliveryhero/adtechsdk/domain/processor/OperationStatus;", "startTime", "getStartTime", "()Ljava/util/Date;", "endTime", "getEndTime", "status", "getStatus", "()Lcom/deliveryhero/adtechsdk/domain/processor/OperationStatus;", "retryCount", "getRetryCount", "()I", "startTrace", "", "updateStatus", "addExtras", "details", "updateRetryCount", "count", "attributes", "getAttributes", "formattedDuration", "getFormattedDuration", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TraceData {
    private Date _endTime;
    private int _retryCount;
    private Date _startTime;
    private OperationStatus _status;
    private Map<String, String> extras;
    private final String operationName;

    public TraceData(String operationName, Map<String, String> extras) {
        Intrinsics.d(operationName, "operationName");
        Intrinsics.d(extras, "extras");
        this.operationName = operationName;
        this.extras = extras;
        this._status = OperationStatus.PENDING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TraceData copy$default(TraceData traceData, String str, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = traceData.operationName;
        }
        if ((i10 & 2) != 0) {
            map = traceData.extras;
        }
        return traceData.copy(str, map);
    }

    private final String getFormattedDuration() {
        if (get_startTime() == null || get_endTime() == null) {
            return "-";
        }
        Date date = get_endTime();
        if (date != null) {
            long time = date.getTime();
            Date date2 = get_startTime();
            r1 = time - (date2 != null ? date2.getTime() : 0L);
        }
        return String.valueOf(r1);
    }

    public final void addExtras(Map<String, String> details) {
        Intrinsics.d(details, "details");
        this.extras = y.t(this.extras, details);
    }

    /* renamed from: component1, reason: from getter */
    public final String getOperationName() {
        return this.operationName;
    }

    public final Map<String, String> component2() {
        return this.extras;
    }

    public final TraceData copy(String operationName, Map<String, String> extras) {
        Intrinsics.d(operationName, "operationName");
        Intrinsics.d(extras, "extras");
        return new TraceData(operationName, extras);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TraceData)) {
            return false;
        }
        TraceData traceData = (TraceData) other;
        return Intrinsics.areEqual(this.operationName, traceData.operationName) && Intrinsics.areEqual(this.extras, traceData.extras);
    }

    public final Map<String, String> getAttributes() {
        LinkedHashMap s6 = y.s(new Pair("operation_name", this.operationName), new Pair("duration_ms", getFormattedDuration()), new Pair("status", get_status().getRawValue()), new Pair("retry_count", String.valueOf(get_retryCount())));
        s6.putAll(this.extras);
        return s6;
    }

    /* renamed from: getEndTime, reason: from getter */
    public final Date get_endTime() {
        return this._endTime;
    }

    public final Map<String, String> getExtras() {
        return this.extras;
    }

    public final String getOperationName() {
        return this.operationName;
    }

    /* renamed from: getRetryCount, reason: from getter */
    public final int get_retryCount() {
        return this._retryCount;
    }

    /* renamed from: getStartTime, reason: from getter */
    public final Date get_startTime() {
        return this._startTime;
    }

    /* renamed from: getStatus, reason: from getter */
    public final OperationStatus get_status() {
        return this._status;
    }

    public int hashCode() {
        return this.extras.hashCode() + (this.operationName.hashCode() * 31);
    }

    public final void setExtras(Map<String, String> map) {
        Intrinsics.d(map, "<set-?>");
        this.extras = map;
    }

    public final void startTrace() {
        Date date = get_startTime();
        if (date == null) {
            date = new Date();
        }
        this._startTime = date;
    }

    public String toString() {
        return "TraceData(operationName=" + this.operationName + ", extras=" + this.extras + ")";
    }

    public final void updateRetryCount(int count) {
        this._retryCount = count;
    }

    public final void updateStatus(OperationStatus status) {
        Intrinsics.d(status, "status");
        this._status = status;
        this._endTime = (status == OperationStatus.FAILURE || status == OperationStatus.SUCCESS) ? new Date() : null;
    }

    public /* synthetic */ TraceData(String str, Map map, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i10 & 2) != 0 ? t.f50853a : map);
    }
}
