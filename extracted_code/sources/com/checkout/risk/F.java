package com.checkout.risk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class F {

    /* renamed from: b, reason: collision with root package name */
    public static final F f26593b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ F[] f26594c;

    /* renamed from: a, reason: collision with root package name */
    public final String f26595a;

    static {
        F f6 = new F("CARD_TOKEN", 0, "card_token");
        F f10 = new F("RISK_SDK", 1, "riskandroid");
        f26593b = f10;
        F[] fArr = {f6, f10};
        f26594c = fArr;
        P4.y.P(fArr);
    }

    public F(String str, int i10, String str2) {
        this.f26595a = str2;
    }

    public static F valueOf(String str) {
        return (F) Enum.valueOf(F.class, str);
    }

    public static F[] values() {
        return (F[]) f26594c.clone();
    }
}
