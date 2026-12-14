package io.sentry.android.replay;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ReplayLifecycleState {
    private static final /* synthetic */ Dj.a $ENTRIES;
    private static final /* synthetic */ ReplayLifecycleState[] $VALUES;
    public static final ReplayLifecycleState INITIAL = new ReplayLifecycleState("INITIAL", 0);
    public static final ReplayLifecycleState STARTED = new ReplayLifecycleState("STARTED", 1);
    public static final ReplayLifecycleState RESUMED = new ReplayLifecycleState("RESUMED", 2);
    public static final ReplayLifecycleState PAUSED = new ReplayLifecycleState("PAUSED", 3);
    public static final ReplayLifecycleState STOPPED = new ReplayLifecycleState("STOPPED", 4);
    public static final ReplayLifecycleState CLOSED = new ReplayLifecycleState("CLOSED", 5);

    private static final /* synthetic */ ReplayLifecycleState[] $values() {
        return new ReplayLifecycleState[]{INITIAL, STARTED, RESUMED, PAUSED, STOPPED, CLOSED};
    }

    static {
        ReplayLifecycleState[] $values = $values();
        $VALUES = $values;
        $ENTRIES = P4.y.P($values);
    }

    private ReplayLifecycleState(String str, int i10) {
    }

    public static Dj.a getEntries() {
        return $ENTRIES;
    }

    public static ReplayLifecycleState valueOf(String str) {
        return (ReplayLifecycleState) Enum.valueOf(ReplayLifecycleState.class, str);
    }

    public static ReplayLifecycleState[] values() {
        return (ReplayLifecycleState[]) $VALUES.clone();
    }
}
