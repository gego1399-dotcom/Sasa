package q1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public static final t f54259a;

    /* renamed from: b, reason: collision with root package name */
    public static final t f54260b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ t[] f54261c;

    static {
        t tVar = new t("Ltr", 0);
        f54259a = tVar;
        t tVar2 = new t("Rtl", 1);
        f54260b = tVar2;
        t[] tVarArr = {tVar, tVar2};
        f54261c = tVarArr;
        P4.y.P(tVarArr);
    }

    public static t valueOf(String str) {
        return (t) Enum.valueOf(t.class, str);
    }

    public static t[] values() {
        return (t[]) f54261c.clone();
    }
}
