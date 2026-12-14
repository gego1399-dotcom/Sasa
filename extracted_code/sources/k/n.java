package K;

import A.B;
import F.EnumC0338i0;
import Q0.N;
import dl.G;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class n implements N {

    /* renamed from: a, reason: collision with root package name */
    public final o f8709a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8710b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8711c;

    /* renamed from: d, reason: collision with root package name */
    public final float f8712d;

    /* renamed from: e, reason: collision with root package name */
    public final N f8713e;

    /* renamed from: f, reason: collision with root package name */
    public final float f8714f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f8715g;

    /* renamed from: h, reason: collision with root package name */
    public final G f8716h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC4633e f8717i;

    /* renamed from: j, reason: collision with root package name */
    public final long f8718j;

    /* renamed from: k, reason: collision with root package name */
    public final List f8719k;

    /* renamed from: l, reason: collision with root package name */
    public final int f8720l;
    public final int m;
    public final int n;

    /* renamed from: o, reason: collision with root package name */
    public final EnumC0338i0 f8721o;

    /* renamed from: p, reason: collision with root package name */
    public final int f8722p;

    /* renamed from: q, reason: collision with root package name */
    public final int f8723q;

    public n(o oVar, int i10, boolean z5, float f6, N n, float f10, boolean z6, G g8, InterfaceC4633e interfaceC4633e, long j10, List list, int i11, int i12, int i13, EnumC0338i0 enumC0338i0, int i14, int i15) {
        this.f8709a = oVar;
        this.f8710b = i10;
        this.f8711c = z5;
        this.f8712d = f6;
        this.f8713e = n;
        this.f8714f = f10;
        this.f8715g = z6;
        this.f8716h = g8;
        this.f8717i = interfaceC4633e;
        this.f8718j = j10;
        this.f8719k = list;
        this.f8720l = i11;
        this.m = i12;
        this.n = i13;
        this.f8721o = enumC0338i0;
        this.f8722p = i14;
        this.f8723q = i15;
    }

    @Override // Q0.N
    public final Map a() {
        return this.f8713e.a();
    }

    @Override // Q0.N
    public final void b() {
        this.f8713e.b();
    }

    @Override // Q0.N
    public final Function1 c() {
        return this.f8713e.c();
    }

    public final n d(int i10, boolean z5) {
        o oVar;
        if (this.f8715g) {
            return null;
        }
        List list = this.f8719k;
        if (list.isEmpty() || (oVar = this.f8709a) == null) {
            return null;
        }
        int i11 = oVar.n;
        int i12 = this.f8710b - i10;
        if (i12 < 0 || i12 >= i11) {
            return null;
        }
        o oVar2 = (o) CollectionsKt.J(list);
        o oVar3 = (o) CollectionsKt.V(list);
        if (oVar2.f8737p || oVar3.f8737p) {
            return null;
        }
        int i13 = this.m;
        int i14 = this.f8720l;
        if (i10 < 0) {
            if (Math.min((oVar2.f8735l + oVar2.n) - i14, (oVar3.f8735l + oVar3.n) - i13) <= (-i10)) {
                return null;
            }
        } else if (Math.min(i14 - oVar2.f8735l, i13 - oVar3.f8735l) <= i10) {
            return null;
        }
        int size = list.size();
        for (int i15 = 0; i15 < size; i15++) {
            o oVar4 = (o) list.get(i15);
            boolean z6 = oVar4.f8726c;
            int[] iArr = oVar4.f8739r;
            if (!oVar4.f8737p) {
                oVar4.f8735l += i10;
                int length = iArr.length;
                for (int i16 = 0; i16 < length; i16++) {
                    int i17 = i16 & 1;
                    if ((z6 && i17 != 0) || (!z6 && i17 == 0)) {
                        iArr[i16] = iArr[i16] + i10;
                    }
                }
                if (z5) {
                    int size2 = oVar4.f8725b.size();
                    for (int i18 = 0; i18 < size2; i18++) {
                        B.u(oVar4.f8734k.f20756a.g(oVar4.f8732i));
                    }
                }
            }
        }
        return new n(this.f8709a, i12, this.f8711c || i10 > 0, i10, this.f8713e, this.f8714f, this.f8715g, this.f8716h, this.f8717i, this.f8718j, this.f8719k, this.f8720l, this.m, this.n, this.f8721o, this.f8722p, this.f8723q);
    }

    public final long e() {
        N n = this.f8713e;
        return (n.getWidth() << 32) | (n.getHeight() & 4294967295L);
    }

    @Override // Q0.N
    public final int getHeight() {
        return this.f8713e.getHeight();
    }

    @Override // Q0.N
    public final int getWidth() {
        return this.f8713e.getWidth();
    }
}
