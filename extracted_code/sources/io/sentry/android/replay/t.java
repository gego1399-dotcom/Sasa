package io.sentry.android.replay;

import io.sentry.ScreenshotStrategyType;

/* loaded from: classes4.dex */
public abstract /* synthetic */ class t {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48929a;

    static {
        int[] iArr = new int[ScreenshotStrategyType.values().length];
        try {
            iArr[ScreenshotStrategyType.CANVAS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[ScreenshotStrategyType.PIXEL_COPY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        f48929a = iArr;
    }
}
