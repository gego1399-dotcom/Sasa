package com.incognia.internal;

import Em.ExecutorC0296a;
import Fb.c;
import Va.j;
import android.content.Context;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import dg.C2971b;
import dg.C2972c;
import dg.C2978i;
import dg.C2979j;
import dg.C2994z;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import tc.AbstractC4865a;
import tc.AbstractC4875k;
import tc.C4866b;
import tc.C4877m;
import tc.C4881q;

/* loaded from: classes.dex */
public final class V2 implements Gg {

    /* renamed from: E, reason: collision with root package name */
    public static final String f36543E = (String) wGk.f38445N.getValue();
    public FusedLocationProviderClient DOu;
    public N8B IB;

    /* renamed from: J, reason: collision with root package name */
    public final Oqz f36544J;
    public final lI PqK;

    /* renamed from: R, reason: collision with root package name */
    public C4866b f36545R;

    /* renamed from: W, reason: collision with root package name */
    public final S0A f36547W;

    /* renamed from: b, reason: collision with root package name */
    public final Context f36548b;

    /* renamed from: f9, reason: collision with root package name */
    public final pl2 f36549f9;
    public final k8E gmP;
    public final mg olU;
    public final L8H sVU;

    /* renamed from: V, reason: collision with root package name */
    public D5f f36546V = aNe.f36890b;
    public final Lazy Qs = LazyKt.lazy(new q6(this));

    public V2(Context context, S0A s0a, pl2 pl2Var, L8H l8h, k8E k8e, Oqz oqz, lI lIVar) {
        this.f36548b = context;
        this.f36547W = s0a;
        this.f36549f9 = pl2Var;
        this.sVU = l8h;
        this.gmP = k8e;
        this.f36544J = oqz;
        this.PqK = lIVar;
        this.olU = new mg(oqz);
    }

    public static final void W(V2 v22, toE toe) {
        njO.b(v22, new C2978i(6, toe));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f36546V = tOI.f38169b;
        if (((Boolean) this.Qs.getValue()).booleanValue()) {
            this.DOu = LocationServices.getFusedLocationProviderClient(this.f36548b);
            this.IB = new N8B(this.f36548b);
        }
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f36549f9;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f36546V = b66.f36939b;
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f36546V;
    }

    public final boolean b(kVL kvl) {
        if (((Boolean) this.Qs.getValue()).booleanValue() && this.DOu != null && this.IB != null && ((Boolean) this.gmP.olU.getValue()).booleanValue() && this.f36544J.W()) {
            return njO.b(this, new C2972c(9, this, kvl));
        }
        return false;
    }

    public static final void b(V2 v22, Function0 function0) {
        C4866b c4866b;
        if (((Boolean) v22.Qs.getValue()).booleanValue() && (c4866b = v22.f36545R) != null) {
            c4866b.f55146a.f55158a.q(null);
        }
        v22.f36546V = L4.f35829b;
        function0.invoke();
    }

    public static final void b(V2 v22, toE toe) {
        Task task;
        C4866b c4866b = new C4866b();
        v22.f36545R = c4866b;
        try {
            FusedLocationProviderClient fusedLocationProviderClient = v22.DOu;
            if (fusedLocationProviderClient == null) {
                fusedLocationProviderClient = null;
            }
            task = fusedLocationProviderClient.getCurrentLocation(100, c4866b.f55146a);
        } catch (Throwable unused) {
            N8B n8b = v22.IB;
            if (n8b == null) {
                n8b = null;
            }
            C4877m c4877m = v22.f36545R.f55146a;
            n8b.getClass();
            try {
                Object invoke = n8b.f35974b.getClass().getMethod((String) wGk.Nmf.getValue(), Integer.TYPE, AbstractC4865a.class).invoke(n8b.f35974b, 100, c4877m);
                if (invoke instanceof Task) {
                    task = (Task) invoke;
                }
            } catch (Throwable unused2) {
            }
            task = null;
        }
        if (task == null) {
            toe.b(null);
            return;
        }
        j jVar = new j(18, new QYW(v22, toe));
        C4881q c4881q = (C4881q) task;
        ExecutorC0296a executorC0296a = AbstractC4875k.f55148a;
        c4881q.f(executorC0296a, jVar);
        c4881q.e(executorC0296a, new C2994z(v22, toe));
        c4881q.a(executorC0296a, new C2994z(v22, toe));
    }

    public static final void b(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static final void b(V2 v22, toE toe, Exception exc) {
        njO.b(v22, new C2979j(v22, exc, toe, 3));
    }

    public static final void b(V2 v22, Exception exc, toE toe) {
        int i10;
        v22.getClass();
        c cVar = exc instanceof c ? (c) exc : null;
        if (cVar == null || ((i10 = cVar.f5104a.f28743a) != 17 && i10 != 20 && i10 != 22)) {
            v22.sVU.b((Throwable) exc, false);
        }
        toe.b(null);
    }

    public static final void b(toE toe) {
        toe.b(null);
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(12, this, cj0));
    }
}
