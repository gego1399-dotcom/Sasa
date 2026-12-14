package dk;

import h0.C3487h0;
import j0.C3900a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import y.C5248F;
import y.C5252J;
import zk.C5435f;

/* renamed from: dk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3010f implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42828a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42829b;

    public /* synthetic */ C3010f(int i10, Object obj) {
        this.f42828a = i10;
        this.f42829b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f42828a;
        Object obj = this.f42829b;
        switch (i10) {
            case 0:
                StringBuilder sb2 = new StringBuilder("Scope for type parameter ");
                W7.c cVar = (W7.c) obj;
                sb2.append(((C5435f) cVar.f17630b).b());
                return Mj.a.v(sb2.toString(), ((AbstractC3012h) cVar.f17631c).getUpperBounds());
            case 1:
                C3020p c3020p = (C3020p) obj;
                HashSet hashSet = new HashSet();
                for (C5435f c5435f : (Set) c3020p.f42857e.f42860i.invoke()) {
                    if (c5435f == null) {
                        C3020p.h(5);
                        throw null;
                    }
                    hashSet.addAll((Collection) c3020p.f42854b.invoke(c5435f));
                    hashSet.addAll((Collection) c3020p.f42855c.invoke(c5435f));
                }
                return hashSet;
            case 2:
                return (List) obj;
            case 3:
                ArrayList arrayList = ((C3487h0) obj).f45821a;
                C5252J c5252j = new C5252J(arrayList.size());
                int size = arrayList.size();
                for (int i11 = 0; i11 < size; i11++) {
                    h0.S s6 = (h0.S) arrayList.get(i11);
                    Object obj2 = s6.f45764b;
                    int i12 = s6.f45763a;
                    Object q5 = obj2 != null ? new h0.Q(Integer.valueOf(i12), s6.f45764b) : Integer.valueOf(i12);
                    int f6 = c5252j.f(q5);
                    boolean z5 = f6 < 0;
                    Object obj3 = z5 ? null : c5252j.f57872c[f6];
                    if (obj3 != null) {
                        if (obj3 instanceof C5248F) {
                            C5248F c5248f = (C5248F) obj3;
                            c5248f.g(s6);
                            s6 = c5248f;
                        } else {
                            Object[] objArr = y.P.f57895a;
                            C5248F c5248f2 = new C5248F(2);
                            c5248f2.g(obj3);
                            c5248f2.g(s6);
                            s6 = c5248f2;
                        }
                    }
                    if (z5) {
                        int i13 = ~f6;
                        c5252j.f57871b[i13] = q5;
                        c5252j.f57872c[i13] = s6;
                    } else {
                        c5252j.f57872c[f6] = s6;
                    }
                }
                return new C3900a(c5252j);
            default:
                ((Function0) obj).invoke();
                return Unit.INSTANCE;
        }
    }
}
