package dk;

import M0.C0585d;
import Qk.AbstractC0744z;
import Qk.a0;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1172P;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1189h;
import ak.InterfaceC1191j;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;
import zk.AbstractC5437h;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class O extends AbstractC3023t implements N {

    /* renamed from: G, reason: collision with root package name */
    public static final C3004D f42804G;

    /* renamed from: D, reason: collision with root package name */
    public final Pk.o f42805D;

    /* renamed from: E, reason: collision with root package name */
    public final Ok.t f42806E;

    /* renamed from: F, reason: collision with root package name */
    public C3013i f42807F;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        xVar.h(new kotlin.jvm.internal.p(xVar.b(O.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"));
        f42804G = new C3004D();
    }

    public O(Pk.o oVar, Ok.t tVar, C3013i c3013i, N n, InterfaceC1536h interfaceC1536h, int i10, InterfaceC1170N interfaceC1170N) {
        super(i10, tVar, n, interfaceC1170N, interfaceC1536h, AbstractC5437h.f59222e);
        this.f42805D = oVar;
        this.f42806E = tVar;
        C0585d c0585d = new C0585d(27, this, c3013i);
        Pk.l lVar = (Pk.l) oVar;
        lVar.getClass();
        new Pk.h(lVar, c0585d);
        this.f42807F = c3013i;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1184c
    public final InterfaceC1184c I1(InterfaceC1186e newOwner, int i10, C1195n visibility) {
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "modality");
        Intrinsics.d(visibility, "visibility");
        AbstractC3533l.p(2, "kind");
        C3022s j32 = j3(a0.f13017b);
        j32.f42863b = newOwner;
        j32.f42864c = i10;
        j32.f42865d = visibility;
        j32.f42867f = 2;
        j32.m = false;
        InterfaceC1172P g32 = j32.f42882x.g3(j32);
        Intrinsics.b(g32, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (N) g32;
    }

    @Override // ak.InterfaceC1190i
    public final boolean f1() {
        return this.f42807F.f42838D;
    }

    @Override // dk.AbstractC3023t
    public final AbstractC3023t f3(int i10, InterfaceC1191j newOwner, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h annotations, C5435f c5435f) {
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "kind");
        Intrinsics.d(annotations, "annotations");
        if (i10 != 1) {
        }
        return new O(this.f42805D, this.f42806E, this.f42807F, this, annotations, 1, interfaceC1170N);
    }

    @Override // ak.InterfaceC1190i
    public final InterfaceC1186e g1() {
        InterfaceC1186e g12 = this.f42807F.g1();
        Intrinsics.c(g12, "underlyingConstructorDescriptor.constructedClass");
        return g12;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1183b
    public final AbstractC0744z getReturnType() {
        AbstractC0744z abstractC0744z = this.f42888g;
        Intrinsics.checkNotNull(abstractC0744z);
        return abstractC0744z;
    }

    @Override // dk.AbstractC3018n, ak.InterfaceC1191j
    public final InterfaceC1189h j() {
        return this.f42806E;
    }

    @Override // dk.AbstractC3018n
    /* renamed from: o3, reason: merged with bridge method [inline-methods] */
    public final N c3() {
        InterfaceC1201t c32 = super.c3();
        Intrinsics.b(c32, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (N) c32;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t, ak.InterfaceC1172P
    /* renamed from: p3, reason: merged with bridge method [inline-methods] */
    public final O c(a0 substitutor) {
        Intrinsics.d(substitutor, "substitutor");
        InterfaceC1201t c2 = super.c(substitutor);
        Intrinsics.b(c2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        O o3 = (O) c2;
        AbstractC0744z abstractC0744z = o3.f42888g;
        Intrinsics.checkNotNull(abstractC0744z);
        C3013i c4 = this.f42807F.a().c(a0.d(abstractC0744z));
        if (c4 == null) {
            return null;
        }
        o3.f42807F = c4;
        return o3;
    }

    @Override // dk.AbstractC3018n, ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        return this.f42806E;
    }
}
