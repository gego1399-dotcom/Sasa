package com.google.android.recaptcha.internal;

import Ak.C0111h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.recaptcha.internal.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2552u {
    protected transient int zzb;

    public static void f(Iterable iterable, List list) {
        iterable.getClass();
        if (iterable instanceof InterfaceC2419f0) {
            List b7 = ((InterfaceC2419f0) iterable).b();
            InterfaceC2419f0 interfaceC2419f0 = (InterfaceC2419f0) list;
            int size = list.size();
            for (Object obj : b7) {
                if (obj == null) {
                    int size2 = interfaceC2419f0.size() - size;
                    String t9 = Rh.C.t(new StringBuilder(String.valueOf(size2).length() + 26), "Element at index ", size2, " is null.");
                    int size3 = interfaceC2419f0.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(t9);
                        }
                        interfaceC2419f0.remove(size3);
                    }
                } else if (obj instanceof E) {
                    interfaceC2419f0.d();
                } else if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    E.J(0, bArr.length, bArr);
                    interfaceC2419f0.d();
                } else {
                    interfaceC2419f0.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof InterfaceC2526r0) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size4 = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size4);
            } else if (list instanceof C2544t0) {
                C2544t0 c2544t0 = (C2544t0) list;
                int i10 = c2544t0.f32652c + size4;
                int length = c2544t0.f32651b.length;
                if (i10 > length) {
                    if (length != 0) {
                        while (length < i10) {
                            length = Rh.C.d(length, 3, 2, 1, 10);
                        }
                        c2544t0.f32651b = Arrays.copyOf(c2544t0.f32651b, length);
                    } else {
                        c2544t0.f32651b = new Object[Math.max(i10, 10)];
                    }
                }
            }
        }
        int size5 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj2 : iterable) {
                if (obj2 == null) {
                    Q.a(size5, list);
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
                Q.a(size5, list);
                throw null;
            }
            list.add(obj3);
        }
    }

    public abstract void a(C0111h c0111h);

    public abstract int b();

    public final C c() {
        try {
            int b7 = b();
            C c2 = E.f31594b;
            byte[] bArr = new byte[b7];
            C0111h c0111h = new C0111h(b7, bArr);
            a(c0111h);
            int i10 = b7 - c0111h.f921c;
            if (i10 > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (i10 >= 0) {
                return new C(bArr);
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(Rh.C.u(new StringBuilder(name.length() + 72), "Serializing ", name, " to a ByteString threw an IOException (should never happen)."), e10);
        }
    }

    public final byte[] d() {
        try {
            int b7 = b();
            byte[] bArr = new byte[b7];
            C0111h c0111h = new C0111h(b7, bArr);
            a(c0111h);
            int i10 = b7 - c0111h.f921c;
            if (i10 > 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            if (i10 >= 0) {
                return bArr;
            }
            throw new IllegalStateException("Wrote more data than expected.");
        } catch (IOException e10) {
            String name = getClass().getName();
            throw new RuntimeException(Rh.C.u(new StringBuilder(name.length() + 72), "Serializing ", name, " to a byte array threw an IOException (should never happen)."), e10);
        }
    }

    public abstract int e(InterfaceC2580x0 interfaceC2580x0);
}
