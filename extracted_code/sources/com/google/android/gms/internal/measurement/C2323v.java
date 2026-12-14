package com.google.android.gms.internal.measurement;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.measurement.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2323v extends AbstractMap {

    /* renamed from: f, reason: collision with root package name */
    public static final C2303t f30458f = new C2303t(1);

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f30459a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f30460b;

    /* renamed from: c, reason: collision with root package name */
    public final C2313u f30461c;

    /* renamed from: d, reason: collision with root package name */
    public Integer f30462d;

    /* renamed from: e, reason: collision with root package name */
    public String f30463e;

    /* JADX WARN: Code restructure failed: missing block: B:59:0x016d, code lost:
    
        if (r8 < 0) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.internal.measurement.v, java.util.AbstractMap] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.google.android.gms.internal.measurement.v] */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2323v(com.google.android.gms.internal.measurement.C2323v r21, com.google.android.gms.internal.measurement.C2323v r22) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.C2323v.<init>(com.google.android.gms.internal.measurement.v, com.google.android.gms.internal.measurement.v):void");
    }

    public static boolean b(int i10, int i11) {
        return i10 > 16 && i10 * 9 > i11 * 10;
    }

    public final int a(Map.Entry entry, int i10, int i11, Object[] objArr, int[] iArr) {
        C2313u c2313u = (C2313u) entry.getValue();
        int n = c2313u.n() - c2313u.f();
        System.arraycopy(c2313u.f30439b.f30459a, c2313u.f(), objArr, i11, n);
        objArr[i10] = new AbstractMap.SimpleImmutableEntry((String) entry.getKey(), new C2313u(this, i10));
        int i12 = i11 + n;
        iArr[i10 + 1] = i12;
        return i12;
    }

    public final Map.Entry c(int i10) {
        if (i10 < this.f30460b[0]) {
            return (Map.Entry) this.f30459a[i10];
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.f30461c;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.f30462d == null) {
            this.f30462d = Integer.valueOf(super.hashCode());
        }
        return this.f30462d.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.f30463e == null) {
            this.f30463e = super.toString();
        }
        return this.f30463e;
    }

    public C2323v() {
        List list = Collections.EMPTY_LIST;
        this.f30461c = new C2313u(this, -1);
        this.f30462d = null;
        this.f30463e = null;
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            int size = list.size();
            Object[] objArr = new Object[size];
            Iterator it2 = list.iterator();
            if (!it2.hasNext()) {
                int[] iArr = {0};
                this.f30459a = b(size, 0) ? Arrays.copyOf(objArr, 0) : objArr;
                this.f30460b = iArr;
                return;
            }
            throw Rh.C.h(it2);
        }
        throw Rh.C.h(it);
    }
}
