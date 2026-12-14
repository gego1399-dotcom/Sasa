package dk;

import Qk.AbstractC0744z;
import Qk.a0;
import ak.AbstractC1196o;
import ak.C1195n;
import ak.InterfaceC1166J;
import ak.InterfaceC1170N;
import ak.InterfaceC1179X;
import ak.InterfaceC1183b;
import ak.InterfaceC1184c;
import ak.InterfaceC1191j;
import ak.InterfaceC1192k;
import ak.InterfaceC1193l;
import bk.InterfaceC1536h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public class S extends T implements InterfaceC1166J, InterfaceC1179X {

    /* renamed from: f, reason: collision with root package name */
    public final int f42811f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f42812g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f42813h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f42814i;

    /* renamed from: j, reason: collision with root package name */
    public final AbstractC0744z f42815j;

    /* renamed from: k, reason: collision with root package name */
    public final S f42816k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(InterfaceC1183b containingDeclaration, S s6, int i10, InterfaceC1536h annotations, C5435f name, AbstractC0744z outType, boolean z5, boolean z6, boolean z10, AbstractC0744z abstractC0744z, InterfaceC1170N source) {
        super(containingDeclaration, annotations, name, outType, source);
        Intrinsics.d(containingDeclaration, "containingDeclaration");
        Intrinsics.d(annotations, "annotations");
        Intrinsics.d(name, "name");
        Intrinsics.d(outType, "outType");
        Intrinsics.d(source, "source");
        this.f42811f = i10;
        this.f42812g = z5;
        this.f42813h = z6;
        this.f42814i = z10;
        this.f42815j = abstractC0744z;
        this.f42816k = s6 == null ? this : s6;
    }

    @Override // ak.InterfaceC1179X
    public final /* bridge */ /* synthetic */ Ek.g B1() {
        return null;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return interfaceC1193l.v(this, obj);
    }

    @Override // ak.InterfaceC1172P
    public final InterfaceC1192k c(a0 substitutor) {
        Intrinsics.d(substitutor, "substitutor");
        if (substitutor.f13018a.e()) {
            return this;
        }
        throw new UnsupportedOperationException();
    }

    public S d3(Yj.g gVar, C5435f c5435f, int i10) {
        InterfaceC1536h annotations = getAnnotations();
        Intrinsics.c(annotations, "annotations");
        AbstractC0744z type = getType();
        Intrinsics.c(type, "type");
        return new S(gVar, null, i10, annotations, c5435f, type, e3(), this.f42813h, this.f42814i, this.f42815j, InterfaceC1170N.f20014i0);
    }

    public final boolean e3() {
        return this.f42812g && ((InterfaceC1184c) j()).l() != 2;
    }

    @Override // dk.AbstractC3018n, ak.InterfaceC1191j
    /* renamed from: f3, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1183b j() {
        InterfaceC1191j j10 = super.j();
        Intrinsics.b(j10, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        return (InterfaceC1183b) j10;
    }

    @Override // dk.AbstractC3018n
    /* renamed from: g3, reason: merged with bridge method [inline-methods] */
    public final S c3() {
        S s6 = this.f42816k;
        return s6 == this ? this : s6.c3();
    }

    @Override // ak.InterfaceC1194m, ak.InterfaceC1205x
    public final C1195n getVisibility() {
        C1195n LOCAL = AbstractC1196o.f20043f;
        Intrinsics.c(LOCAL, "LOCAL");
        return LOCAL;
    }

    @Override // ak.InterfaceC1183b
    public final Collection k() {
        int collectionSizeOrDefault;
        Collection k10 = j().k();
        Intrinsics.c(k10, "containingDeclaration.overriddenDescriptors");
        Collection collection = k10;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((S) ((InterfaceC1183b) it.next()).o0().get(this.f42811f));
        }
        return arrayList;
    }

    @Override // ak.InterfaceC1179X
    public final boolean z0() {
        return false;
    }
}
