package M0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f10016a;

    /* renamed from: b, reason: collision with root package name */
    public static final p f10017b;

    /* renamed from: c, reason: collision with root package name */
    public static final p f10018c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ p[] f10019d;

    static {
        p pVar = new p("Initial", 0);
        f10016a = pVar;
        p pVar2 = new p("Main", 1);
        f10017b = pVar2;
        p pVar3 = new p("Final", 2);
        f10018c = pVar3;
        p[] pVarArr = {pVar, pVar2, pVar3};
        f10019d = pVarArr;
        P4.y.P(pVarArr);
    }

    public static p valueOf(String str) {
        return (p) Enum.valueOf(p.class, str);
    }

    public static p[] values() {
        return (p[]) f10019d.clone();
    }
}
