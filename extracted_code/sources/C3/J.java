package c3;

import d3.AbstractC2855f;
import java.util.List;

/* loaded from: classes3.dex */
public final class J implements f3.t {

    /* renamed from: a, reason: collision with root package name */
    public final f3.t f23275a;

    /* renamed from: b, reason: collision with root package name */
    public final z2.S f23276b;

    public J(f3.t tVar, z2.S s6) {
        this.f23275a = tVar;
        this.f23276b = s6;
    }

    @Override // f3.t
    public final boolean a(int i10, long j10) {
        return this.f23275a.a(i10, j10);
    }

    @Override // f3.t
    public final void b(long j10, long j11, long j12, List list, d3.n[] nVarArr) {
        this.f23275a.b(j10, j11, j12, list, nVarArr);
    }

    @Override // f3.t
    public final int c(androidx.media3.common.b bVar) {
        return this.f23275a.l(this.f23276b.a(bVar));
    }

    @Override // f3.t
    public final int d() {
        return this.f23275a.d();
    }

    @Override // f3.t
    public final androidx.media3.common.b e(int i10) {
        return this.f23276b.f58810d[this.f23275a.f(i10)];
    }

    public final boolean equals(Object obj) {
        if (v(obj) && (obj instanceof J)) {
            return this.f23276b.equals(((J) obj).f23276b);
        }
        return false;
    }

    @Override // f3.t
    public final int f(int i10) {
        return this.f23275a.f(i10);
    }

    @Override // f3.t
    public final void g() {
        this.f23275a.g();
    }

    @Override // f3.t
    public final boolean h(int i10, long j10) {
        return this.f23275a.h(i10, j10);
    }

    public final int hashCode() {
        return this.f23276b.hashCode() + (this.f23275a.hashCode() * 31);
    }

    @Override // f3.t
    public final void i(float f6) {
        this.f23275a.i(f6);
    }

    @Override // f3.t
    public final Object j() {
        return this.f23275a.j();
    }

    @Override // f3.t
    public final void k() {
        this.f23275a.k();
    }

    @Override // f3.t
    public final int l(int i10) {
        return this.f23275a.l(i10);
    }

    @Override // f3.t
    public final int length() {
        return this.f23275a.length();
    }

    @Override // f3.t
    public final boolean m(long j10, AbstractC2855f abstractC2855f, List list) {
        return this.f23275a.m(j10, abstractC2855f, list);
    }

    @Override // f3.t
    public final z2.S n() {
        return this.f23276b;
    }

    @Override // f3.t
    public final void o(boolean z5) {
        this.f23275a.o(z5);
    }

    @Override // f3.t
    public final void p() {
        this.f23275a.p();
    }

    @Override // f3.t
    public final int q(long j10, List list) {
        return this.f23275a.q(j10, list);
    }

    @Override // f3.t
    public final int r() {
        return this.f23275a.r();
    }

    @Override // f3.t
    public final androidx.media3.common.b s() {
        return this.f23276b.f58810d[this.f23275a.r()];
    }

    @Override // f3.t
    public final int t() {
        return this.f23275a.t();
    }

    @Override // f3.t
    public final void u() {
        this.f23275a.u();
    }

    public final boolean v(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof J) {
            return this.f23275a.equals(((J) obj).f23275a);
        }
        return false;
    }
}
