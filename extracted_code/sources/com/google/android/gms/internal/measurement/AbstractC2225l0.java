package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2225l0 implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC2245n0 f30298a;

    /* renamed from: b, reason: collision with root package name */
    public AbstractC2245n0 f30299b;

    public AbstractC2225l0(AbstractC2245n0 abstractC2245n0) {
        this.f30298a = abstractC2245n0;
        if (abstractC2245n0.e()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f30299b = abstractC2245n0.g();
    }

    public static void a(int i10, List list) {
        int size = list.size() - i10;
        String t9 = Rh.C.t(new StringBuilder(String.valueOf(size).length() + 26), "Element at index ", size, " is null.");
        int size2 = list.size();
        while (true) {
            size2--;
            if (size2 < i10) {
                throw new NullPointerException(t9);
            }
            list.remove(size2);
        }
    }

    public static void b(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof B0) {
            List b7 = ((B0) iterable).b();
            B0 b0 = (B0) list;
            int size = list.size();
            for (Object obj : b7) {
                if (obj == null) {
                    int size2 = b0.size() - size;
                    String t9 = Rh.C.t(new StringBuilder(String.valueOf(size2).length() + 26), "Element at index ", size2, " is null.");
                    int size3 = b0.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(t9);
                        }
                        b0.remove(size3);
                    }
                } else if (obj instanceof V) {
                    b0.d();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    V.y(0, bArr.length, bArr);
                    b0.d();
                } else {
                    b0.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof P0) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof R0) {
                R0 r02 = (R0) list;
                int i10 = r02.f29945c + size4;
                int length = r02.f29944b.length;
                if (i10 > length) {
                    if (length != 0) {
                        while (length < i10) {
                            length = Rh.C.d(length, 3, 2, 1, 10);
                        }
                        r02.f29944b = Arrays.copyOf(r02.f29944b, length);
                    } else {
                        r02.f29944b = new Object[Math.max(i10, 10)];
                    }
                }
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    a(size5, list);
                    throw null;
                }
                list.add(obj2);
            }
            return;
        }
        List list2 = (List) iterable;
        int size6 = list2.size();
        for (int i11 = 0; i11 < size6; i11++) {
            Object obj3 = list2.get(i11);
            if (obj3 == null) {
                a(size5, list);
                throw null;
            }
            list.add(obj3);
        }
    }

    public final void c() {
        if (this.f30299b.e()) {
            return;
        }
        AbstractC2245n0 g8 = this.f30298a.g();
        Q0.f29935c.a(g8.getClass()).a(g8, this.f30299b);
        this.f30299b = g8;
    }

    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final AbstractC2225l0 clone() {
        AbstractC2225l0 abstractC2225l0 = (AbstractC2225l0) this.f30298a.r(5);
        abstractC2225l0.f30299b = e();
        return abstractC2225l0;
    }

    public final AbstractC2245n0 e() {
        if (!this.f30299b.e()) {
            return this.f30299b;
        }
        this.f30299b.h();
        return this.f30299b;
    }

    public final AbstractC2245n0 f() {
        AbstractC2245n0 e10 = e();
        e10.getClass();
        if (AbstractC2245n0.p(e10, true)) {
            return e10;
        }
        throw new X0();
    }

    public final void g(AbstractC2245n0 abstractC2245n0) {
        AbstractC2245n0 abstractC2245n02 = this.f30298a;
        if (abstractC2245n02.equals(abstractC2245n0)) {
            return;
        }
        if (!this.f30299b.e()) {
            AbstractC2245n0 g8 = abstractC2245n02.g();
            Q0.f29935c.a(g8.getClass()).a(g8, this.f30299b);
            this.f30299b = g8;
        }
        AbstractC2245n0 abstractC2245n03 = this.f30299b;
        Q0.f29935c.a(abstractC2245n03.getClass()).a(abstractC2245n03, abstractC2245n0);
    }

    public final void h(byte[] bArr, int i10, C2155e0 c2155e0) {
        if (!this.f30299b.e()) {
            AbstractC2245n0 g8 = this.f30298a.g();
            Q0.f29935c.a(g8.getClass()).a(g8, this.f30299b);
            this.f30299b = g8;
        }
        try {
            Q0.f29935c.a(this.f30299b.getClass()).f(this.f30299b, bArr, 0, i10, new P(c2155e0));
        } catch (C2364z0 e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new C2364z0("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }
}
