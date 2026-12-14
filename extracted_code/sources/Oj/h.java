package oj;

import A.B;
import Gl.A;
import Gl.C;
import Gl.D;
import com.google.firebase.messaging.C2637g;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import nj.n;
import o2.C4479d;
import q1.z;
import vj.AbstractC5069a;

/* loaded from: classes4.dex */
public final class h extends n {

    /* renamed from: p, reason: collision with root package name */
    public static final Logger f53583p = Logger.getLogger(g.class.getName());

    /* renamed from: o, reason: collision with root package name */
    public Tl.g f53584o;

    @Override // nj.n
    public final void g() {
        Tl.g gVar = this.f53584o;
        if (gVar != null) {
            gVar.b(1000, "");
            this.f53584o = null;
        }
    }

    @Override // nj.n
    public final void h() {
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        Map map = this.n;
        if (map != null) {
            treeMap.putAll(map);
        }
        a("requestHeaders", treeMap);
        Object obj = this.f53190l;
        if (obj == null) {
            obj = new A();
        }
        C c2 = new C(0);
        HashMap hashMap = this.f53182d;
        if (hashMap == null) {
            hashMap = new HashMap();
        }
        String str = this.f53183e ? "wss" : "ws";
        int i10 = this.f53185g;
        String f6 = (i10 <= 0 || ((!"wss".equals(str) || i10 == 443) && (!"ws".equals(str) || i10 == 80))) ? "" : j0.f.f(i10, ":");
        if (this.f53184f) {
            hashMap.put(this.f53188j, AbstractC5069a.b());
        }
        String c4 = z.c(hashMap);
        if (c4.length() > 0) {
            c4 = "?".concat(c4);
        }
        String str2 = this.f53187i;
        boolean contains = str2.contains(":");
        StringBuilder o3 = j0.f.o(str, "://");
        if (contains) {
            str2 = B.m("[", str2, "]");
        }
        o3.append(str2);
        o3.append(f6);
        o3.append(this.f53186h);
        o3.append(c4);
        c2.o(o3.toString());
        for (Map.Entry entry : treeMap.entrySet()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                c2.a((String) entry.getKey(), (String) it.next());
            }
        }
        D request = c2.b();
        C4479d listener = new C4479d(4, this);
        A a2 = (A) obj;
        a2.getClass();
        Intrinsics.d(request, "request");
        Intrinsics.d(listener, "listener");
        Tl.g gVar = new Tl.g(Jl.e.f8617h, request, listener, new Random(), 0, a2.f5814z);
        gVar.c(a2);
        this.f53584o = gVar;
    }

    @Override // nj.n
    public final void i(pj.d[] dVarArr) {
        this.f53180b = false;
        RunnableC4534e runnableC4534e = new RunnableC4534e(3, this);
        int[] iArr = {dVarArr.length};
        for (pj.d dVar : dVarArr) {
            int i10 = this.f53189k;
            if (i10 != 1 && i10 != 2) {
                return;
            }
            pj.f.b(dVar, new C2637g(this, iArr, runnableC4534e, 17));
        }
    }
}
