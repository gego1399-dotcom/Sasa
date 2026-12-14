package B0;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final long f1329a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f1330b;

    /* renamed from: c, reason: collision with root package name */
    public static final long f1331c;

    /* renamed from: d, reason: collision with root package name */
    public static final long f1332d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f1333e = 0;

    static {
        long j10 = 3;
        long j11 = j10 << 32;
        f1329a = (0 & 4294967295L) | j11;
        f1330b = (1 & 4294967295L) | j11;
        f1331c = j11 | (2 & 4294967295L);
        f1332d = (j10 & 4294967295L) | (4 << 32);
    }

    public static final boolean a(long j10, long j11) {
        return j10 == j11;
    }

    public static String b(long j10) {
        return a(j10, f1329a) ? "Rgb" : a(j10, f1330b) ? "Xyz" : a(j10, f1331c) ? "Lab" : a(j10, f1332d) ? "Cmyk" : "Unknown";
    }
}
