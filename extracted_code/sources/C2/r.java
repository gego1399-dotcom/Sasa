package C2;

import Ak.C0111h;
import d1.C2836g;
import java.util.NoSuchElementException;

/* loaded from: classes3.dex */
public final class r implements E3.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2371a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f2372b;

    /* renamed from: c, reason: collision with root package name */
    public int f2373c;

    /* renamed from: d, reason: collision with root package name */
    public int f2374d;

    /* renamed from: e, reason: collision with root package name */
    public int f2375e;

    /* renamed from: f, reason: collision with root package name */
    public Object f2376f;

    public /* synthetic */ r() {
    }

    @Override // E3.e
    public int a() {
        y yVar = (y) this.f2376f;
        int i10 = this.f2373c;
        if (i10 == 8) {
            return yVar.z();
        }
        if (i10 == 16) {
            return yVar.G();
        }
        int i11 = this.f2374d;
        this.f2374d = i11 + 1;
        if (i11 % 2 != 0) {
            return this.f2375e & 15;
        }
        int z5 = yVar.z();
        this.f2375e = z5;
        return (z5 & 240) >> 4;
    }

    @Override // E3.e
    public int b() {
        return -1;
    }

    @Override // E3.e
    public int c() {
        return this.f2372b;
    }

    public void d(int i10, int i11) {
        long b7 = d1.D.b(i10, i11);
        ((C0111h) this.f2376f).x(i10, i11, "");
        long J10 = android.support.v4.media.session.a.J(d1.D.b(this.f2372b, this.f2373c), b7);
        l(d1.L.f(J10));
        k(d1.L.e(J10));
        int i12 = this.f2374d;
        if (i12 != -1) {
            long J11 = android.support.v4.media.session.a.J(d1.D.b(i12, this.f2375e), b7);
            if (d1.L.c(J11)) {
                this.f2374d = -1;
                this.f2375e = -1;
            } else {
                this.f2374d = d1.L.f(J11);
                this.f2375e = d1.L.e(J11);
            }
        }
    }

    public char e(int i10) {
        C0111h c0111h = (C0111h) this.f2376f;
        Ac.h hVar = (Ac.h) c0111h.f923e;
        if (hVar != null && i10 >= c0111h.f920b) {
            int f6 = hVar.f746b - hVar.f();
            int i11 = c0111h.f920b;
            if (i10 >= f6 + i11) {
                return ((String) c0111h.f922d).charAt(i10 - ((f6 - c0111h.f921c) + i11));
            }
            int i12 = i10 - i11;
            int i13 = hVar.f747c;
            return i12 < i13 ? ((char[]) hVar.f749e)[i12] : ((char[]) hVar.f749e)[(i12 - i13) + hVar.f748d];
        }
        return ((String) c0111h.f922d).charAt(i10);
    }

    public d1.L f() {
        int i10 = this.f2374d;
        if (i10 != -1) {
            return new d1.L(d1.D.b(i10, this.f2375e));
        }
        return null;
    }

    public long g() {
        int i10 = this.f2374d;
        if (i10 == 0) {
            throw new NoSuchElementException();
        }
        long[] jArr = (long[]) this.f2376f;
        int i11 = this.f2372b;
        long j10 = jArr[i11];
        this.f2372b = this.f2375e & (i11 + 1);
        this.f2374d = i10 - 1;
        return j10;
    }

    public void h(int i10, int i11, String str) {
        C0111h c0111h = (C0111h) this.f2376f;
        if (i10 < 0 || i10 > c0111h.l()) {
            StringBuilder l10 = j0.f.l(i10, "start (", ") offset is outside of text region ");
            l10.append(c0111h.l());
            throw new IndexOutOfBoundsException(l10.toString());
        }
        if (i11 < 0 || i11 > c0111h.l()) {
            StringBuilder l11 = j0.f.l(i11, "end (", ") offset is outside of text region ");
            l11.append(c0111h.l());
            throw new IndexOutOfBoundsException(l11.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(j0.f.g(i10, "Do not set reversed range: ", i11, " > "));
        }
        c0111h.x(i10, i11, str);
        l(str.length() + i10);
        k(str.length() + i10);
        this.f2374d = -1;
        this.f2375e = -1;
    }

    public void i(int i10, int i11) {
        C0111h c0111h = (C0111h) this.f2376f;
        if (i10 < 0 || i10 > c0111h.l()) {
            StringBuilder l10 = j0.f.l(i10, "start (", ") offset is outside of text region ");
            l10.append(c0111h.l());
            throw new IndexOutOfBoundsException(l10.toString());
        }
        if (i11 < 0 || i11 > c0111h.l()) {
            StringBuilder l11 = j0.f.l(i11, "end (", ") offset is outside of text region ");
            l11.append(c0111h.l());
            throw new IndexOutOfBoundsException(l11.toString());
        }
        if (i10 >= i11) {
            throw new IllegalArgumentException(j0.f.g(i10, "Do not set reversed or empty range: ", i11, " > "));
        }
        this.f2374d = i10;
        this.f2375e = i11;
    }

    public void j(int i10, int i11) {
        C0111h c0111h = (C0111h) this.f2376f;
        if (i10 < 0 || i10 > c0111h.l()) {
            StringBuilder l10 = j0.f.l(i10, "start (", ") offset is outside of text region ");
            l10.append(c0111h.l());
            throw new IndexOutOfBoundsException(l10.toString());
        }
        if (i11 < 0 || i11 > c0111h.l()) {
            StringBuilder l11 = j0.f.l(i11, "end (", ") offset is outside of text region ");
            l11.append(c0111h.l());
            throw new IndexOutOfBoundsException(l11.toString());
        }
        if (i10 > i11) {
            throw new IllegalArgumentException(j0.f.g(i10, "Do not set reversed range: ", i11, " > "));
        }
        l(i10);
        k(i11);
    }

    public void k(int i10) {
        if (!(i10 >= 0)) {
            j1.a.a("Cannot set selectionEnd to a negative value: " + i10);
        }
        this.f2373c = i10;
    }

    public void l(int i10) {
        if (!(i10 >= 0)) {
            j1.a.a("Cannot set selectionStart to a negative value: " + i10);
        }
        this.f2372b = i10;
    }

    public String toString() {
        switch (this.f2371a) {
            case 2:
                return ((C0111h) this.f2376f).toString();
            default:
                return super.toString();
        }
    }

    public r(C2836g c2836g, long j10) {
        String str = c2836g.f41673b;
        C0111h c0111h = new C0111h();
        c0111h.f922d = str;
        c0111h.f920b = -1;
        c0111h.f921c = -1;
        this.f2376f = c0111h;
        this.f2372b = d1.L.f(j10);
        this.f2373c = d1.L.e(j10);
        this.f2374d = -1;
        this.f2375e = -1;
        int f6 = d1.L.f(j10);
        int e10 = d1.L.e(j10);
        if (f6 < 0 || f6 > str.length()) {
            StringBuilder l10 = j0.f.l(f6, "start (", ") offset is outside of text region ");
            l10.append(str.length());
            throw new IndexOutOfBoundsException(l10.toString());
        }
        if (e10 < 0 || e10 > str.length()) {
            StringBuilder l11 = j0.f.l(e10, "end (", ") offset is outside of text region ");
            l11.append(str.length());
            throw new IndexOutOfBoundsException(l11.toString());
        }
        if (f6 > e10) {
            throw new IllegalArgumentException(j0.f.g(f6, "Do not set reversed range: ", e10, " > "));
        }
    }

    public r(D2.e eVar) {
        y yVar = eVar.f3167b;
        this.f2376f = yVar;
        yVar.M(12);
        this.f2373c = yVar.D() & 255;
        this.f2372b = yVar.D();
    }
}
