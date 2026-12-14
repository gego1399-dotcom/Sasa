package com.google.gson.internal.bind;

import com.google.gson.k;
import com.google.gson.l;
import com.google.gson.n;
import com.google.gson.o;
import com.google.gson.q;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Objects;

/* loaded from: classes3.dex */
public final class d extends Qe.b {

    /* renamed from: p, reason: collision with root package name */
    public static final c f33247p = new c();

    /* renamed from: q, reason: collision with root package name */
    public static final q f33248q = new q("closed");
    public final ArrayList m;
    public String n;

    /* renamed from: o, reason: collision with root package name */
    public l f33249o;

    public d() {
        super(f33247p);
        this.m = new ArrayList();
        this.f33249o = n.f33342a;
    }

    @Override // Qe.b
    public final void D() {
        o oVar = new o();
        q(oVar);
        this.m.add(oVar);
    }

    @Override // Qe.b
    public final void F() {
        ArrayList arrayList = this.m;
        if (arrayList.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(p() instanceof o)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // Qe.b
    public final void I0() {
        ArrayList arrayList = this.m;
        if (arrayList.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(p() instanceof k)) {
            throw new IllegalStateException();
        }
        arrayList.remove(arrayList.size() - 1);
    }

    @Override // Qe.b
    public final void N0() {
        k kVar = new k();
        q(kVar);
        this.m.add(kVar);
    }

    @Override // Qe.b
    public final void c(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        }
        if (!(p() instanceof o)) {
            throw new IllegalStateException();
        }
        this.n = str;
    }

    @Override // Qe.b, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ArrayList arrayList = this.m;
        if (!arrayList.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList.add(f33248q);
    }

    @Override // Qe.b
    public final Qe.b e() {
        q(n.f33342a);
        return this;
    }

    @Override // Qe.b, java.io.Flushable
    public final void flush() {
    }

    @Override // Qe.b
    public final void h(double d7) {
        if (this.f12895f || !(Double.isNaN(d7) || Double.isInfinite(d7))) {
            q(new q(Double.valueOf(d7)));
        } else {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d7);
        }
    }

    @Override // Qe.b
    public final void i(long j10) {
        q(new q(Long.valueOf(j10)));
    }

    @Override // Qe.b
    public final void j(Boolean bool) {
        if (bool == null) {
            q(n.f33342a);
        } else {
            q(new q(bool));
        }
    }

    @Override // Qe.b
    public final void k(Number number) {
        if (number == null) {
            q(n.f33342a);
            return;
        }
        if (!this.f12895f) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        q(new q(number));
    }

    @Override // Qe.b
    public final void l(String str) {
        if (str == null) {
            q(n.f33342a);
        } else {
            q(new q(str));
        }
    }

    @Override // Qe.b
    public final void m(boolean z5) {
        q(new q(Boolean.valueOf(z5)));
    }

    public final l p() {
        return (l) j0.f.d(1, this.m);
    }

    public final void q(l lVar) {
        if (this.n != null) {
            if (!(lVar instanceof n) || this.f12898i) {
                ((o) p()).f(this.n, lVar);
            }
            this.n = null;
            return;
        }
        if (this.m.isEmpty()) {
            this.f33249o = lVar;
            return;
        }
        l p10 = p();
        if (!(p10 instanceof k)) {
            throw new IllegalStateException();
        }
        ((k) p10).f(lVar);
    }
}
