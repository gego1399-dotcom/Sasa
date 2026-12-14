package v8;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f56679a;

    /* renamed from: b, reason: collision with root package name */
    public static final g f56680b;

    /* renamed from: c, reason: collision with root package name */
    public static final g f56681c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ g[] f56682d;

    static {
        g gVar = new g("DELIVERED", 0);
        f56679a = gVar;
        g gVar2 = new g("RETAIN", 1);
        f56680b = gVar2;
        g gVar3 = new g("DROP", 2);
        f56681c = gVar3;
        g[] gVarArr = {gVar, gVar2, gVar3};
        f56682d = gVarArr;
        y.P(gVarArr);
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) f56682d.clone();
    }
}
