package Bk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f2084a;

    /* renamed from: b, reason: collision with root package name */
    public static final D f2085b;

    /* renamed from: c, reason: collision with root package name */
    public static final D f2086c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ D[] f2087d;

    static {
        D d7 = new D("ALL", 0);
        f2084a = d7;
        D d8 = new D("ONLY_NON_SYNTHESIZED", 1);
        f2085b = d8;
        D d10 = new D("NONE", 2);
        f2086c = d10;
        f2087d = new D[]{d7, d8, d10};
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f2087d.clone();
    }
}
