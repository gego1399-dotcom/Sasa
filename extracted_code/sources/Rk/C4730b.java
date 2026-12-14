package rk;

import Qk.AbstractC0744z;
import ak.InterfaceC1170N;
import ak.InterfaceC1186e;
import bk.InterfaceC1530b;
import java.util.Map;
import zk.C5432c;

/* renamed from: rk.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4730b implements InterfaceC1530b {

    /* renamed from: a, reason: collision with root package name */
    public static final C4730b f54644a = new C4730b();

    @Override // bk.InterfaceC1530b
    public final Map a() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // bk.InterfaceC1530b
    public final InterfaceC1170N b() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    @Override // bk.InterfaceC1530b
    public final C5432c c() {
        InterfaceC1186e d7 = Gk.e.d(this);
        if (d7 != null) {
            if (Sk.i.f(d7)) {
                d7 = null;
            }
            if (d7 != null) {
                return Gk.e.c(d7);
            }
        }
        return null;
    }

    @Override // bk.InterfaceC1530b
    public final AbstractC0744z getType() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters");
    }

    public final String toString() {
        return "[EnhancedType]";
    }
}
