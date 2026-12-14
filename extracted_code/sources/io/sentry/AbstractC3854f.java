package io.sentry;

/* renamed from: io.sentry.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC3854f {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f49088a;

    static {
        int[] iArr = new int[ScopeType.values().length];
        f49088a = iArr;
        try {
            iArr[ScopeType.CURRENT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f49088a[ScopeType.ISOLATION.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f49088a[ScopeType.GLOBAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
