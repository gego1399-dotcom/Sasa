package Uj;

import Qk.AbstractC0744z;
import ak.InterfaceC1173Q;
import ak.InterfaceC1184c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import lk.InterfaceC4171a;

/* renamed from: Uj.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0959p extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16363c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC0961s f16364d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0959p(AbstractC0961s abstractC0961s, int i10) {
        super(0);
        this.f16363c = i10;
        this.f16364d = abstractC0961s;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10;
        int collectionSizeOrDefault;
        switch (this.f16363c) {
            case 0:
                AbstractC0961s abstractC0961s = this.f16364d;
                int size = (abstractC0961s.isSuspend() ? 1 : 0) + abstractC0961s.getParameters().size();
                int size2 = (abstractC0961s.getParameters().size() + 31) / 32;
                Object[] objArr = new Object[size + size2 + 1];
                Iterator it = abstractC0961s.getParameters().iterator();
                while (it.hasNext()) {
                    V v10 = (V) ((Rj.o) it.next());
                    if (v10.l() && !A0.i(v10.k())) {
                        objArr[v10.i()] = A0.f(com.bumptech.glide.d.z(v10.k()));
                    } else if (v10.m()) {
                        objArr[v10.i()] = AbstractC0961s.i(v10.k());
                    }
                }
                for (int i11 = 0; i11 < size2; i11++) {
                    objArr[size + i11] = 0;
                }
                return objArr;
            case 1:
                return A0.d(this.f16364d.n());
            case 2:
                AbstractC0961s abstractC0961s2 = this.f16364d;
                InterfaceC1184c n = abstractC0961s2.n();
                ArrayList arrayList = new ArrayList();
                int i12 = 0;
                if (abstractC0961s2.p()) {
                    i10 = 0;
                } else {
                    dk.u h6 = A0.h(n);
                    if (h6 != null) {
                        arrayList.add(new V(abstractC0961s2, 0, Rj.n.f14580a, new C0960q(h6, 0)));
                        i10 = 1;
                    } else {
                        i10 = 0;
                    }
                    dk.u A02 = n.A0();
                    if (A02 != null) {
                        arrayList.add(new V(abstractC0961s2, i10, Rj.n.f14581b, new C0960q(A02, 1)));
                        i10++;
                    }
                }
                int size3 = n.o0().size();
                while (i12 < size3) {
                    arrayList.add(new V(abstractC0961s2, i10, Rj.n.f14582c, new r(i12, n)));
                    i12++;
                    i10++;
                }
                if (abstractC0961s2.o() && (n instanceof InterfaceC4171a) && arrayList.size() > 1) {
                    kotlin.collections.p.n(new C1.g(7), arrayList);
                }
                arrayList.trimToSize();
                return arrayList;
            case 3:
                AbstractC0961s abstractC0961s3 = this.f16364d;
                AbstractC0744z returnType = abstractC0961s3.n().getReturnType();
                Intrinsics.checkNotNull(returnType);
                return new n0(returnType, new A.D(26, abstractC0961s3));
            default:
                AbstractC0961s abstractC0961s4 = this.f16364d;
                List typeParameters = abstractC0961s4.n().getTypeParameters();
                Intrinsics.c(typeParameters, "descriptor.typeParameters");
                List<InterfaceC1173Q> list = typeParameters;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                for (InterfaceC1173Q descriptor : list) {
                    Intrinsics.c(descriptor, "descriptor");
                    arrayList2.add(new p0(abstractC0961s4, descriptor));
                }
                return arrayList2;
        }
    }
}
