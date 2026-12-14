package K;

import A.B;
import Q0.a0;
import Q0.b0;
import Q0.c0;
import Q0.d0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.List;
import kotlin.KotlinNothingValueException;
import t0.C4828i;
import t0.InterfaceC4823d;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public final int f8724a;

    /* renamed from: b, reason: collision with root package name */
    public final List f8725b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8726c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC4823d f8727d;

    /* renamed from: e, reason: collision with root package name */
    public final C4828i f8728e;

    /* renamed from: f, reason: collision with root package name */
    public final q1.t f8729f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8730g;

    /* renamed from: h, reason: collision with root package name */
    public final long f8731h;

    /* renamed from: i, reason: collision with root package name */
    public final Object f8732i;

    /* renamed from: j, reason: collision with root package name */
    public final Object f8733j;

    /* renamed from: k, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.c f8734k;

    /* renamed from: l, reason: collision with root package name */
    public int f8735l;
    public final int m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final int f8736o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f8737p;

    /* renamed from: q, reason: collision with root package name */
    public int f8738q = LinearLayoutManager.INVALID_OFFSET;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f8739r;

    public o(int i10, List list, boolean z5, InterfaceC4823d interfaceC4823d, C4828i c4828i, q1.t tVar, int i11, int i12, int i13, long j10, Object obj, Object obj2, androidx.compose.foundation.lazy.layout.c cVar, long j11) {
        this.f8724a = i10;
        this.f8725b = list;
        this.f8726c = z5;
        this.f8727d = interfaceC4823d;
        this.f8728e = c4828i;
        this.f8729f = tVar;
        this.f8730g = i13;
        this.f8731h = j10;
        this.f8732i = obj;
        this.f8733j = obj2;
        this.f8734k = cVar;
        int size = list.size();
        int i14 = 0;
        int i15 = 0;
        for (int i16 = 0; i16 < size; i16++) {
            b0 b0Var = (b0) list.get(i16);
            boolean z6 = this.f8726c;
            i14 += z6 ? b0Var.f12598b : b0Var.f12597a;
            i15 = Math.max(i15, !z6 ? b0Var.f12598b : b0Var.f12597a);
        }
        this.m = i14;
        int i17 = i14 + this.f8730g;
        this.n = i17 >= 0 ? i17 : 0;
        this.f8736o = i15;
        this.f8739r = new int[this.f8725b.size() * 2];
    }

    public final long a(int i10) {
        if (i10 == 0 && this.f8725b.size() == 0) {
            if (this.f8726c) {
                return (4294967295L & this.f8735l) | (0 << 32);
            }
            return (4294967295L & 0) | (this.f8735l << 32);
        }
        int[] iArr = this.f8739r;
        return (4294967295L & iArr[r7 + 1]) | (iArr[i10 * 2] << 32);
    }

    public final void b(a0 a0Var) {
        if (this.f8738q == Integer.MIN_VALUE) {
            H.b.a("position() should be called first");
        }
        List list = this.f8725b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            b0 b0Var = (b0) list.get(i10);
            boolean z5 = this.f8726c;
            if (z5) {
                int i11 = b0Var.f12598b;
            } else {
                int i12 = b0Var.f12597a;
            }
            long a2 = a(i10);
            B.u(this.f8734k.f20756a.g(this.f8732i));
            long c2 = q1.n.c(a2, this.f8731h);
            if (z5) {
                c0 c0Var = d0.f12607a;
                a0Var.getClass();
                a0.a(a0Var, b0Var);
                b0Var.Z(q1.n.c(c2, b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, c0Var);
            } else {
                c0 c0Var2 = d0.f12607a;
                if (a0Var.c() == q1.t.f54259a || a0Var.e() == 0) {
                    a0.a(a0Var, b0Var);
                    b0Var.Z(q1.n.c(c2, b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, c0Var2);
                } else {
                    int e10 = (a0Var.e() - b0Var.f12597a) - ((int) (c2 >> 32));
                    a0.a(a0Var, b0Var);
                    b0Var.Z(q1.n.c((((int) (c2 & 4294967295L)) & 4294967295L) | (e10 << 32), b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, c0Var2);
                }
            }
        }
    }

    public final void c(int i10, int i11, int i12) {
        int i13;
        this.f8735l = i10;
        boolean z5 = this.f8726c;
        this.f8738q = z5 ? i12 : i11;
        List list = this.f8725b;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            b0 b0Var = (b0) list.get(i14);
            int i15 = i14 * 2;
            int[] iArr = this.f8739r;
            if (z5) {
                InterfaceC4823d interfaceC4823d = this.f8727d;
                if (interfaceC4823d == null) {
                    H.b.b("null horizontalAlignment when isVertical == true");
                    throw new KotlinNothingValueException();
                }
                iArr[i15] = interfaceC4823d.a(b0Var.f12597a, i11, this.f8729f);
                iArr[i15 + 1] = i10;
                i13 = b0Var.f12598b;
            } else {
                iArr[i15] = i10;
                int i16 = i15 + 1;
                C4828i c4828i = this.f8728e;
                if (c4828i == null) {
                    H.b.b("null verticalAlignment when isVertical == false");
                    throw new KotlinNothingValueException();
                }
                iArr[i16] = c4828i.a(b0Var.f12598b, i12);
                i13 = b0Var.f12597a;
            }
            i10 += i13;
        }
    }
}
