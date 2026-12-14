package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: B.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0130d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0152o f1146a = new C0152o(Float.POSITIVE_INFINITY);

    /* renamed from: b, reason: collision with root package name */
    public static final C0154p f1147b = new C0154p(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: c, reason: collision with root package name */
    public static final C0156q f1148c = new C0156q(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: d, reason: collision with root package name */
    public static final r f1149d = new r(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);

    /* renamed from: e, reason: collision with root package name */
    public static final C0152o f1150e = new C0152o(Float.NEGATIVE_INFINITY);

    /* renamed from: f, reason: collision with root package name */
    public static final C0154p f1151f = new C0154p(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: g, reason: collision with root package name */
    public static final C0156q f1152g = new C0156q(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: h, reason: collision with root package name */
    public static final r f1153h = new r(Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY, Float.NEGATIVE_INFINITY);

    /* renamed from: i, reason: collision with root package name */
    public static final float[] f1154i = new float[91];

    /* renamed from: j, reason: collision with root package name */
    public static final Q0 f1155j = new Q0(new C0157q0(3), new C0157q0(20));

    /* renamed from: k, reason: collision with root package name */
    public static final Q0 f1156k = new Q0(new C0157q0(4), new C0157q0(5));

    /* renamed from: l, reason: collision with root package name */
    public static final Q0 f1157l = new Q0(new C0157q0(6), new C0157q0(7));
    public static final Q0 m = new Q0(new C0157q0(8), new C0157q0(9));
    public static final Q0 n = new Q0(new C0157q0(10), new C0157q0(11));

    /* renamed from: o, reason: collision with root package name */
    public static final Q0 f1158o = new Q0(new C0157q0(12), new C0157q0(13));

    /* renamed from: p, reason: collision with root package name */
    public static final Q0 f1159p = new Q0(new C0157q0(14), new C0157q0(15));

    /* renamed from: q, reason: collision with root package name */
    public static final Q0 f1160q = new Q0(new C0157q0(16), new C0157q0(17));

    /* renamed from: r, reason: collision with root package name */
    public static final Q0 f1161r = new Q0(new C0157q0(18), new C0157q0(19));

    public static C0128c a(float f6) {
        return new C0128c(Float.valueOf(f6), f1155j, Float.valueOf(0.01f), 8);
    }

    public static C0150n b(float f6, float f10, int i10) {
        if ((i10 & 2) != 0) {
            f10 = BitmapDescriptorFactory.HUE_RED;
        }
        return new C0150n(f1155j, Float.valueOf(f6), new C0152o(f10), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public static final G c(K k10, float f6, E e10, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        return d(k10, Float.valueOf(BitmapDescriptorFactory.HUE_RED), Float.valueOf(f6), f1155j, e10, (i11 & 8) != 0 ? "FloatAnimation" : "", interfaceC3500o, 33208 | ((i10 << 3) & 458752), 0);
    }

    public static final G d(K k10, Number number, Number number2, Q0 q02, E e10, String str, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        K k11;
        Number number3;
        Number number4;
        E e11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        h0.W w6 = C3498n.f45850a;
        if (K5 == w6) {
            k11 = k10;
            number3 = number;
            number4 = number2;
            e11 = e10;
            G g8 = new G(k11, number3, number4, q02, e11);
            c3507s.g0(g8);
            K5 = g8;
        } else {
            k11 = k10;
            number3 = number;
            number4 = number2;
            e11 = e10;
        }
        G g9 = (G) K5;
        boolean z5 = (((57344 & i10) ^ 24576) > 16384 && c3507s.h(e11)) || (i10 & 24576) == 16384;
        Object K9 = c3507s.K();
        if (z5 || K9 == w6) {
            K9 = new L(number3, g9, number4, e11);
            c3507s.g0(K9);
        }
        C3474b.h((Function0) K9, c3507s);
        boolean h6 = c3507s.h(k11);
        Object K10 = c3507s.K();
        if (h6 || K10 == w6) {
            K10 = new M(0, k11, g9);
            c3507s.g0(K10);
        }
        C3474b.d(g9, (Function1) K10, c3507s);
        return g9;
    }

    public static final AbstractC0159s e(AbstractC0159s abstractC0159s) {
        AbstractC0159s c2 = abstractC0159s.c();
        int b7 = c2.b();
        for (int i10 = 0; i10 < b7; i10++) {
            c2.e(abstractC0159s.a(i10), i10);
        }
        return c2;
    }

    public static C0150n f(C0150n c0150n, float f6) {
        float f10 = ((C0152o) c0150n.f1236c).f1242a;
        return new C0150n(c0150n.f1234a, Float.valueOf(f6), new C0152o(f10), c0150n.f1237d, c0150n.f1238e, c0150n.f1239f);
    }

    public static E g(InterfaceC0169x interfaceC0169x) {
        Y y6 = Y.f1088a;
        return new E(interfaceC0169x, 0);
    }

    public static final K h(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        if (K5 == C3498n.f45850a) {
            K5 = new K();
            c3507s.g0(K5);
        }
        K k10 = (K) K5;
        k10.a(c3507s, 0);
        return k10;
    }

    public static C0149m0 i(float f6, Object obj, int i10) {
        if ((i10 & 2) != 0) {
            f6 = 1500.0f;
        }
        if ((i10 & 4) != 0) {
            obj = null;
        }
        return new C0149m0(1.0f, f6, obj);
    }

    public static P0 j(int i10, int i11, InterfaceC0171y interfaceC0171y, int i12) {
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            interfaceC0171y = AbstractC0173z.f1319a;
        }
        return new P0(i10, i11, interfaceC0171y);
    }
}
