package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public final class J extends L {

    /* renamed from: c, reason: collision with root package name */
    public static final Class f32884c = Collections.unmodifiableList(Collections.EMPTY_LIST).getClass();

    public static List d(long j10, int i10, Object obj) {
        List list = (List) q0.f32967c.i(j10, obj);
        if (list.isEmpty()) {
            List h6 = list instanceof I ? new H(i10) : ((list instanceof Z) && (list instanceof D)) ? ((D) list).i(i10) : new ArrayList(i10);
            q0.p(j10, obj, h6);
            return h6;
        }
        if (f32884c.isAssignableFrom(list.getClass())) {
            ArrayList arrayList = new ArrayList(list.size() + i10);
            arrayList.addAll(list);
            q0.p(j10, obj, arrayList);
            return arrayList;
        }
        if (list instanceof k0) {
            H h10 = new H(list.size() + i10);
            h10.addAll((k0) list);
            q0.p(j10, obj, h10);
            return h10;
        }
        if ((list instanceof Z) && (list instanceof D)) {
            D d7 = (D) list;
            if (!((AbstractC2607b) d7).f32914a) {
                D i11 = d7.i(list.size() + i10);
                q0.p(j10, obj, i11);
                return i11;
            }
        }
        return list;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final void a(long j10, Object obj) {
        Object unmodifiableList;
        List list = (List) q0.f32967c.i(j10, obj);
        if (list instanceof I) {
            unmodifiableList = ((I) list).g();
        } else {
            if (f32884c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof Z) && (list instanceof D)) {
                AbstractC2607b abstractC2607b = (AbstractC2607b) ((D) list);
                if (abstractC2607b.f32914a) {
                    abstractC2607b.f32914a = false;
                    return;
                }
                return;
            }
            unmodifiableList = Collections.unmodifiableList(list);
        }
        q0.p(j10, obj, unmodifiableList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final void b(long j10, Object obj, Object obj2) {
        List list = (List) q0.f32967c.i(j10, obj2);
        List d7 = d(j10, list.size(), obj);
        int size = d7.size();
        int size2 = list.size();
        if (size > 0 && size2 > 0) {
            d7.addAll(list);
        }
        if (size > 0) {
            list = d7;
        }
        q0.p(j10, obj, list);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.L
    public final List c(long j10, Object obj) {
        return d(j10, 10, obj);
    }
}
