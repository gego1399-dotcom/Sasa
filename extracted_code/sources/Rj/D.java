package Rj;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f14562a;

    /* renamed from: b, reason: collision with root package name */
    public static final D f14563b;

    /* renamed from: c, reason: collision with root package name */
    public static final D f14564c;

    /* renamed from: d, reason: collision with root package name */
    public static final D f14565d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ D[] f14566e;

    static {
        D d7 = new D("PUBLIC", 0);
        f14562a = d7;
        D d8 = new D("PROTECTED", 1);
        f14563b = d8;
        D d10 = new D("INTERNAL", 2);
        f14564c = d10;
        D d11 = new D("PRIVATE", 3);
        f14565d = d11;
        D[] dArr = {d7, d8, d10, d11};
        f14566e = dArr;
        P4.y.P(dArr);
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f14566e.clone();
    }
}
