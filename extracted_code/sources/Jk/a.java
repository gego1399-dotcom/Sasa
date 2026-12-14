package Jk;

import ak.InterfaceC1188g;
import ak.InterfaceC1189h;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class a implements o {

    /* renamed from: b, reason: collision with root package name */
    public final String f8550b;

    /* renamed from: c, reason: collision with root package name */
    public final o[] f8551c;

    public a(String str, o[] oVarArr) {
        this.f8550b = str;
        this.f8551c = oVarArr;
    }

    @Override // Jk.o
    public final Set a() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (o oVar : this.f8551c) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, oVar.a());
        }
        return linkedHashSet;
    }

    @Override // Jk.q
    public final InterfaceC1188g b(C5435f name, ik.b location) {
        Intrinsics.d(name, "name");
        Intrinsics.d(location, "location");
        InterfaceC1188g interfaceC1188g = null;
        for (o oVar : this.f8551c) {
            InterfaceC1188g b7 = oVar.b(name, location);
            if (b7 != null) {
                if (!(b7 instanceof InterfaceC1189h) || !((InterfaceC1189h) b7).r1()) {
                    return b7;
                }
                if (interfaceC1188g == null) {
                    interfaceC1188g = b7;
                }
            }
        }
        return interfaceC1188g;
    }

    @Override // Jk.o
    public final Collection c(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        o[] oVarArr = this.f8551c;
        int length = oVarArr.length;
        if (length == 0) {
            return CollectionsKt.emptyList();
        }
        if (length == 1) {
            return oVarArr[0].c(name, bVar);
        }
        Collection collection = null;
        for (o oVar : oVarArr) {
            collection = AbstractC2205j0.n(collection, oVar.c(name, bVar));
        }
        return collection == null ? kotlin.collections.u.f50854a : collection;
    }

    @Override // Jk.o
    public final Collection d(C5435f name, ik.b bVar) {
        Intrinsics.d(name, "name");
        o[] oVarArr = this.f8551c;
        int length = oVarArr.length;
        if (length == 0) {
            return CollectionsKt.emptyList();
        }
        if (length == 1) {
            return oVarArr[0].d(name, bVar);
        }
        Collection collection = null;
        for (o oVar : oVarArr) {
            collection = AbstractC2205j0.n(collection, oVar.d(name, bVar));
        }
        return collection == null ? kotlin.collections.u.f50854a : collection;
    }

    @Override // Jk.q
    public final Collection e(f kindFilter, Function1 nameFilter) {
        Intrinsics.d(kindFilter, "kindFilter");
        Intrinsics.d(nameFilter, "nameFilter");
        o[] oVarArr = this.f8551c;
        int length = oVarArr.length;
        if (length == 0) {
            return CollectionsKt.emptyList();
        }
        if (length == 1) {
            return oVarArr[0].e(kindFilter, nameFilter);
        }
        Collection collection = null;
        for (o oVar : oVarArr) {
            collection = AbstractC2205j0.n(collection, oVar.e(kindFilter, nameFilter));
        }
        return collection == null ? kotlin.collections.u.f50854a : collection;
    }

    @Override // Jk.o
    public final Set f() {
        return Hf.c.z(ArraysKt.n(this.f8551c));
    }

    @Override // Jk.o
    public final Set g() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (o oVar : this.f8551c) {
            CollectionsKt__MutableCollectionsKt.addAll(linkedHashSet, oVar.g());
        }
        return linkedHashSet;
    }

    public final String toString() {
        return this.f8550b;
    }
}
