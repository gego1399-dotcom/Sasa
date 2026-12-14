package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import md.AbstractC4242s;
import md.InterfaceC4249z;

/* loaded from: classes3.dex */
public final class U7 extends AbstractC4242s {

    /* renamed from: h, reason: collision with root package name */
    public A8.a f30006h;

    /* renamed from: i, reason: collision with root package name */
    public final int f30007i;

    public U7(A8.a aVar, int i10) {
        this.f30006h = aVar;
        this.f30007i = i10;
    }

    @Override // md.AbstractC4242s
    public final void c() {
        AtomicLong atomicLong;
        long j10;
        int i10;
        int i11;
        boolean z5;
        A8.a aVar = this.f30006h;
        this.f30006h = null;
        if (aVar == null) {
            return;
        }
        AtomicReference atomicReference = (AtomicReference) aVar.f693e;
        do {
            atomicLong = (AtomicLong) aVar.f692d;
            j10 = atomicLong.get();
            i10 = (int) j10;
            long j11 = j10 >>> 32;
            if (i10 == Integer.MIN_VALUE) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(j10).length() + 13);
                sb2.append("Refcount is: ");
                sb2.append(j10);
                throw new AssertionError(sb2.toString());
            }
            i11 = (int) j11;
            z5 = i10 == -2147483647;
            if (z5) {
                i11++;
            }
        } while (!atomicLong.compareAndSet(j10, (i11 << 32) | (4294967295L & (i10 - 1))));
        if (z5) {
            while (true) {
                V7 v72 = (V7) atomicReference.get();
                if (v72 != null) {
                    if (v72.f30027h <= this.f30007i) {
                        v72.cancel(true);
                        while (!atomicReference.compareAndSet(v72, null)) {
                            if (atomicReference.get() != v72) {
                                break;
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
    }

    @Override // md.AbstractC4242s
    public final String j() {
        InterfaceC4249z interfaceC4249z;
        A8.a aVar = this.f30006h;
        if (aVar == null || (interfaceC4249z = (InterfaceC4249z) ((J6) aVar.f691c).f29760b) == null) {
            return null;
        }
        String obj = interfaceC4249z.toString();
        String u = Rh.C.u(new StringBuilder(obj.length() + 11), "callable=[", obj, "]");
        V7 v72 = (V7) ((AtomicReference) this.f30006h.f693e).get();
        if (v72 == null) {
            return u;
        }
        int length = u.length();
        String abstractC4242s = v72.toString();
        return A.B.r(new StringBuilder(abstractC4242s.length() + length + 9 + 1), u, ", trial=[", abstractC4242s, "]");
    }
}
