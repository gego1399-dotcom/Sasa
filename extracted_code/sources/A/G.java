package A;

import A0.C0076u;
import B.AbstractC0130d;
import B.C0154p;
import B.Q0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class G extends Lambda implements Function1 {

    /* renamed from: d, reason: collision with root package name */
    public static final G f20d;

    /* renamed from: e, reason: collision with root package name */
    public static final G f21e;

    /* renamed from: f, reason: collision with root package name */
    public static final G f22f;

    /* renamed from: g, reason: collision with root package name */
    public static final G f23g;

    /* renamed from: h, reason: collision with root package name */
    public static final G f24h;

    /* renamed from: i, reason: collision with root package name */
    public static final G f25i;

    /* renamed from: j, reason: collision with root package name */
    public static final G f26j;

    /* renamed from: k, reason: collision with root package name */
    public static final G f27k;

    /* renamed from: l, reason: collision with root package name */
    public static final G f28l;
    public static final G m;
    public static final G n;

    /* renamed from: o, reason: collision with root package name */
    public static final G f29o;

    /* renamed from: p, reason: collision with root package name */
    public static final G f30p;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f31c;

    static {
        int i10 = 1;
        f20d = new G(i10, 0);
        f21e = new G(i10, 1);
        f22f = new G(i10, 2);
        f23g = new G(i10, 3);
        f24h = new G(i10, 4);
        f25i = new G(i10, 5);
        f26j = new G(i10, 6);
        f27k = new G(i10, 7);
        f28l = new G(i10, 8);
        m = new G(i10, 9);
        n = new G(i10, 10);
        f29o = new G(i10, 11);
        f30p = new G(i10, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ G(int i10, int i11) {
        super(i10);
        this.f31c = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f31c) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 2:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return bool3;
            case 3:
                long a2 = C0076u.a(((C0076u) obj).f328a, B0.d.f1357x);
                return new B.r(C0076u.d(a2), C0076u.h(a2), C0076u.g(a2), C0076u.e(a2));
            case 4:
                return new Q0(f23g, new P(0, (B0.c) obj));
            case 5:
                long j10 = ((A0.W) obj).f285a;
                return new C0154p(A0.W.b(j10), A0.W.c(j10));
            case 6:
                C0154p c0154p = (C0154p) obj;
                return new A0.W(A0.M.h(c0154p.f1245a, c0154p.f1246b));
            case 7:
                return AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, null, 7);
            case 8:
                long j11 = ((q1.r) obj).f54258a;
                long j12 = 0;
                return new q1.r((j12 & 4294967295L) | (j12 << 32));
            case 9:
                ((Number) obj).intValue();
                return 0;
            case 10:
                long j13 = ((q1.r) obj).f54258a;
                long j14 = 0;
                return new q1.r((j14 & 4294967295L) | (j14 << 32));
            case 11:
                ((Number) obj).intValue();
                return 0;
            default:
                return Z.f91c;
        }
    }
}
