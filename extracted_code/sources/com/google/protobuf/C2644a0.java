package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.protobuf.a0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2644a0 extends AbstractC2648c0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f33439c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(long j10, int i10, Object obj) {
        List list = (List) N0.f33398c.k(j10, obj);
        if (list.isEmpty()) {
            List y6 = list instanceof Z ? new Y(i10) : ((list instanceof InterfaceC2683u0) && (list instanceof U)) ? ((U) list).i(i10) : new ArrayList(i10);
            N0.p(j10, obj, y6);
            return y6;
        }
        if (f33439c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i10);
            arrayList.addAll(list);
            N0.p(j10, obj, arrayList);
            return arrayList;
        }
        if (list instanceof H0) {
            Y y10 = new Y(list.size() + i10);
            y10.addAll((H0) list);
            N0.p(j10, obj, y10);
            return y10;
        }
        if ((list instanceof InterfaceC2683u0) && (list instanceof U)) {
            U u = (U) list;
            if (!((AbstractC2649d) u).f33442a) {
                U i11 = u.i(list.size() + i10);
                N0.p(j10, obj, i11);
                return i11;
            }
        }
        return list;
    }

    @Override // com.google.protobuf.AbstractC2648c0
    public final void a(long j10, Object obj) {
        Object unmodifiableList;
        List list = (List) N0.f33398c.k(j10, obj);
        if (list instanceof Z) {
            unmodifiableList = ((Z) list).g();
        } else {
            if (f33439c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC2683u0) && (list instanceof U)) {
                AbstractC2649d abstractC2649d = (AbstractC2649d) ((U) list);
                if (abstractC2649d.f33442a) {
                    abstractC2649d.f33442a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        N0.p(j10, obj, unmodifiableList);
    }

    @Override // com.google.protobuf.AbstractC2648c0
    public final void b(long j10, Object obj, Object obj2) {
        List list = (List) N0.f33398c.k(j10, obj2);
        List d7 = d(j10, list.size(), obj);
        int size = d7.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d7.addAll(list);
        }
        if (size > 0) {
            list = d7;
        }
        N0.p(j10, obj, list);
    }

    @Override // com.google.protobuf.AbstractC2648c0
    public final List c(long j10, Object obj) {
        return d(j10, 10, obj);
    }
}
