package com.google.android.recaptcha.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.google.android.recaptcha.internal.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC2445i {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC2445i f32372a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC2445i f32373b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC2445i f32374c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC2445i[] f32375d;

    static {
        EnumC2445i enumC2445i = new EnumC2445i("NIST_P256", 0);
        f32372a = enumC2445i;
        EnumC2445i enumC2445i2 = new EnumC2445i("NIST_P384", 1);
        f32373b = enumC2445i2;
        EnumC2445i enumC2445i3 = new EnumC2445i("NIST_P521", 2);
        f32374c = enumC2445i3;
        f32375d = new EnumC2445i[]{enumC2445i, enumC2445i2, enumC2445i3};
    }

    public static EnumC2445i[] values() {
        return (EnumC2445i[]) f32375d.clone();
    }
}
