package P;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class N {

    /* renamed from: a, reason: collision with root package name */
    public static final N f11676a;

    /* renamed from: b, reason: collision with root package name */
    public static final N f11677b;

    /* renamed from: c, reason: collision with root package name */
    public static final N f11678c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ N[] f11679d;

    static {
        N n = new N("Cursor", 0);
        f11676a = n;
        N n3 = new N("SelectionStart", 1);
        f11677b = n3;
        N n10 = new N("SelectionEnd", 2);
        f11678c = n10;
        N[] nArr = {n, n3, n10};
        f11679d = nArr;
        P4.y.P(nArr);
    }

    public static N valueOf(String str) {
        return (N) Enum.valueOf(N.class, str);
    }

    public static N[] values() {
        return (N[]) f11679d.clone();
    }
}
