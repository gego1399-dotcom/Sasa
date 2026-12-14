package io.sentry.android.replay.util;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48950a;

    static {
        int[] iArr = new int[e.values().length];
        try {
            iArr[e.SOC_MODEL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[e.SOC_MANUFACTURER.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48950a = iArr;
    }
}
