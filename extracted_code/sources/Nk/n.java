package nk;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class n extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f53258c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f53259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n(o oVar, int i10) {
        super(0);
        this.f53258c = i10;
        this.f53259d = oVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        switch (this.f53258c) {
            case 0:
                Collection c2 = this.f53259d.f53260o.c();
                ArrayList arrayList = new ArrayList();
                for (Object obj : c2) {
                    if (((gk.x) obj).f45519a.isEnumConstant()) {
                        arrayList.add(obj);
                    }
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
                int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
                if (l10 < 16) {
                    l10 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    linkedHashMap.put(((gk.x) next).c(), next);
                }
                return linkedHashMap;
            case 1:
                Class<?>[] declaredClasses = this.f53259d.f53260o.f45513a.getDeclaredClasses();
                Intrinsics.c(declaredClasses, "klass.declaredClasses");
                return CollectionsKt.K0(al.m.p2(al.m.o2(al.m.f2(ArraysKt.p(declaredClasses), gk.o.f45510c), gk.p.f45511c)));
            default:
                o oVar = this.f53259d;
                return kotlin.collections.G.q(oVar.a(), oVar.g());
        }
    }
}
