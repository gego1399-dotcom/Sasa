package com.incognia.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class U6T {

    /* renamed from: W, reason: collision with root package name */
    public final Map f36486W;

    /* renamed from: b, reason: collision with root package name */
    public final List f36487b;

    public U6T(List list, Map map) {
        this.f36487b = list;
        this.f36486W = map;
    }

    public final int b() {
        Map map = this.f36486W;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((Ox) ((Map.Entry) it.next()).getKey()).b()));
        }
        int size = arrayList.size();
        int i10 = 0;
        int i11 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            i11 |= ((Number) obj).intValue();
        }
        return i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U6T)) {
            return false;
        }
        U6T u6t = (U6T) obj;
        return Intrinsics.areEqual(this.f36487b, u6t.f36487b) && Intrinsics.areEqual(this.f36486W, u6t.f36486W);
    }

    public final int hashCode() {
        return this.f36486W.hashCode() + (this.f36487b.hashCode() * 31);
    }

    public final boolean b(Ox ox) {
        int b7 = ox.b();
        if ((b() & b7) != b7) {
            return false;
        }
        if (Intrinsics.areEqual((Boolean) this.f36486W.get(ox), Boolean.TRUE)) {
            return true;
        }
        Map map = this.f36486W;
        ArrayList arrayList = new ArrayList(map.size());
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add((Ox) ((Map.Entry) it.next()).getKey());
        }
        ArrayList arrayList2 = new ArrayList();
        wNN.b(arrayList2, arrayList, new ArrayList(), 0);
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList2.get(i10);
            i10++;
            List list = (List) obj;
            if (list != null) {
                Iterator it2 = list.iterator();
                int i11 = 0;
                while (it2.hasNext()) {
                    i11 |= ((Ox) it2.next()).b();
                }
                if ((i11 & b7) == b7) {
                    Iterator it3 = list.iterator();
                    boolean z5 = true;
                    while (it3.hasNext()) {
                        z5 &= Intrinsics.areEqual(this.f36486W.get((Ox) it3.next()), Boolean.TRUE);
                    }
                    if (z5) {
                        arrayList3.add(obj);
                    }
                }
            }
        }
        return !arrayList3.isEmpty();
    }
}
