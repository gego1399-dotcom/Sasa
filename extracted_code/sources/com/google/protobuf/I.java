package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public static final I f33384a;

    /* renamed from: b, reason: collision with root package name */
    public static final I f33385b;

    /* renamed from: c, reason: collision with root package name */
    public static final I f33386c;

    /* renamed from: d, reason: collision with root package name */
    public static final I f33387d;

    /* renamed from: e, reason: collision with root package name */
    public static final I f33388e;

    /* renamed from: f, reason: collision with root package name */
    public static final I f33389f;

    /* renamed from: g, reason: collision with root package name */
    public static final I f33390g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ I[] f33391h;

    static {
        I i10 = new I("GET_MEMOIZED_IS_INITIALIZED", 0);
        f33384a = i10;
        I i11 = new I("SET_MEMOIZED_IS_INITIALIZED", 1);
        f33385b = i11;
        I i12 = new I("BUILD_MESSAGE_INFO", 2);
        f33386c = i12;
        I i13 = new I("NEW_MUTABLE_INSTANCE", 3);
        f33387d = i13;
        I i14 = new I("NEW_BUILDER", 4);
        f33388e = i14;
        I i15 = new I("GET_DEFAULT_INSTANCE", 5);
        f33389f = i15;
        I i16 = new I("GET_PARSER", 6);
        f33390g = i16;
        f33391h = new I[]{i10, i11, i12, i13, i14, i15, i16};
    }

    public static I valueOf(String str) {
        return (I) Enum.valueOf(I.class, str);
    }

    public static I[] values() {
        return (I[]) f33391h.clone();
    }
}
