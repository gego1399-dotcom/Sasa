package Nk;

import A.D;
import B.V0;
import Jk.o;
import Mk.i;
import Mk.k;
import Ok.q;
import Pk.l;
import ak.InterfaceC1160D;
import ak.InterfaceC1206y;
import dc.C2912h0;
import dk.AbstractC3003C;
import kotlin.jvm.internal.Intrinsics;
import uk.C;
import uk.E;
import uk.K;
import uk.L;
import vk.C5070a;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class d extends AbstractC3003C implements InterfaceC1160D {

    /* renamed from: g, reason: collision with root package name */
    public final C5070a f10851g;

    /* renamed from: h, reason: collision with root package name */
    public final C2912h0 f10852h;

    /* renamed from: i, reason: collision with root package name */
    public final V0 f10853i;

    /* renamed from: j, reason: collision with root package name */
    public E f10854j;

    /* renamed from: k, reason: collision with root package name */
    public q f10855k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C5432c fqName, l lVar, InterfaceC1206y module, E e10, C5070a c5070a) {
        super(module, fqName);
        Intrinsics.d(fqName, "fqName");
        Intrinsics.d(module, "module");
        this.f10851g = c5070a;
        L l10 = e10.f55982d;
        Intrinsics.c(l10, "proto.strings");
        K k10 = e10.f55983e;
        Intrinsics.c(k10, "proto.qualifiedNames");
        C2912h0 c2912h0 = new C2912h0(l10, k10);
        this.f10852h = c2912h0;
        this.f10853i = new V0(e10, c2912h0, c5070a, new k(0, this));
        this.f10854j = e10;
    }

    public final void e3(i components) {
        Intrinsics.d(components, "components");
        E e10 = this.f10854j;
        if (e10 == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f10854j = null;
        C c2 = e10.f55984f;
        Intrinsics.c(c2, "proto.`package`");
        this.f10855k = new q(this, c2, this.f10852h, this.f10851g, null, components, "scope of " + this, new D(10, this));
    }

    @Override // ak.InterfaceC1160D
    public final o n0() {
        q qVar = this.f10855k;
        if (qVar != null) {
            return qVar;
        }
        Intrinsics.k("_memberScope");
        throw null;
    }

    @Override // dk.AbstractC3003C, dk.AbstractC3017m
    public final String toString() {
        return "builtins package fragment for " + this.f42759e + " from " + Gk.e.j(this);
    }
}
