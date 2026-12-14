package yf;

import Rh.C;
import android.content.Context;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import vf.AbstractC5060a;
import wf.C5110b;

/* renamed from: yf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5347c extends uf.c {

    /* renamed from: b, reason: collision with root package name */
    public static ArrayList f58527b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f58528c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static String f58529d;

    /* renamed from: a, reason: collision with root package name */
    public final uf.d f58530a;

    public C5347c(uf.d dVar) {
        ArrayList arrayList;
        this.f58530a = dVar;
        if (f58527b == null) {
            Log.e("AGC_Instance", "please call `initialize()` first");
        }
        new e(f58527b);
        new e(null);
        if (!(dVar instanceof C5110b) || (arrayList = ((C5110b) dVar).f57039g) == null) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
    }

    public static synchronized uf.c c(String str) {
        uf.c cVar;
        synchronized (C5347c.class) {
            try {
                cVar = (uf.c) f58528c.get(str);
                if (cVar == null) {
                    if ("DEFAULT_INSTANCE".equals(str)) {
                        Log.w("AGC_Instance", "please call `initialize()` first");
                    } else {
                        Log.w("AGC_Instance", "not find instance for : " + str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVar;
    }

    public static synchronized uf.c d(uf.d dVar, boolean z5) {
        uf.c cVar;
        synchronized (C5347c.class) {
            HashMap hashMap = f58528c;
            cVar = (uf.c) hashMap.get(dVar.a());
            if (cVar == null || z5) {
                cVar = new C5347c(dVar);
                hashMap.put(dVar.a(), cVar);
            }
        }
        return cVar;
    }

    public static synchronized void e(Context context, AbstractC5060a abstractC5060a) {
        synchronized (C5347c.class) {
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    Log.w("AGC_Instance", "context.getApplicationContext null");
                } else {
                    context = applicationContext;
                }
                C5346b c5346b = new C5346b(0);
                HashMap hashMap = uf.e.f55500a;
                hashMap.put("/agcgw/url", c5346b);
                hashMap.put("/agcgw/backurl", new C5346b(1));
                if (f58527b == null) {
                    f58527b = new Eg.b(context, (short) 0).c();
                }
                d(abstractC5060a, true);
                f58529d = "DEFAULT_INSTANCE";
                Iterator it = C5345a.f58525a.iterator();
                if (it.hasNext()) {
                    if (it.next() != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
