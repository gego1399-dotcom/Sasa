package I4;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final b f7473c;

    /* renamed from: d, reason: collision with root package name */
    public static final b f7474d;

    /* renamed from: e, reason: collision with root package name */
    public static final b f7475e;

    /* renamed from: f, reason: collision with root package name */
    public static final b f7476f;

    /* renamed from: g, reason: collision with root package name */
    public static final b f7477g;

    /* renamed from: h, reason: collision with root package name */
    public static final b f7478h;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7479a;

    /* renamed from: b, reason: collision with root package name */
    public final String f7480b;

    static {
        int i10 = 0;
        f7473c = new b("NONE", i10);
        f7474d = new b("FULL", i10);
        int i11 = 1;
        f7475e = new b("FLAT", i11);
        f7476f = new b("HALF_OPENED", i11);
        int i12 = 2;
        f7477g = new b("FOLD", i12);
        f7478h = new b("HINGE", i12);
    }

    public /* synthetic */ b(String str, int i10) {
        this.f7479a = i10;
        this.f7480b = str;
    }

    public final String toString() {
        switch (this.f7479a) {
        }
        return this.f7480b;
    }
}
