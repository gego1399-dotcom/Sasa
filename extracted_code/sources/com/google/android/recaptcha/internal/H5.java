package com.google.android.recaptcha.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class H5 implements I5 {

    /* renamed from: a, reason: collision with root package name */
    public static final H5 f31765a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ H5[] f31766b;

    static {
        H5 h52 = new H5("INSTANCE", 0);
        f31765a = h52;
        f31766b = new H5[]{h52};
    }

    public static H5[] values() {
        return (H5[]) f31766b.clone();
    }

    @Override // com.google.android.recaptcha.internal.I5
    public final /* synthetic */ long a(int i10, byte[] bArr) {
        if (ordinal() != 0) {
            throw null;
        }
        byte b7 = bArr[i10 + 7];
        return ((bArr[i10 + 6] & 255) << 48) | ((b7 & 255) << 56) | ((bArr[i10 + 5] & 255) << 40) | ((bArr[i10 + 4] & 255) << 32) | ((bArr[i10 + 3] & 255) << 24) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 1] & 255) << 8) | (bArr[i10] & 255);
    }
}
