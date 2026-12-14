package Mg;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f10279a;

    /* renamed from: b, reason: collision with root package name */
    public static final d f10280b;

    /* renamed from: c, reason: collision with root package name */
    public static final d f10281c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f10282d;

    static {
        d dVar = new d("PRODUCTION", 0);
        f10279a = dVar;
        d dVar2 = new d("STAGING", 1);
        f10280b = dVar2;
        d dVar3 = new d("MOCK", 2);
        f10281c = dVar3;
        d[] dVarArr = {dVar, dVar2, dVar3};
        f10282d = dVarArr;
        y.P(dVarArr);
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f10282d.clone();
    }
}
