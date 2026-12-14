package androidx.room;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f22366a;

    /* renamed from: b, reason: collision with root package name */
    public static final D f22367b;

    /* renamed from: c, reason: collision with root package name */
    public static final D f22368c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ D[] f22369d;

    static {
        D d7 = new D("AUTOMATIC", 0);
        f22366a = d7;
        D d8 = new D("TRUNCATE", 1);
        f22367b = d8;
        D d10 = new D("WRITE_AHEAD_LOGGING", 2);
        f22368c = d10;
        D[] dArr = {d7, d8, d10};
        f22369d = dArr;
        P4.y.P(dArr);
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f22369d.clone();
    }
}
