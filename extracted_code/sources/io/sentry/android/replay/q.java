package io.sentry.android.replay;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class q {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48860a;

    static {
        int[] iArr = new int[ReplayLifecycleState.values().length];
        try {
            iArr[ReplayLifecycleState.INITIAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ReplayLifecycleState.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[ReplayLifecycleState.RESUMED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[ReplayLifecycleState.PAUSED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[ReplayLifecycleState.STOPPED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            iArr[ReplayLifecycleState.CLOSED.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        f48860a = iArr;
    }
}
