package com.deliveryhero.adtechsdk.domain.processor;

import P4.y;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/deliveryhero/adtechsdk/domain/processor/OperationStatus;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "SUCCESS", "FAILURE", "PENDING", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class OperationStatus {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ OperationStatus[] $VALUES;
    private final String rawValue;
    public static final OperationStatus SUCCESS = new OperationStatus("SUCCESS", 0, "success");
    public static final OperationStatus FAILURE = new OperationStatus("FAILURE", 1, "failure");
    public static final OperationStatus PENDING = new OperationStatus("PENDING", 2, "pending");

    private static final /* synthetic */ OperationStatus[] $values() {
        return new OperationStatus[]{SUCCESS, FAILURE, PENDING};
    }

    static {
        OperationStatus[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private OperationStatus(String str, int i10, String str2) {
        this.rawValue = str2;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static OperationStatus valueOf(String str) {
        return (OperationStatus) Enum.valueOf(OperationStatus.class, str);
    }

    public static OperationStatus[] values() {
        return (OperationStatus[]) $VALUES.clone();
    }

    public final String getRawValue() {
        return this.rawValue;
    }
}
