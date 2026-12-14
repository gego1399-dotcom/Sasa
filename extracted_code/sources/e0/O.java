package e0;

import A0.C0076u;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3327b;
import g0.AbstractC3347v;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class O extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final O f43369d;

    /* renamed from: e, reason: collision with root package name */
    public static final O f43370e;

    /* renamed from: f, reason: collision with root package name */
    public static final O f43371f;

    /* renamed from: g, reason: collision with root package name */
    public static final O f43372g;

    /* renamed from: h, reason: collision with root package name */
    public static final O f43373h;

    /* renamed from: i, reason: collision with root package name */
    public static final O f43374i;

    /* renamed from: j, reason: collision with root package name */
    public static final O f43375j;

    /* renamed from: k, reason: collision with root package name */
    public static final O f43376k;

    /* renamed from: l, reason: collision with root package name */
    public static final O f43377l;
    public static final O m;
    public static final O n;

    /* renamed from: o, reason: collision with root package name */
    public static final O f43378o;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43379c;

    static {
        int i10 = 0;
        f43369d = new O(i10, 0);
        f43370e = new O(i10, 1);
        f43371f = new O(i10, 2);
        f43372g = new O(i10, 3);
        f43373h = new O(i10, 4);
        f43374i = new O(i10, 5);
        f43375j = new O(i10, 6);
        f43376k = new O(i10, 7);
        f43377l = new O(i10, 8);
        m = new O(i10, 9);
        n = new O(i10, 10);
        f43378o = new O(i10, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O(int i10, int i11) {
        super(i10);
        this.f43379c = i11;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f43379c) {
            case 0:
                h0.P0 p02 = P.f43390a;
                long j10 = AbstractC3327b.f44895t;
                return new N(j10, AbstractC3327b.f44887j, AbstractC3327b.u, AbstractC3327b.f44888k, AbstractC3327b.f44882e, AbstractC3327b.f44897w, AbstractC3327b.f44889l, AbstractC3327b.f44898x, AbstractC3327b.m, AbstractC3327b.f44876H, AbstractC3327b.f44891p, AbstractC3327b.f44877I, AbstractC3327b.f44892q, AbstractC3327b.f44878a, AbstractC3327b.f44884g, AbstractC3327b.f44899y, AbstractC3327b.n, AbstractC3327b.f44875G, AbstractC3327b.f44890o, j10, AbstractC3327b.f44883f, AbstractC3327b.f44881d, AbstractC3327b.f44879b, AbstractC3327b.f44885h, AbstractC3327b.f44880c, AbstractC3327b.f44886i, AbstractC3327b.f44893r, AbstractC3327b.f44894s, AbstractC3327b.f44896v, AbstractC3327b.f44900z, AbstractC3327b.f44874F, AbstractC3327b.f44869A, AbstractC3327b.f44870B, AbstractC3327b.f44871C, AbstractC3327b.f44872D, AbstractC3327b.f44873E);
            case 1:
                return Boolean.TRUE;
            case 2:
                return new C0076u(C0076u.f320b);
            case 3:
                return Boolean.TRUE;
            case 4:
                return new q1.i(48);
            case 5:
                return UUID.randomUUID();
            case 6:
                return new C3103e1();
            case 7:
                return Boolean.FALSE;
            case 8:
                return new o1();
            case 9:
                return new q1.i(0);
            case 10:
                return AbstractC3347v.f45073a;
            case 11:
                return new K1();
            default:
                return new J1(-3.4028235E38f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
        }
    }
}
