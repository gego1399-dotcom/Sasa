package nk;

import Rd.A0;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import mk.C4327a;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class x extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53286c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AbstractC4436A f53287d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x(AbstractC4436A abstractC4436A, int i10) {
        super(0);
        this.f53286c = i10;
        this.f53287d = abstractC4436A;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f53286c) {
            case 0:
                Jk.f kindFilter = Jk.f.m;
                Jk.o.f8588a.getClass();
                Jk.l nameFilter = Jk.m.f8586b;
                Intrinsics.d(kindFilter, "kindFilter");
                List list = kindFilter.f8572a;
                Intrinsics.d(nameFilter, "nameFilter");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                boolean a2 = kindFilter.a(Jk.f.f8566l);
                AbstractC4436A abstractC4436A = this.f53287d;
                ik.b bVar = ik.b.f47206d;
                if (a2) {
                    for (C5435f c5435f : abstractC4436A.h(kindFilter, nameFilter)) {
                        nameFilter.invoke(c5435f);
                        A0.c(linkedHashSet, abstractC4436A.b(c5435f, bVar));
                    }
                }
                if (kindFilter.a(Jk.f.f8563i) && !list.contains(Jk.b.f8552a)) {
                    for (C5435f c5435f2 : abstractC4436A.i(kindFilter, nameFilter)) {
                        nameFilter.invoke(c5435f2);
                        linkedHashSet.addAll(abstractC4436A.d(c5435f2, bVar));
                    }
                }
                if (kindFilter.a(Jk.f.f8564j) && !list.contains(Jk.b.f8552a)) {
                    for (C5435f c5435f3 : abstractC4436A.o(kindFilter)) {
                        nameFilter.invoke(c5435f3);
                        linkedHashSet.addAll(abstractC4436A.c(c5435f3, bVar));
                    }
                }
                return CollectionsKt.G0(linkedHashSet);
            case 1:
                return this.f53287d.h(Jk.f.f8567o, null);
            case 2:
                return this.f53287d.k();
            case 3:
                return this.f53287d.i(Jk.f.f8568p, null);
            case 4:
                return this.f53287d.o(Jk.f.f8569q);
            default:
                ((C4327a) this.f53287d.f53191b.f9360b).f52088h.getClass();
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AbstractC4436A abstractC4436A, gk.x xVar, lk.f fVar) {
        super(0);
        this.f53286c = 5;
        this.f53287d = abstractC4436A;
    }
}
