package W9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f17844a;

    /* renamed from: b, reason: collision with root package name */
    public static final o f17845b;

    /* renamed from: c, reason: collision with root package name */
    public static final o f17846c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ o[] f17847d;

    static {
        o oVar = new o("Start", 0);
        f17844a = oVar;
        o oVar2 = new o("Center", 1);
        f17845b = oVar2;
        o oVar3 = new o("End", 2);
        f17846c = oVar3;
        o[] oVarArr = {oVar, oVar2, oVar3};
        f17847d = oVarArr;
        y.P(oVarArr);
    }

    public static o valueOf(String str) {
        return (o) Enum.valueOf(o.class, str);
    }

    public static o[] values() {
        return (o[]) f17847d.clone();
    }
}
