package Uj;

import Gl.C0409f;
import Qk.AbstractC0744z;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import h1.AbstractC3533l;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import x8.AbstractC5192a;

/* renamed from: Uj.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0964v extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16387c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0966x f16388d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f16389e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0964v(C0966x c0966x, A a2, int i10) {
        super(0);
        this.f16387c = i10;
        this.f16388d = c0966x;
        this.f16389e = a2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Field declaredField;
        int collectionSizeOrDefault;
        int i10 = this.f16387c;
        A a2 = this.f16389e;
        C0966x c0966x = this.f16388d;
        switch (i10) {
            case 0:
                Class cls = a2.f16241b;
                InterfaceC1186e a10 = c0966x.a();
                if (a10.P1() != 6) {
                    return null;
                }
                if (a10.a1()) {
                    LinkedHashSet linkedHashSet = Xj.d.f18393a;
                    if (!AbstractC5192a.G(a10)) {
                        declaredField = cls.getEnclosingClass().getDeclaredField(a10.getName().b());
                        Object obj = declaredField.get(null);
                        Intrinsics.b(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                        return obj;
                    }
                }
                declaredField = cls.getDeclaredField("INSTANCE");
                Object obj2 = declaredField.get(null);
                Intrinsics.b(obj2, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
                return obj2;
            case 1:
                Collection<AbstractC0744z> k10 = c0966x.a().v().k();
                Intrinsics.c(k10, "descriptor.typeConstructor.supertypes");
                ArrayList arrayList = new ArrayList(k10.size());
                for (AbstractC0744z kotlinType : k10) {
                    Intrinsics.c(kotlinType, "kotlinType");
                    arrayList.add(new n0(kotlinType, new C0409f(kotlinType, c0966x, a2, 3)));
                }
                if (!Xj.h.F(c0966x.a())) {
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            int P12 = Ck.f.c(((n0) it.next()).i()).P1();
                            AbstractC3533l.z(P12, "getClassDescriptorForType(it.type).kind");
                            if (P12 == 2 || P12 == 5) {
                            }
                        }
                    }
                    arrayList.add(new n0(Gk.e.e(c0966x.a()).e(), C0965w.f16391c));
                }
                return Rd.A0.o(arrayList);
            default:
                List o3 = c0966x.a().o();
                Intrinsics.c(o3, "descriptor.declaredTypeParameters");
                List<InterfaceC1173Q> list = o3;
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
                ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
                for (InterfaceC1173Q descriptor : list) {
                    Intrinsics.c(descriptor, "descriptor");
                    arrayList2.add(new p0(a2, descriptor));
                }
                return arrayList2;
        }
    }
}
