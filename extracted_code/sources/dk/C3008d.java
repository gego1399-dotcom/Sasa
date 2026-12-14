package dk;

import ak.InterfaceC1188g;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3008d implements Qk.Q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ok.t f42824a;

    public C3008d(Ok.t tVar) {
        this.f42824a = tVar;
    }

    @Override // Qk.Q
    public final List getParameters() {
        List list = this.f42824a.f11561p;
        if (list != null) {
            return list;
        }
        Intrinsics.k("typeConstructorParameters");
        throw null;
    }

    @Override // Qk.Q
    public final Xj.h i() {
        return Gk.e.e(this.f42824a);
    }

    @Override // Qk.Q
    public final InterfaceC1188g j() {
        return this.f42824a;
    }

    @Override // Qk.Q
    public final Collection k() {
        Collection k10 = this.f42824a.f3().x().k();
        Intrinsics.c(k10, "declarationDescriptor.un…pe.constructor.supertypes");
        return k10;
    }

    @Override // Qk.Q
    public final boolean l() {
        return true;
    }

    public final String toString() {
        return "[typealias " + this.f42824a.getName().b() + ']';
    }
}
