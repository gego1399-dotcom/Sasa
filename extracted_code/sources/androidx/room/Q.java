package androidx.room;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final Q f22388a;

    /* renamed from: b, reason: collision with root package name */
    public static final Q f22389b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Q[] f22390c;

    static {
        Q q5 = new Q("DEFERRED", 0);
        f22388a = q5;
        Q q10 = new Q("IMMEDIATE", 1);
        f22389b = q10;
        Q[] qArr = {q5, q10, new Q("EXCLUSIVE", 2)};
        f22390c = qArr;
        P4.y.P(qArr);
    }

    public static Q valueOf(String str) {
        return (Q) Enum.valueOf(Q.class, str);
    }

    public static Q[] values() {
        return (Q[]) f22390c.clone();
    }
}
