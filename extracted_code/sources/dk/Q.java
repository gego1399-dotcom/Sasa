package dk;

import Qk.AbstractC0744z;
import Uj.o0;
import ak.InterfaceC1170N;
import ak.InterfaceC1183b;
import bk.InterfaceC1536h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class Q extends S {

    /* renamed from: l, reason: collision with root package name */
    public final Lazy f42810l;

    public Q(InterfaceC1183b interfaceC1183b, S s6, int i10, InterfaceC1536h interfaceC1536h, C5435f c5435f, AbstractC0744z abstractC0744z, boolean z5, boolean z6, boolean z10, AbstractC0744z abstractC0744z2, InterfaceC1170N interfaceC1170N, Function0 function0) {
        super(interfaceC1183b, s6, i10, interfaceC1536h, c5435f, abstractC0744z, z5, z6, z10, abstractC0744z2, interfaceC1170N);
        this.f42810l = LazyKt.lazy(function0);
    }

    @Override // dk.S
    public final S d3(Yj.g gVar, C5435f c5435f, int i10) {
        InterfaceC1536h annotations = getAnnotations();
        Intrinsics.c(annotations, "annotations");
        AbstractC0744z type = getType();
        Intrinsics.c(type, "type");
        return new Q(gVar, null, i10, annotations, c5435f, type, e3(), this.f42813h, this.f42814i, this.f42815j, InterfaceC1170N.f20014i0, new o0(10, this));
    }
}
