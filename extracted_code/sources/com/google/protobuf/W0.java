package com.google.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class W0 {

    /* renamed from: a, reason: collision with root package name */
    public static final W0 f33416a;

    /* renamed from: b, reason: collision with root package name */
    public static final W0 f33417b;

    /* renamed from: c, reason: collision with root package name */
    public static final W0 f33418c;

    /* renamed from: d, reason: collision with root package name */
    public static final W0 f33419d;

    /* renamed from: e, reason: collision with root package name */
    public static final W0 f33420e;

    /* renamed from: f, reason: collision with root package name */
    public static final W0 f33421f;

    /* renamed from: g, reason: collision with root package name */
    public static final W0 f33422g;

    /* renamed from: h, reason: collision with root package name */
    public static final W0 f33423h;

    /* renamed from: i, reason: collision with root package name */
    public static final W0 f33424i;

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ W0[] f33425j;

    static {
        W0 w02 = new W0("INT", 0);
        f33416a = w02;
        W0 w03 = new W0("LONG", 1);
        f33417b = w03;
        W0 w04 = new W0("FLOAT", 2);
        f33418c = w04;
        W0 w05 = new W0("DOUBLE", 3);
        f33419d = w05;
        W0 w06 = new W0("BOOLEAN", 4);
        f33420e = w06;
        W0 w07 = new W0("STRING", 5);
        f33421f = w07;
        C2659i c2659i = AbstractC2663k.f33463b;
        W0 w08 = new W0("BYTE_STRING", 6);
        f33422g = w08;
        W0 w09 = new W0("ENUM", 7);
        f33423h = w09;
        W0 w010 = new W0("MESSAGE", 8);
        f33424i = w010;
        f33425j = new W0[]{w02, w03, w04, w05, w06, w07, w08, w09, w010};
    }

    public static W0 valueOf(String str) {
        return (W0) Enum.valueOf(W0.class, str);
    }

    public static W0[] values() {
        return (W0[]) f33425j.clone();
    }
}
