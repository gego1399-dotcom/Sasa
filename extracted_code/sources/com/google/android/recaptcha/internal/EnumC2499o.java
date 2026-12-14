package com.google.android.recaptcha.internal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.google.android.recaptcha.internal.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC2499o {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC2499o f32556a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC2499o f32557b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC2499o f32558c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC2499o[] f32559d;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC2499o EF0;

    static {
        EnumC2499o enumC2499o = new EnumC2499o("SHA1", 0);
        EnumC2499o enumC2499o2 = new EnumC2499o("SHA224", 1);
        EnumC2499o enumC2499o3 = new EnumC2499o("SHA256", 2);
        f32556a = enumC2499o3;
        EnumC2499o enumC2499o4 = new EnumC2499o("SHA384", 3);
        f32557b = enumC2499o4;
        EnumC2499o enumC2499o5 = new EnumC2499o("SHA512", 4);
        f32558c = enumC2499o5;
        f32559d = new EnumC2499o[]{enumC2499o, enumC2499o2, enumC2499o3, enumC2499o4, enumC2499o5};
    }

    public static EnumC2499o[] values() {
        return (EnumC2499o[]) f32559d.clone();
    }
}
