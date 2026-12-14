package com.google.android.gms.internal.auth;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.auth.f0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2057f0 extends AbstractC2061h0 {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f29403c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    @Override // com.google.android.gms.internal.auth.AbstractC2061h0
    public final void a(long j10, Object obj) {
        Object unmodifiableList;
        List list = (List) J0.d(j10, obj);
        if (list instanceof InterfaceC2055e0) {
            unmodifiableList = ((InterfaceC2055e0) list).a();
        } else {
            if (f29403c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof InterfaceC2084t0) && (list instanceof Z)) {
                N n = (N) ((Z) list);
                boolean z5 = n.f29371a;
                if (z5 && z5) {
                    n.f29371a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        J0.j(j10, obj, unmodifiableList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.auth.AbstractC2061h0
    public final void b(long j10, Object obj, Object obj2) {
        C2053d0 c2053d0;
        List list = (List) J0.d(j10, obj2);
        int size = list.size();
        List list2 = (List) J0.d(j10, obj);
        if (list2.isEmpty()) {
            list2 = list2 instanceof InterfaceC2055e0 ? new C2053d0(size) : ((list2 instanceof InterfaceC2084t0) && (list2 instanceof Z)) ? ((Z) list2).l(size) : new ArrayList(size);
            J0.j(j10, obj, list2);
        } else {
            if (f29403c.isAssignableFrom(list2.getClass())) {
                ArrayList arrayList = new ArrayList(list2.size() + size);
                arrayList.addAll(list2);
                J0.j(j10, obj, arrayList);
                c2053d0 = arrayList;
            } else if (list2 instanceof E0) {
                C2053d0 c2053d02 = new C2053d0(list2.size() + size);
                c2053d02.addAll(c2053d02.f29401b.size(), (E0) list2);
                J0.j(j10, obj, c2053d02);
                c2053d0 = c2053d02;
            } else if ((list2 instanceof InterfaceC2084t0) && (list2 instanceof Z)) {
                Z z5 = (Z) list2;
                if (!((N) z5).f29371a) {
                    list2 = z5.l(list2.size() + size);
                    J0.j(j10, obj, list2);
                }
            }
            list2 = c2053d0;
        }
        int size2 = list2.size();
        int size3 = list.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list);
        }
        if (size2 > 0) {
            list = list2;
        }
        J0.j(j10, obj, list);
    }
}
