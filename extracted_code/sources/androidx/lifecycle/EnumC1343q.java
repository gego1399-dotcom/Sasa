package androidx.lifecycle;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: androidx.lifecycle.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC1343q {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1343q f21740a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1343q f21741b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1343q f21742c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC1343q f21743d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC1343q f21744e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC1343q[] f21745f;

    static {
        EnumC1343q enumC1343q = new EnumC1343q("DESTROYED", 0);
        f21740a = enumC1343q;
        EnumC1343q enumC1343q2 = new EnumC1343q("INITIALIZED", 1);
        f21741b = enumC1343q2;
        EnumC1343q enumC1343q3 = new EnumC1343q("CREATED", 2);
        f21742c = enumC1343q3;
        EnumC1343q enumC1343q4 = new EnumC1343q("STARTED", 3);
        f21743d = enumC1343q4;
        EnumC1343q enumC1343q5 = new EnumC1343q("RESUMED", 4);
        f21744e = enumC1343q5;
        EnumC1343q[] enumC1343qArr = {enumC1343q, enumC1343q2, enumC1343q3, enumC1343q4, enumC1343q5};
        f21745f = enumC1343qArr;
        P4.y.P(enumC1343qArr);
    }

    public static EnumC1343q valueOf(String str) {
        return (EnumC1343q) Enum.valueOf(EnumC1343q.class, str);
    }

    public static EnumC1343q[] values() {
        return (EnumC1343q[]) f21745f.clone();
    }
}
