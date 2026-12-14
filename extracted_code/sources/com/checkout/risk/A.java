package com.checkout.risk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class A {

    /* renamed from: b, reason: collision with root package name */
    public static final A f26568b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ A[] f26569c;

    /* renamed from: a, reason: collision with root package name */
    public final String f26570a;

    static {
        A a2 = new A("STANDALONE", 0, "RiskAndroidStandalone");
        f26568b = a2;
        A[] aArr = {a2, new A("FRAMES", 1, "RiskAndroidInFramesAndroid")};
        f26569c = aArr;
        P4.y.P(aArr);
    }

    public A(String str, int i10, String str2) {
        this.f26570a = str2;
    }

    public static A valueOf(String str) {
        return (A) Enum.valueOf(A.class, str);
    }

    public static A[] values() {
        return (A[]) f26569c.clone();
    }
}
