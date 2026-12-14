package c9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f23638a;

    /* renamed from: b, reason: collision with root package name */
    public static final l f23639b;

    /* renamed from: c, reason: collision with root package name */
    public static final l f23640c;

    /* renamed from: d, reason: collision with root package name */
    public static final l f23641d;

    /* renamed from: e, reason: collision with root package name */
    public static final l f23642e;

    /* renamed from: f, reason: collision with root package name */
    public static final l f23643f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ l[] f23644g;

    static {
        l lVar = new l("Light", 0);
        f23638a = lVar;
        l lVar2 = new l("Normal", 1);
        f23639b = lVar2;
        l lVar3 = new l("Medium", 2);
        f23640c = lVar3;
        l lVar4 = new l("SemiBold", 3);
        f23641d = lVar4;
        l lVar5 = new l("Bold", 4);
        f23642e = lVar5;
        l lVar6 = new l("ExtraBold", 5);
        f23643f = lVar6;
        l[] lVarArr = {lVar, lVar2, lVar3, lVar4, lVar5, lVar6};
        f23644g = lVarArr;
        y.P(lVarArr);
    }

    public static l valueOf(String str) {
        return (l) Enum.valueOf(l.class, str);
    }

    public static l[] values() {
        return (l[]) f23644g.clone();
    }
}
