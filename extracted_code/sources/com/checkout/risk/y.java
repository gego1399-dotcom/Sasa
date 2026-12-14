package com.checkout.risk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public static final y f26638a;

    /* renamed from: b, reason: collision with root package name */
    public static final y f26639b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ y[] f26640c;

    static {
        y yVar = new y("QA", 0);
        y yVar2 = new y("SANDBOX", 1);
        f26638a = yVar2;
        y yVar3 = new y("PRODUCTION", 2);
        f26639b = yVar3;
        y[] yVarArr = {yVar, yVar2, yVar3};
        f26640c = yVarArr;
        P4.y.P(yVarArr);
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) f26640c.clone();
    }
}
