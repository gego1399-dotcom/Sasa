package com.adjust.sdk;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class X {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f24191a;

    static {
        int[] iArr = new int[ActivityKind.values().length];
        f24191a = iArr;
        try {
            iArr[ActivityKind.SESSION.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f24191a[ActivityKind.CLICK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f24191a[ActivityKind.ATTRIBUTION.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f24191a[ActivityKind.EVENT.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f24191a[ActivityKind.PURCHASE_VERIFICATION.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
