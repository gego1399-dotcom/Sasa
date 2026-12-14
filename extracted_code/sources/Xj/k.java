package Xj;

import ak.InterfaceC1164H;
import dk.C3001A;
import dk.C3016l;
import dk.w;
import dk.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class k extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18418c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3001A f18419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(C3001A c3001a, int i10) {
        super(0);
        this.f18418c = i10;
        this.f18419d = c3001a;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int collectionSizeOrDefault;
        switch (this.f18418c) {
            case 0:
                return ((w) this.f18419d.Q1(n.f18482h)).f42915g;
            case 1:
                return new Zj.h(this.f18419d);
            default:
                C3001A c3001a = this.f18419d;
                z zVar = c3001a.f42748g;
                if (zVar == null) {
                    StringBuilder sb2 = new StringBuilder("Dependencies of module ");
                    String str = c3001a.getName().f59215a;
                    Intrinsics.c(str, "name.toString()");
                    sb2.append(str);
                    sb2.append(" were not set before querying module content");
                    throw new AssertionError(sb2.toString());
                }
                List list = zVar.f42922a;
                c3001a.c3();
                list.contains(c3001a);
                List list2 = list;
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    ((C3001A) it.next()).getClass();
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    InterfaceC1164H interfaceC1164H = ((C3001A) it2.next()).f42749h;
                    Intrinsics.checkNotNull(interfaceC1164H);
                    arrayList.add(interfaceC1164H);
                }
                return new C3016l(arrayList, "CompositeProvider@ModuleDescriptor for " + c3001a.getName());
        }
    }
}
