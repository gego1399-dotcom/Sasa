package androidx.datastore.preferences.protobuf;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class D {

    /* renamed from: a, reason: collision with root package name */
    public static final D f21203a;

    /* renamed from: b, reason: collision with root package name */
    public static final D f21204b;

    /* renamed from: c, reason: collision with root package name */
    public static final D f21205c;

    /* renamed from: d, reason: collision with root package name */
    public static final D f21206d;

    /* renamed from: e, reason: collision with root package name */
    public static final D f21207e;

    /* renamed from: f, reason: collision with root package name */
    public static final D f21208f;

    /* renamed from: g, reason: collision with root package name */
    public static final D f21209g;

    /* renamed from: h, reason: collision with root package name */
    public static final D f21210h;

    /* renamed from: i, reason: collision with root package name */
    public static final D f21211i;

    /* renamed from: j, reason: collision with root package name */
    public static final D f21212j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ D[] f21213k;

    static {
        D d7 = new D("VOID", 0);
        f21203a = d7;
        D d8 = new D("INT", 1);
        f21204b = d8;
        D d10 = new D("LONG", 2);
        f21205c = d10;
        D d11 = new D("FLOAT", 3);
        f21206d = d11;
        D d12 = new D("DOUBLE", 4);
        f21207e = d12;
        D d13 = new D("BOOLEAN", 5);
        f21208f = d13;
        D d14 = new D("STRING", 6);
        f21209g = d14;
        C1273g c1273g = C1273g.f21270c;
        D d15 = new D("BYTE_STRING", 7);
        f21210h = d15;
        D d16 = new D("ENUM", 8);
        f21211i = d16;
        D d17 = new D("MESSAGE", 9);
        f21212j = d17;
        f21213k = new D[]{d7, d8, d10, d11, d12, d13, d14, d15, d16, d17};
    }

    public static D valueOf(String str) {
        return (D) Enum.valueOf(D.class, str);
    }

    public static D[] values() {
        return (D[]) f21213k.clone();
    }
}
