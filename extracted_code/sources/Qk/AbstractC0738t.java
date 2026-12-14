package Qk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0738t extends e0 implements Tk.c {

    /* renamed from: b, reason: collision with root package name */
    public final F f13054b;

    /* renamed from: c, reason: collision with root package name */
    public final F f13055c;

    public AbstractC0738t(F lowerBound, F upperBound) {
        Intrinsics.d(lowerBound, "lowerBound");
        Intrinsics.d(upperBound, "upperBound");
        this.f13054b = lowerBound;
        this.f13055c = upperBound;
    }

    public abstract F F();

    public abstract String G(Bk.t tVar, Bk.t tVar2);

    @Override // Qk.AbstractC0744z
    public Jk.o n0() {
        return F().n0();
    }

    @Override // Qk.AbstractC0744z
    public final List t() {
        return F().t();
    }

    public String toString() {
        return Bk.o.f2115c.Y(this);
    }

    @Override // Qk.AbstractC0744z
    public final M w() {
        return F().w();
    }

    @Override // Qk.AbstractC0744z
    public final Q x() {
        return F().x();
    }

    @Override // Qk.AbstractC0744z
    public final boolean y() {
        return F().y();
    }
}
