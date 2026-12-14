package com.deliveryhero.perseus;

import P4.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/perseus/Priority;", "", AppMeasurementSdk.ConditionalUserProperty.VALUE, "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "HIGHEST", "CRITICAL", "HIGH", "MEDIUM", "LOW", "LOWEST", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Priority {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ Priority[] $VALUES;
    private final int value;
    public static final Priority HIGHEST = new Priority("HIGHEST", 0, LinearLayoutManager.INVALID_OFFSET);
    public static final Priority CRITICAL = new Priority("CRITICAL", 1, 0);
    public static final Priority HIGH = new Priority("HIGH", 2, 1);
    public static final Priority MEDIUM = new Priority("MEDIUM", 3, 2);
    public static final Priority LOW = new Priority("LOW", 4, 3);
    public static final Priority LOWEST = new Priority("LOWEST", 5, Integer.MAX_VALUE);

    private static final /* synthetic */ Priority[] $values() {
        return new Priority[]{HIGHEST, CRITICAL, HIGH, MEDIUM, LOW, LOWEST};
    }

    static {
        Priority[] $values = $values();
        $VALUES = $values;
        $ENTRIES = y.P($values);
    }

    private Priority(String str, int i10, int i11) {
        this.value = i11;
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static Priority valueOf(String str) {
        return (Priority) Enum.valueOf(Priority.class, str);
    }

    public static Priority[] values() {
        return (Priority[]) $VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }
}
