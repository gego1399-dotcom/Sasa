package L6;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    public static final m f9756b = new m(2);

    /* renamed from: c, reason: collision with root package name */
    public static final m f9757c = new m(0);

    /* renamed from: d, reason: collision with root package name */
    public static final m f9758d;

    /* renamed from: e, reason: collision with root package name */
    public static final m f9759e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f9760f;

    /* renamed from: g, reason: collision with root package name */
    public static final C6.h f9761g;

    /* renamed from: h, reason: collision with root package name */
    public static final boolean f9762h;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9763a;

    static {
        m mVar = new m(1);
        f9758d = mVar;
        f9759e = new m(3);
        f9760f = mVar;
        f9761g = C6.h.b(mVar, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f9762h = true;
    }

    public /* synthetic */ m(int i10) {
        this.f9763a = i10;
    }

    public final int a(int i10, int i11, int i12, int i13) {
        switch (this.f9763a) {
            case 0:
                if (b(i10, i11, i12, i13) != 1.0f) {
                    break;
                }
                break;
            case 2:
                if (f9762h) {
                }
                break;
        }
        return 2;
    }

    public final float b(int i10, int i11, int i12, int i13) {
        switch (this.f9763a) {
            case 0:
                return Math.min(1.0f, f9756b.b(i10, i11, i12, i13));
            case 1:
                return Math.max(i12 / i10, i13 / i11);
            case 2:
                if (f9762h) {
                    return Math.min(i12 / i10, i13 / i11);
                }
                if (Math.max(i11 / i13, i10 / i12) == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(r2);
            default:
                return 1.0f;
        }
    }
}
