package dk;

import fe.C3304a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final List f42922a;

    /* renamed from: b, reason: collision with root package name */
    public final List f42923b;

    public z(int i10, List list, List directExpectedByDependencies) {
        switch (i10) {
            case 1:
                if (list.size() != directExpectedByDependencies.size() - 1) {
                    throw new IllegalArgumentException("Number of posts need to be n-1 for n hashes in CompoundHash");
                }
                this.f42922a = list;
                this.f42923b = directExpectedByDependencies;
                return;
            default:
                Intrinsics.d(directExpectedByDependencies, "directExpectedByDependencies");
                this.f42922a = list;
                this.f42923b = directExpectedByDependencies;
                return;
        }
    }

    public static void a(le.r rVar, N0.c cVar) {
        if (!rVar.F0()) {
            if (rVar.isEmpty()) {
                throw new IllegalArgumentException("Can't calculate hash on empty node!");
            }
            if (rVar instanceof le.f) {
                ((le.f) rVar).n(new le.g(cVar), true);
                return;
            } else {
                throw new IllegalStateException("Expected children node, but got: " + rVar);
            }
        }
        cVar.e();
        cVar.f10471a = cVar.f10472b;
        ((StringBuilder) cVar.f10474d).append(((le.n) rVar).q(2));
        cVar.f10473c = true;
        C3304a c3304a = (C3304a) cVar.f10478h;
        c3304a.getClass();
        if (((StringBuilder) cVar.f10474d).length() > c3304a.f44676a) {
            if (cVar.c(cVar.f10472b).isEmpty() || !cVar.c(cVar.f10472b).w().equals(le.c.f51391d)) {
                cVar.d();
            }
        }
    }
}
