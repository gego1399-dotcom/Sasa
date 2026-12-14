package com.google.android.gms.internal.measurement;

import android.net.Uri;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class i9 {

    /* renamed from: e, reason: collision with root package name */
    public static final g9 f30255e = new g9(0);

    /* renamed from: f, reason: collision with root package name */
    public static final h9 f30256f = new h9(0);

    /* renamed from: a, reason: collision with root package name */
    public final Object f30257a;

    /* renamed from: b, reason: collision with root package name */
    public final Serializable f30258b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f30259c;

    /* renamed from: d, reason: collision with root package name */
    public Object f30260d;

    public i9(Gl.C c2) {
        this.f30257a = (H7) c2.f5824b;
        this.f30258b = (hd.J) c2.f5825c;
        this.f30259c = (ArrayList) c2.f5826d;
        this.f30260d = (Uri) c2.f5828f;
    }

    public void a(P8 p82, Object obj, c9 c9Var) {
        g9 g9Var = (g9) ((HashMap) this.f30257a).get(p82);
        if (g9Var != null) {
            g9Var.a(p82, obj, c9Var);
        } else {
            ((g9) this.f30259c).a(p82, obj, c9Var);
        }
    }

    public void b(P8 p82, Iterator it, c9 c9Var) {
        h9 h9Var = (h9) ((HashMap) this.f30258b).get(p82);
        if (h9Var != null) {
            h9Var.a(p82, it, c9Var);
            return;
        }
        h9 h9Var2 = (h9) this.f30260d;
        if (h9Var2 != null && !((HashMap) this.f30257a).containsKey(p82)) {
            h9Var2.a(p82, it, c9Var);
        } else {
            while (it.hasNext()) {
                a(p82, it.next(), c9Var);
            }
        }
    }

    public ArrayList c(OutputStream outputStream) {
        C2262o7 a2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(outputStream);
        ArrayList arrayList2 = (ArrayList) this.f30259c;
        if (!arrayList2.isEmpty() && (a2 = C2262o7.a(outputStream, arrayList2)) != null) {
            arrayList.add(a2);
        }
        Iterator it = ((hd.J) this.f30258b).iterator();
        if (!it.hasNext()) {
            Collections.reverse(arrayList);
            return arrayList;
        }
        A.B.u(it.next());
        throw null;
    }

    public i9(i9 i9Var) {
        HashMap hashMap = new HashMap();
        this.f30257a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f30258b = hashMap2;
        hashMap.putAll((HashMap) i9Var.f30257a);
        hashMap2.putAll((HashMap) i9Var.f30258b);
        this.f30259c = (g9) i9Var.f30259c;
        this.f30260d = (h9) i9Var.f30260d;
    }

    public /* synthetic */ i9() {
        this.f30257a = new HashMap();
        this.f30258b = new HashMap();
        this.f30260d = null;
        this.f30259c = AbstractC2339w5.f30483b;
    }
}
