package O4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public static final J f11079a;

    /* renamed from: b, reason: collision with root package name */
    public static final J f11080b;

    /* renamed from: c, reason: collision with root package name */
    public static final J f11081c;

    /* renamed from: d, reason: collision with root package name */
    public static final J f11082d;

    /* renamed from: e, reason: collision with root package name */
    public static final J f11083e;

    /* renamed from: f, reason: collision with root package name */
    public static final J f11084f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ J[] f11085g;

    static {
        J j10 = new J("ENQUEUED", 0);
        f11079a = j10;
        J j11 = new J("RUNNING", 1);
        f11080b = j11;
        J j12 = new J("SUCCEEDED", 2);
        f11081c = j12;
        J j13 = new J("FAILED", 3);
        f11082d = j13;
        J j14 = new J("BLOCKED", 4);
        f11083e = j14;
        J j15 = new J("CANCELLED", 5);
        f11084f = j15;
        J[] jArr = {j10, j11, j12, j13, j14, j15};
        f11085g = jArr;
        P4.y.P(jArr);
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) f11085g.clone();
    }

    public final boolean a() {
        return this == f11081c || this == f11082d || this == f11084f;
    }
}
