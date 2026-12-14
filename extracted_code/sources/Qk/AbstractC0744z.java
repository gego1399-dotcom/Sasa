package Qk;

import bk.InterfaceC1529a;
import bk.InterfaceC1536h;
import java.util.List;

/* renamed from: Qk.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0744z implements InterfaceC1529a, Tk.c {

    /* renamed from: a, reason: collision with root package name */
    public int f13065a;

    public abstract e0 A();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0744z)) {
            return false;
        }
        AbstractC0744z abstractC0744z = (AbstractC0744z) obj;
        if (y() == abstractC0744z.y()) {
            return AbstractC0722c.u(Rk.m.f14606a, A(), abstractC0744z.A());
        }
        return false;
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        return AbstractC0731l.a(w());
    }

    public final int hashCode() {
        int hashCode;
        int i10 = this.f13065a;
        if (i10 != 0) {
            return i10;
        }
        if (AbstractC0722c.j(this)) {
            hashCode = super.hashCode();
        } else {
            hashCode = (y() ? 1 : 0) + ((t().hashCode() + (x().hashCode() * 31)) * 31);
        }
        this.f13065a = hashCode;
        return hashCode;
    }

    public abstract Jk.o n0();

    public abstract List t();

    public abstract M w();

    public abstract Q x();

    public abstract boolean y();

    public abstract AbstractC0744z z(Rk.f fVar);
}
