package Af;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: b, reason: collision with root package name */
    public static final b f810b = new b();

    /* renamed from: c, reason: collision with root package name */
    public static final int f811c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f812d;

    /* renamed from: a, reason: collision with root package name */
    public final a f813a = new a(0);

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f811c = availableProcessors + 1;
        f812d = (availableProcessors * 2) + 1;
    }
}
