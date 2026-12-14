package Sk;

import P2.u;
import ak.C1195n;
import ak.InterfaceC1170N;
import ak.InterfaceC1182a;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import ak.InterfaceC1191j;
import ak.InterfaceC1200s;
import ak.InterfaceC1201t;
import bk.InterfaceC1536h;
import dk.AbstractC3023t;
import dk.L;
import h1.AbstractC3533l;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class b extends L {
    @Override // dk.AbstractC3023t, ak.InterfaceC1184c
    public final /* bridge */ /* synthetic */ InterfaceC1184c I1(InterfaceC1186e interfaceC1186e, int i10, C1195n c1195n) {
        I1(interfaceC1186e, i10, c1195n);
        return this;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1184c
    public final void d2(Collection overriddenDescriptors) {
        Intrinsics.d(overriddenDescriptors, "overriddenDescriptors");
    }

    @Override // dk.AbstractC3023t
    /* renamed from: e3 */
    public final L I1(InterfaceC1191j newOwner, int i10, C1195n visibility) {
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "modality");
        Intrinsics.d(visibility, "visibility");
        AbstractC3533l.p(2, "kind");
        return this;
    }

    @Override // dk.L, dk.AbstractC3023t
    public final AbstractC3023t f3(int i10, InterfaceC1191j newOwner, InterfaceC1201t interfaceC1201t, InterfaceC1170N interfaceC1170N, InterfaceC1536h annotations, C5435f c5435f) {
        Intrinsics.d(newOwner, "newOwner");
        AbstractC3533l.p(i10, "kind");
        Intrinsics.d(annotations, "annotations");
        return this;
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1201t
    public final boolean isSuspend() {
        return false;
    }

    @Override // dk.L, dk.AbstractC3023t, ak.InterfaceC1201t
    public final InterfaceC1200s j2() {
        return new u(11, this);
    }

    @Override // dk.AbstractC3023t, ak.InterfaceC1183b
    public final Object w1(InterfaceC1182a interfaceC1182a) {
        return null;
    }
}
