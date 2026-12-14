package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import kotlin.jvm.internal.Ref;

/* renamed from: com.google.android.gms.internal.measurement.w5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2339w5 implements InterfaceC2272p7 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile gd.g f30482a;

    /* renamed from: b, reason: collision with root package name */
    public static final g9 f30483b = new g9(1);

    /* renamed from: c, reason: collision with root package name */
    public static final h9 f30484c = new h9(1);

    public static i9 b(Set set) {
        i9 i9Var = new i9();
        i9Var.f30260d = f30484c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            P8 p82 = (P8) it.next();
            HashMap hashMap = (HashMap) i9Var.f30258b;
            HashMap hashMap2 = (HashMap) i9Var.f30257a;
            AbstractC2280q5.a(p82, "key");
            boolean z5 = p82.f29932c;
            if (!z5) {
                hashMap.remove(p82);
                hashMap2.put(p82, i9.f30255e);
            } else {
                if (!z5) {
                    throw new IllegalArgumentException("key must be repeating");
                }
                hashMap2.remove(p82);
                hashMap.put(p82, i9.f30256f);
            }
        }
        return i9Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:8|(4:10|(1:12)|13|14)|15|(4:17|(1:19)|13|14)|20|(1:22)(1:88)|23|24|25|26|27|28|29|(1:31)(1:80)|32|(9:34|35|36|37|38|(2:39|(3:41|(3:57|58|59)(7:43|44|(2:46|(1:49))|50|(1:52)(1:56)|53|54)|55)(1:60))|61|62|63)(1:79)|64|14) */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x006f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0070, code lost:
    
        android.util.Log.e("HermeticFileOverrides", "no data dir", r0);
        r5 = gd.C3368a.f45288a;
     */
    /* JADX WARN: Finally extract failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static gd.g c(android.content.Context r16) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC2339w5.c(android.content.Context):gd.g");
    }

    public static final InputStream d(i9 i9Var) {
        C2252n7 a2;
        A7 a10 = ((H7) i9Var.f30257a).a((Uri) i9Var.f30260d);
        ArrayList arrayList = new ArrayList();
        arrayList.add(a10);
        ArrayList arrayList2 = (ArrayList) i9Var.f30259c;
        if (!arrayList2.isEmpty() && (a2 = C2252n7.a(a10, arrayList2)) != null) {
            arrayList.add(a2);
        }
        Iterator it = ((hd.J) i9Var.f30258b).iterator();
        if (!it.hasNext()) {
            Collections.reverse(arrayList);
            return (InputStream) arrayList.get(0);
        }
        if (it.next() != null) {
            throw new ClassCastException();
        }
        throw null;
    }

    public static final void e(Level level, Executor executor, Exception exc, String str, Object... objArr) {
        I5 i52 = new I5(level, exc, str, objArr);
        int i10 = AbstractC2332v8.f30472a;
        executor.execute(new RunnableC2322u8(new Ref.ObjectRef(), AbstractC2173f8.a(), i52));
    }
}
