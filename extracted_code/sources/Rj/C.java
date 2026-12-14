package Rj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public static final C f14558a;

    /* renamed from: b, reason: collision with root package name */
    public static final C f14559b;

    /* renamed from: c, reason: collision with root package name */
    public static final C f14560c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C[] f14561d;

    static {
        C c2 = new C("INVARIANT", 0);
        f14558a = c2;
        C c4 = new C("IN", 1);
        f14559b = c4;
        C c10 = new C("OUT", 2);
        f14560c = c10;
        C[] cArr = {c2, c4, c10};
        f14561d = cArr;
        P4.y.P(cArr);
    }

    public static C valueOf(String str) {
        return (C) Enum.valueOf(C.class, str);
    }

    public static C[] values() {
        return (C[]) f14561d.clone();
    }
}
