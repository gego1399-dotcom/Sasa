package ul;

import P4.y;
import al.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.v;
import kotlin.collections.w;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import wl.AbstractC5155i0;
import wl.InterfaceC5162m;

/* loaded from: classes4.dex */
public final class h implements SerialDescriptor, InterfaceC5162m {

    /* renamed from: a, reason: collision with root package name */
    public final String f56459a;

    /* renamed from: b, reason: collision with root package name */
    public final y f56460b;

    /* renamed from: c, reason: collision with root package name */
    public final int f56461c;

    /* renamed from: d, reason: collision with root package name */
    public final List f56462d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f56463e;

    /* renamed from: f, reason: collision with root package name */
    public final String[] f56464f;

    /* renamed from: g, reason: collision with root package name */
    public final SerialDescriptor[] f56465g;

    /* renamed from: h, reason: collision with root package name */
    public final List[] f56466h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean[] f56467i;

    /* renamed from: j, reason: collision with root package name */
    public final Map f56468j;

    /* renamed from: k, reason: collision with root package name */
    public final SerialDescriptor[] f56469k;

    /* renamed from: l, reason: collision with root package name */
    public final Lazy f56470l;

    public h(String serialName, y yVar, int i10, List typeParameters, C5007a c5007a) {
        int collectionSizeOrDefault;
        Intrinsics.d(serialName, "serialName");
        Intrinsics.d(typeParameters, "typeParameters");
        this.f56459a = serialName;
        this.f56460b = yVar;
        this.f56461c = i10;
        this.f56462d = c5007a.f56443b;
        ArrayList arrayList = c5007a.f56444c;
        this.f56463e = CollectionsKt.E0(arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f56464f = strArr;
        this.f56465g = AbstractC5155i0.c(c5007a.f56446e);
        this.f56466h = (List[]) c5007a.f56447f.toArray(new List[0]);
        this.f56467i = CollectionsKt.C0(c5007a.f56448g);
        Intrinsics.d(strArr, "<this>");
        t tVar = new t(2, new com.deliveryhero.perseus.e(15, strArr));
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(tVar, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = tVar.iterator();
        while (true) {
            w wVar = (w) it;
            if (!wVar.f50857a.hasNext()) {
                this.f56468j = kotlin.collections.y.x(arrayList2);
                this.f56469k = AbstractC5155i0.c(typeParameters);
                this.f56470l = LazyKt.lazy(new t6.g(2, this));
                return;
            }
            v vVar = (v) wVar.next();
            arrayList2.add(new Pair(vVar.f50856b, Integer.valueOf(vVar.f50855a)));
        }
    }

    @Override // wl.InterfaceC5162m
    public final Set a() {
        return this.f56463e;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int c(String name) {
        Intrinsics.d(name, "name");
        Integer num = (Integer) this.f56468j.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int d() {
        return this.f56461c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String e(int i10) {
        return this.f56464f[i10];
    }

    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (Intrinsics.areEqual(this.f56459a, serialDescriptor.h()) && Arrays.equals(this.f56469k, ((h) obj).f56469k)) {
                int d7 = serialDescriptor.d();
                int i11 = this.f56461c;
                if (i11 == d7) {
                    for (0; i10 < i11; i10 + 1) {
                        SerialDescriptor[] serialDescriptorArr = this.f56465g;
                        i10 = (Intrinsics.areEqual(serialDescriptorArr[i10].h(), serialDescriptor.g(i10).h()) && Intrinsics.areEqual(serialDescriptorArr[i10].l(), serialDescriptor.g(i10).l())) ? i10 + 1 : 0;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List f(int i10) {
        return this.f56466h[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor g(int i10) {
        return this.f56465g[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return this.f56462d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String h() {
        return this.f56459a;
    }

    public final int hashCode() {
        return ((Number) this.f56470l.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean i(int i10) {
        return this.f56467i[i10];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final y l() {
        return this.f56460b;
    }

    public final String toString() {
        return AbstractC5155i0.l(this);
    }
}
