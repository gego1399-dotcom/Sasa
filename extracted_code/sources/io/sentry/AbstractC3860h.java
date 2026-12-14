package io.sentry;

/* renamed from: io.sentry.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC3860h {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49118a;

    static {
        int[] iArr = new int[ScopeType.values().length];
        f49118a = iArr;
        try {
            iArr[ScopeType.CURRENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49118a[ScopeType.ISOLATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49118a[ScopeType.GLOBAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f49118a[ScopeType.COMBINED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
