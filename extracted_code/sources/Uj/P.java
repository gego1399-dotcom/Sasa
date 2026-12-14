package Uj;

import dc.C2914i0;
import fk.C3318b;
import gk.AbstractC3410e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import q8.AbstractC4648a;
import sk.C4809e;
import tk.EnumC4889a;
import zk.C5431b;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class P extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16268c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f16269d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ P(Q q5, int i10) {
        super(0);
        this.f16268c = i10;
        this.f16269d = q5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v16, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ?? h6;
        switch (this.f16268c) {
            case 0:
                t0 t0Var = this.f16269d.f16271c;
                Rj.x xVar = Q.f16270g[0];
                fk.c cVar = (fk.c) t0Var.invoke();
                if (cVar != null) {
                    Ml.g gVar = cVar.f44781b;
                    String[] strArr = (String[]) gVar.f10460e;
                    String[] strArr2 = (String[]) gVar.f10462g;
                    if (strArr != null && strArr2 != null) {
                        Pair i10 = yk.h.i(strArr, strArr2);
                        return new Triple((yk.g) i10.f50799a, (uk.C) i10.f50800b, (yk.f) gVar.f10459d);
                    }
                }
                return null;
            default:
                Q q5 = this.f16269d;
                t0 t0Var2 = q5.f16271c;
                Rj.x xVar2 = Q.f16270g[0];
                fk.c cVar2 = (fk.c) t0Var2.invoke();
                if (cVar2 == null) {
                    return Jk.n.f8587b;
                }
                t0 t0Var3 = q5.f16247a;
                Rj.x xVar3 = C.f16246b[0];
                Object invoke = t0Var3.invoke();
                Intrinsics.c(invoke, "<get-moduleData>(...)");
                C2914i0 c2914i0 = ((fk.f) invoke).f44786b;
                C4809e c4809e = (C4809e) c2914i0.f42131c;
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c2914i0.f42132d;
                Class cls = cVar2.f44780a;
                C5431b a2 = AbstractC3410e.a(cls);
                Object obj = concurrentHashMap.get(a2);
                if (obj == null) {
                    C5432c g8 = AbstractC3410e.a(cls).g();
                    Intrinsics.c(g8, "fileClass.classId.packageFqName");
                    Ml.g gVar2 = cVar2.f44781b;
                    EnumC4889a enumC4889a = (EnumC4889a) gVar2.f10458c;
                    EnumC4889a enumC4889a2 = EnumC4889a.MULTIFILE_CLASS;
                    if (enumC4889a == enumC4889a2) {
                        String[] strArr3 = (String[]) gVar2.f10460e;
                        if (enumC4889a != enumC4889a2) {
                            strArr3 = null;
                        }
                        List o3 = strArr3 != null ? ArraysKt.o(strArr3) : null;
                        if (o3 == null) {
                            o3 = CollectionsKt.emptyList();
                        }
                        h6 = new ArrayList();
                        Iterator it = o3.iterator();
                        while (it.hasNext()) {
                            C5431b j10 = C5431b.j(new C5432c(Hk.b.d((String) it.next()).f6682a.replace('/', '.')));
                            C3318b c3318b = (C3318b) c2914i0.f42130b;
                            Intrinsics.d(c4809e.c().f10374c, "<this>");
                            fk.c c2 = AbstractC4648a.c(c3318b, j10, yk.f.f58555g);
                            if (c2 != null) {
                                h6.add(c2);
                            }
                        }
                    } else {
                        h6 = kotlin.collections.o.h(cVar2);
                    }
                    Zj.k kVar = new Zj.k(c4809e.c().f10373b, g8, 1);
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = ((Iterable) h6).iterator();
                    while (it2.hasNext()) {
                        Ok.q a10 = c4809e.a(kVar, (fk.c) it2.next());
                        if (a10 != null) {
                            arrayList.add(a10);
                        }
                    }
                    Jk.o t9 = Cm.l.t("package " + g8 + " (" + cVar2 + ')', CollectionsKt.G0(arrayList));
                    Object putIfAbsent = concurrentHashMap.putIfAbsent(a2, t9);
                    obj = putIfAbsent == null ? t9 : putIfAbsent;
                }
                Intrinsics.c(obj, "cache.getOrPut(fileClass…ileClass)\", scopes)\n    }");
                return (Jk.o) obj;
        }
    }
}
