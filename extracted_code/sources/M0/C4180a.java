package m0;

import G0.H;
import java.util.NoSuchElementException;

/* renamed from: m0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4180a extends Mi.j {

    /* renamed from: d, reason: collision with root package name */
    public final H f51567d;

    /* renamed from: e, reason: collision with root package name */
    public Object f51568e;

    public C4180a(H h6, Object obj, Object obj2) {
        super(1, obj, obj2);
        this.f51567d = h6;
        this.f51568e = obj2;
    }

    @Override // Mi.j, java.util.Map.Entry
    public final Object getValue() {
        return this.f51568e;
    }

    @Override // Mi.j, java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f51568e;
        this.f51568e = obj;
        C4183d c4183d = (C4183d) this.f51567d.f5304b;
        p0.e eVar = c4183d.f51575d;
        Object obj3 = this.f10340b;
        if (!eVar.containsKey(obj3)) {
            return obj2;
        }
        boolean z5 = c4183d.f51574c;
        if (!z5) {
            eVar.put(obj3, obj);
        } else {
            if (!z5) {
                throw new NoSuchElementException();
            }
            AbstractC4190k abstractC4190k = c4183d.f51572a[c4183d.f51573b];
            Object obj4 = abstractC4190k.f51590a[abstractC4190k.f51592c];
            eVar.put(obj3, obj);
            c4183d.c(obj4 != null ? obj4.hashCode() : 0, eVar.f53786b, obj4, 0);
        }
        c4183d.f51578g = eVar.f53788d;
        return obj2;
    }
}
