package i0;

import S0.C0889y;
import h0.AbstractC3508t;
import h0.C3507s;
import java.util.ArrayList;

/* renamed from: i0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3627b {

    /* renamed from: a, reason: collision with root package name */
    public final C3507s f46529a;

    /* renamed from: b, reason: collision with root package name */
    public C3626a f46530b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f46531c;

    /* renamed from: f, reason: collision with root package name */
    public int f46534f;

    /* renamed from: g, reason: collision with root package name */
    public int f46535g;

    /* renamed from: l, reason: collision with root package name */
    public int f46540l;

    /* renamed from: d, reason: collision with root package name */
    public final C0889y f46532d = new C0889y();

    /* renamed from: e, reason: collision with root package name */
    public boolean f46533e = true;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f46536h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public int f46537i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f46538j = -1;

    /* renamed from: k, reason: collision with root package name */
    public int f46539k = -1;

    public C3627b(C3507s c3507s, C3626a c3626a) {
        this.f46529a = c3507s;
        this.f46530b = c3626a;
    }

    public final void a() {
        c();
        ArrayList arrayList = this.f46536h;
        if (arrayList.isEmpty()) {
            this.f46535g++;
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    public final void b() {
        int i10 = this.f46535g;
        if (i10 > 0) {
            L l10 = this.f46530b.f46528a;
            l10.V(H.f46517d);
            l10.f46524c[l10.f46525d - l10.f46522a[l10.f46523b - 1].f46520b] = i10;
            this.f46535g = 0;
        }
        ArrayList arrayList = this.f46536h;
        if (arrayList.isEmpty()) {
            return;
        }
        C3626a c3626a = this.f46530b;
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i11 = 0; i11 < size; i11++) {
            objArr[i11] = arrayList.get(i11);
        }
        c3626a.getClass();
        if (size != 0) {
            L l11 = c3626a.f46528a;
            l11.V(C3636k.f46550d);
            Rj.J.M(l11, 0, objArr);
        }
        arrayList.clear();
    }

    public final void c() {
        int i10 = this.f46540l;
        if (i10 > 0) {
            int i11 = this.f46537i;
            if (i11 >= 0) {
                b();
                L l10 = this.f46530b.f46528a;
                l10.V(z.f46569d);
                int i12 = l10.f46525d - l10.f46522a[l10.f46523b - 1].f46520b;
                int[] iArr = l10.f46524c;
                iArr[i12] = i11;
                iArr[i12 + 1] = i10;
                this.f46537i = -1;
            } else {
                int i13 = this.f46539k;
                int i14 = this.f46538j;
                b();
                L l11 = this.f46530b.f46528a;
                l11.V(v.f46565d);
                int i15 = l11.f46525d - l11.f46522a[l11.f46523b - 1].f46520b;
                int[] iArr2 = l11.f46524c;
                iArr2[i15 + 1] = i13;
                iArr2[i15] = i14;
                iArr2[i15 + 2] = i10;
                this.f46538j = -1;
                this.f46539k = -1;
            }
            this.f46540l = 0;
        }
    }

    public final void d(boolean z5) {
        C3507s c3507s = this.f46529a;
        int i10 = z5 ? c3507s.f45913G.f45974i : c3507s.f45913G.f45972g;
        int i11 = i10 - this.f46534f;
        if (i11 < 0) {
            AbstractC3508t.c("Tried to seek backward");
        }
        if (i11 > 0) {
            L l10 = this.f46530b.f46528a;
            l10.V(C3629d.f46543d);
            l10.f46524c[l10.f46525d - l10.f46522a[l10.f46523b - 1].f46520b] = i11;
            this.f46534f = i10;
        }
    }

    public final void e(int i10, int i11) {
        if (i11 > 0) {
            if (!(i10 >= 0)) {
                AbstractC3508t.c("Invalid remove index " + i10);
            }
            if (this.f46537i == i10) {
                this.f46540l += i11;
                return;
            }
            c();
            this.f46537i = i10;
            this.f46540l = i11;
        }
    }
}
