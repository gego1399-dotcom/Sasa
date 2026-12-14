package R1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* loaded from: classes.dex */
public class E0 {

    /* renamed from: b, reason: collision with root package name */
    public static final H0 f13088b;

    /* renamed from: a, reason: collision with root package name */
    public final H0 f13089a;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f13088b = (i10 >= 36 ? new u0() : i10 >= 35 ? new t0() : i10 >= 34 ? new s0() : i10 >= 31 ? new r0() : i10 >= 30 ? new q0() : i10 >= 29 ? new p0() : new n0()).b().f13098a.a().f13098a.b().f13098a.c();
    }

    public E0(H0 h02) {
        this.f13089a = h02;
    }

    public void A(int i10) {
    }

    public void B(Rect[][] rectArr) {
    }

    public void C(Rect[][] rectArr) {
    }

    public H0 a() {
        return this.f13089a;
    }

    public H0 b() {
        return this.f13089a;
    }

    public H0 c() {
        return this.f13089a;
    }

    public void d(View view) {
    }

    public void e(H0 h02) {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E0)) {
            return false;
        }
        E0 e02 = (E0) obj;
        return t() == e02.t() && s() == e02.s() && Objects.equals(n(), e02.n()) && Objects.equals(l(), e02.l()) && Objects.equals(h(), e02.h());
    }

    public List<Rect> f(int i10) {
        return Collections.EMPTY_LIST;
    }

    public List<Rect> g(int i10) {
        return Collections.EMPTY_LIST;
    }

    public C0761i h() {
        return null;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(t()), Boolean.valueOf(s()), n(), l(), h());
    }

    public I1.b i(int i10) {
        return I1.b.f6916e;
    }

    public I1.b j(int i10) {
        if ((i10 & 8) == 0) {
            return I1.b.f6916e;
        }
        throw new IllegalArgumentException("Unable to query the maximum insets for IME");
    }

    public I1.b k() {
        return n();
    }

    public I1.b l() {
        return I1.b.f6916e;
    }

    public I1.b m() {
        return n();
    }

    public I1.b n() {
        return I1.b.f6916e;
    }

    public I1.b o() {
        return n();
    }

    public void p(View view) {
    }

    public void q() {
    }

    public H0 r(int i10, int i11, int i12, int i13) {
        return f13088b;
    }

    public boolean s() {
        return false;
    }

    public boolean t() {
        return false;
    }

    public boolean u(int i10) {
        return true;
    }

    public void v(C0765k c0765k) {
    }

    public void w(I1.b[] bVarArr) {
    }

    public void x(I1.b bVar) {
    }

    public void y(H0 h02) {
    }

    public void z(I1.b bVar) {
    }
}
