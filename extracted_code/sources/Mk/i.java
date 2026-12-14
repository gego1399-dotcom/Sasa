package Mk;

import Ak.C0113j;
import B.V0;
import Fi.N;
import Qk.C0734o;
import ak.InterfaceC1160D;
import ak.InterfaceC1164H;
import ak.InterfaceC1186e;
import ak.InterfaceC1206y;
import ck.C1662a;
import ck.InterfaceC1663b;
import ck.InterfaceC1665d;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import wk.AbstractC5122a;
import wk.C5127f;
import wk.InterfaceC5126e;
import zk.C5431b;

/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Pk.l f10372a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1206y f10373b;

    /* renamed from: c, reason: collision with root package name */
    public final j f10374c;

    /* renamed from: d, reason: collision with root package name */
    public final e f10375d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC0601a f10376e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC1164H f10377f;

    /* renamed from: g, reason: collision with root package name */
    public final j f10378g;

    /* renamed from: h, reason: collision with root package name */
    public final l f10379h;

    /* renamed from: i, reason: collision with root package name */
    public final ik.a f10380i;

    /* renamed from: j, reason: collision with root package name */
    public final m f10381j;

    /* renamed from: k, reason: collision with root package name */
    public final Iterable f10382k;

    /* renamed from: l, reason: collision with root package name */
    public final V0 f10383l;
    public final j m;
    public final InterfaceC1663b n;

    /* renamed from: o, reason: collision with root package name */
    public final InterfaceC1665d f10384o;

    /* renamed from: p, reason: collision with root package name */
    public final C0113j f10385p;

    /* renamed from: q, reason: collision with root package name */
    public final Rk.k f10386q;

    /* renamed from: r, reason: collision with root package name */
    public final C1662a f10387r;

    /* renamed from: s, reason: collision with root package name */
    public final List f10388s;

    /* renamed from: t, reason: collision with root package name */
    public final g f10389t;

    public i(Pk.l lVar, InterfaceC1206y moduleDescriptor, e eVar, InterfaceC0601a interfaceC0601a, InterfaceC1164H interfaceC1164H, l lVar2, m mVar, Iterable fictitiousClassDescriptorFactories, V0 v02, InterfaceC1663b interfaceC1663b, InterfaceC1665d interfaceC1665d, C0113j extensionRegistryLite, Rk.k kVar, N n, List list, int i10) {
        Rk.k kotlinTypeChecker;
        j jVar = j.f10390b;
        j jVar2 = j.f10392d;
        if ((i10 & 65536) != 0) {
            Rk.k.f14603b.getClass();
            kotlinTypeChecker = Rk.j.f14602b;
        } else {
            kotlinTypeChecker = kVar;
        }
        C1662a c1662a = C1662a.f24109e;
        List h6 = (i10 & 524288) != 0 ? kotlin.collections.o.h(C0734o.f13048a) : list;
        Intrinsics.d(moduleDescriptor, "moduleDescriptor");
        Intrinsics.d(fictitiousClassDescriptorFactories, "fictitiousClassDescriptorFactories");
        Intrinsics.d(extensionRegistryLite, "extensionRegistryLite");
        Intrinsics.d(kotlinTypeChecker, "kotlinTypeChecker");
        this.f10372a = lVar;
        this.f10373b = moduleDescriptor;
        this.f10374c = jVar;
        this.f10375d = eVar;
        this.f10376e = interfaceC0601a;
        this.f10377f = interfaceC1164H;
        this.f10378g = jVar2;
        this.f10379h = lVar2;
        this.f10380i = ik.a.f47202a;
        this.f10381j = mVar;
        this.f10382k = fictitiousClassDescriptorFactories;
        this.f10383l = v02;
        this.m = h.f10371a;
        this.n = interfaceC1663b;
        this.f10384o = interfaceC1665d;
        this.f10385p = extensionRegistryLite;
        this.f10386q = kotlinTypeChecker;
        this.f10387r = c1662a;
        this.f10388s = h6;
        this.f10389t = new g(this);
    }

    public final B9.g a(InterfaceC1160D interfaceC1160D, InterfaceC5126e nameResolver, I3.k kVar, C5127f versionRequirementTable, AbstractC5122a metadataVersion, Ok.k kVar2) {
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(versionRequirementTable, "versionRequirementTable");
        Intrinsics.d(metadataVersion, "metadataVersion");
        return new B9.g(this, nameResolver, interfaceC1160D, kVar, versionRequirementTable, metadataVersion, kVar2, (C) null, CollectionsKt.emptyList());
    }

    public final InterfaceC1186e b(C5431b classId) {
        Intrinsics.d(classId, "classId");
        Set set = g.f10368c;
        return this.f10389t.a(classId, null);
    }
}
