package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public static final X f33426a;

    /* renamed from: b, reason: collision with root package name */
    public static final X f33427b;

    /* renamed from: c, reason: collision with root package name */
    public static final X f33428c;

    /* renamed from: d, reason: collision with root package name */
    public static final X f33429d;

    /* renamed from: e, reason: collision with root package name */
    public static final X f33430e;

    /* renamed from: f, reason: collision with root package name */
    public static final X f33431f;

    /* renamed from: g, reason: collision with root package name */
    public static final X f33432g;

    /* renamed from: h, reason: collision with root package name */
    public static final X f33433h;

    /* renamed from: i, reason: collision with root package name */
    public static final X f33434i;

    /* renamed from: j, reason: collision with root package name */
    public static final X f33435j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ X[] f33436k;

    static {
        X x10 = new X("VOID", 0);
        f33426a = x10;
        X x11 = new X("INT", 1);
        f33427b = x11;
        X x12 = new X("LONG", 2);
        f33428c = x12;
        X x13 = new X("FLOAT", 3);
        f33429d = x13;
        X x14 = new X("DOUBLE", 4);
        f33430e = x14;
        X x15 = new X("BOOLEAN", 5);
        f33431f = x15;
        X x16 = new X("STRING", 6);
        f33432g = x16;
        C2659i c2659i = AbstractC2663k.f33463b;
        X x17 = new X("BYTE_STRING", 7);
        f33433h = x17;
        X x18 = new X("ENUM", 8);
        f33434i = x18;
        X x19 = new X("MESSAGE", 9);
        f33435j = x19;
        f33436k = new X[]{x10, x11, x12, x13, x14, x15, x16, x17, x18, x19};
    }

    public static X valueOf(String str) {
        return (X) Enum.valueOf(X.class, str);
    }

    public static X[] values() {
        return (X[]) f33436k.clone();
    }
}
