package com.google.android.gms.internal.measurement;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.UUID;
import java.util.WeakHashMap;

/* renamed from: com.google.android.gms.internal.measurement.c8, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2143c8 {

    /* renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f30175a = new WeakHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final WeakHashMap f30176b = new WeakHashMap();

    public static void a(Throwable th2) {
        Throwable th3;
        L7 l72;
        Closeable closeable;
        WeakHashMap weakHashMap = f30176b;
        synchronized (weakHashMap) {
            th3 = th2;
            while (th3 != null) {
                try {
                    if (weakHashMap.containsKey(th3)) {
                        break;
                    } else {
                        th3 = th3.getCause();
                    }
                } finally {
                }
            }
            weakHashMap.put(th2, Boolean.valueOf(th3 != null));
        }
        if (th3 != null) {
            return;
        }
        WeakHashMap weakHashMap2 = f30175a;
        synchronized (weakHashMap2) {
            Throwable th4 = th2;
            while (th4 != null) {
                try {
                    if (weakHashMap2.containsKey(th4)) {
                        break;
                    } else {
                        th4 = th4.getCause();
                    }
                } finally {
                }
            }
            if (th4 == null) {
                l72 = null;
            } else {
                weakHashMap2.put(th2, (X7) weakHashMap2.get(th4));
                l72 = new L7();
            }
        }
        if (l72 != null || (closeable = AbstractC2173f8.c().f30425b) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (closeable = AbstractC2173f8.c().f30425b; closeable != null; closeable = ((W7) closeable).f30058a) {
            arrayList.add(closeable);
        }
        UUID uuid = ((W7) ((InterfaceC2312t8) arrayList.get(0))).f30059b;
        if (uuid == null) {
            throw new NullPointerException("Null rootTraceId");
        }
        ((InterfaceC2312t8) arrayList.get(0)).getClass();
        hd.E A9 = hd.J.A(arrayList.size());
        hd.E A10 = hd.J.A(arrayList.size());
        for (InterfaceC2312t8 interfaceC2312t8 : A2.k.T(arrayList)) {
            A10.b(((W7) interfaceC2312t8).f30061d);
            A9.b(interfaceC2312t8.x());
        }
        WeakHashMap weakHashMap3 = f30175a;
        synchronized (weakHashMap3) {
            try {
                hd.l0 g8 = A10.g();
                if (g8 == null) {
                    throw new NullPointerException("Null spansNames");
                }
                hd.l0 g9 = A9.g();
                if (g9 == null) {
                    throw new NullPointerException("Null extras");
                }
                weakHashMap3.put(th2, new X7(g8, g9, uuid));
            } finally {
            }
        }
    }
}
