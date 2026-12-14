package com.google.android.gms.measurement.internal;

import Eb.h;
import Kl.b;
import R1.RunnableC0756f0;
import R6.n;
import Rh.J;
import Ub.c;
import W4.f;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import ch.C1604a;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.measurement.AbstractBinderC2138c3;
import com.google.android.gms.internal.measurement.InterfaceC2168f3;
import com.google.android.gms.internal.measurement.InterfaceC2188h3;
import com.google.android.gms.internal.measurement.InterfaceC2218k3;
import com.google.android.gms.internal.measurement.InterfaceC2248n3;
import com.google.android.gms.internal.measurement.zzdb;
import com.google.android.gms.internal.measurement.zzdd;
import com.google.firebase.messaging.C2637g;
import dc.RunnableC2926o0;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import nc.AbstractC4427z;
import nc.C0;
import nc.C4360H;
import nc.C4384g0;
import nc.C4390i0;
import nc.D0;
import nc.H0;
import nc.I0;
import nc.InterfaceC4424x0;
import nc.K1;
import nc.L1;
import nc.O0;
import nc.R0;
import nc.RunnableC4387h0;
import nc.S;
import nc.T0;
import nc.V;
import nc.V0;
import nc.Y0;
import nc.r;
import y.C5263f;

/* loaded from: classes.dex */
public class AppMeasurementDynamiteService extends AbstractBinderC2138c3 {

    /* renamed from: a, reason: collision with root package name */
    public C4390i0 f30803a;

    /* renamed from: b, reason: collision with root package name */
    public final C5263f f30804b;

    public AppMeasurementDynamiteService() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        this.f30803a = null;
        this.f30804b = new C5263f(0);
    }

    public final void F0() {
        if (this.f30803a == null) {
            throw new IllegalStateException("Attempting to perform action before initialize.");
        }
    }

    public final void G0(String str, InterfaceC2168f3 interfaceC2168f3) {
        F0();
        K1 k12 = this.f30803a.f52676j;
        C4390i0.k(k12);
        k12.n0(str, interfaceC2168f3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void beginAdUnitExposure(String str, long j10) throws RemoteException {
        F0();
        r rVar = this.f30803a.f52679o;
        C4390i0.j(rVar);
        rVar.C(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.S(str, str2, bundle);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void clearMeasurementEnabled(long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.C();
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new RunnableC2926o0(15, o02, (Object) null));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void endAdUnitExposure(String str, long j10) throws RemoteException {
        F0();
        r rVar = this.f30803a.f52679o;
        C4390i0.j(rVar);
        rVar.D(j10, str);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void generateEventId(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        K1 k12 = this.f30803a.f52676j;
        C4390i0.k(k12);
        long y02 = k12.y0();
        F0();
        K1 k13 = this.f30803a.f52676j;
        C4390i0.k(k13);
        k13.o0(interfaceC2168f3, y02);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getAppInstanceId(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        C4384g0 c4384g0 = this.f30803a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new RunnableC4387h0(this, interfaceC2168f3, 0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getCachedAppInstanceId(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        G0((String) o02.f52404h.get(), interfaceC2168f3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getConditionalUserProperties(String str, String str2, InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        C4384g0 c4384g0 = this.f30803a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new RunnableC0756f0(this, interfaceC2168f3, str, str2, 11, false));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getCurrentScreenClass(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        Y0 y02 = ((C4390i0) o02.f50144b).m;
        C4390i0.l(y02);
        V0 v02 = y02.f52526d;
        G0(v02 != null ? v02.f52463b : null, interfaceC2168f3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getCurrentScreenName(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        Y0 y02 = ((C4390i0) o02.f50144b).m;
        C4390i0.l(y02);
        V0 v02 = y02.f52526d;
        G0(v02 != null ? v02.f52462a : null, interfaceC2168f3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getGmpAppId(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        G0(o02.T(), interfaceC2168f3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getMaxUserProperties(String str, InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        Preconditions.checkNotEmpty(str);
        ((C4390i0) o02.f50144b).getClass();
        F0();
        K1 k12 = this.f30803a.f52676j;
        C4390i0.k(k12);
        k12.p0(interfaceC2168f3, 25);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getSessionId(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new RunnableC2926o0(o02, interfaceC2168f3));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getTestFlag(InterfaceC2168f3 interfaceC2168f3, int i10) throws RemoteException {
        F0();
        if (i10 == 0) {
            K1 k12 = this.f30803a.f52676j;
            C4390i0.k(k12);
            O0 o02 = this.f30803a.n;
            C4390i0.l(o02);
            k12.n0(o02.Z(), interfaceC2168f3);
            return;
        }
        if (i10 == 1) {
            K1 k13 = this.f30803a.f52676j;
            C4390i0.k(k13);
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            k13.o0(interfaceC2168f3, o03.a0().longValue());
            return;
        }
        if (i10 == 2) {
            K1 k14 = this.f30803a.f52676j;
            C4390i0.k(k14);
            O0 o04 = this.f30803a.n;
            C4390i0.l(o04);
            double doubleValue = o04.c0().doubleValue();
            Bundle bundle = new Bundle();
            bundle.putDouble("r", doubleValue);
            try {
                interfaceC2168f3.p0(bundle);
                return;
            } catch (RemoteException e10) {
                S s6 = ((C4390i0) k14.f50144b).f52673g;
                C4390i0.m(s6);
                s6.f52431j.c(e10, "Error returning double value to wrapper");
                return;
            }
        }
        if (i10 == 3) {
            K1 k15 = this.f30803a.f52676j;
            C4390i0.k(k15);
            O0 o05 = this.f30803a.n;
            C4390i0.l(o05);
            k15.p0(interfaceC2168f3, o05.b0().intValue());
            return;
        }
        if (i10 != 4) {
            return;
        }
        K1 k16 = this.f30803a.f52676j;
        C4390i0.k(k16);
        O0 o06 = this.f30803a.n;
        C4390i0.l(o06);
        k16.r0(interfaceC2168f3, o06.Y().booleanValue());
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void getUserProperties(String str, String str2, boolean z5, InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        C4384g0 c4384g0 = this.f30803a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new C0(this, interfaceC2168f3, str, str2, z5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void initForTests(Map map) throws RemoteException {
        F0();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void initialize(c cVar, zzdb zzdbVar, long j10) throws RemoteException {
        C4390i0 c4390i0 = this.f30803a;
        if (c4390i0 == null) {
            this.f30803a = C4390i0.s((Context) Preconditions.checkNotNull((Context) ObjectWrapper.unwrap(cVar)), zzdbVar, Long.valueOf(j10), null);
            return;
        }
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.f52431j.b("Attempting to initialize multiple times");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void initializeWithElapsedTime(c cVar, zzdb zzdbVar, long j10, long j11) {
        C4390i0 c4390i0 = this.f30803a;
        if (c4390i0 == null) {
            this.f30803a = C4390i0.s((Context) Preconditions.checkNotNull((Context) ObjectWrapper.unwrap(cVar)), zzdbVar, Long.valueOf(j10), Long.valueOf(j11));
            return;
        }
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.f52431j.b("Attempting to initialize multiple times");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void isDataCollectionEnabled(InterfaceC2168f3 interfaceC2168f3) throws RemoteException {
        F0();
        C4384g0 c4384g0 = this.f30803a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new RunnableC4387h0(this, interfaceC2168f3, 1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void logEvent(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.G(str, str2, bundle, z5, z6, j10, 0L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC2168f3 interfaceC2168f3, long j10) throws RemoteException {
        F0();
        Preconditions.checkNotEmpty(str2);
        String str3 = true != this.f30803a.f52671e.M(null, AbstractC4427z.f52959f1) ? "app" : "auto";
        (bundle != null ? new Bundle(bundle) : new Bundle()).putString("_o", str3);
        zzbh zzbhVar = new zzbh(str2, new zzbf(bundle), str3, j10, 0L);
        C4384g0 c4384g0 = this.f30803a.f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new RunnableC0756f0(this, interfaceC2168f3, zzbhVar, str, 8, false));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void logEventWithElapsedTime(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j10, long j11) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.G(str, str2, bundle, z5, z6, j10, j11);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void logHealthData(int i10, String str, c cVar, c cVar2, c cVar3) throws RemoteException {
        F0();
        Object unwrap = cVar == null ? null : ObjectWrapper.unwrap(cVar);
        Object unwrap2 = cVar2 == null ? null : ObjectWrapper.unwrap(cVar2);
        Object unwrap3 = cVar3 != null ? ObjectWrapper.unwrap(cVar3) : null;
        S s6 = this.f30803a.f52673g;
        C4390i0.m(s6);
        s6.K(i10, true, false, str, unwrap, unwrap2, unwrap3);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityCreated(c cVar, Bundle bundle, long j10) throws RemoteException {
        F0();
        onActivityCreatedByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), bundle, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityCreatedByScionActivityInfo(zzdd zzddVar, Bundle bundle, long j10) {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C1604a c1604a = o02.f52400d;
        if (c1604a != null) {
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            o03.X();
            c1604a.i(zzddVar, bundle);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityDestroyed(c cVar, long j10) throws RemoteException {
        F0();
        onActivityDestroyedByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityDestroyedByScionActivityInfo(zzdd zzddVar, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C1604a c1604a = o02.f52400d;
        if (c1604a != null) {
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            o03.X();
            c1604a.j(zzddVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityPaused(c cVar, long j10) throws RemoteException {
        F0();
        onActivityPausedByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityPausedByScionActivityInfo(zzdd zzddVar, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C1604a c1604a = o02.f52400d;
        if (c1604a != null) {
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            o03.X();
            c1604a.k(zzddVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityResumed(c cVar, long j10) throws RemoteException {
        F0();
        onActivityResumedByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityResumedByScionActivityInfo(zzdd zzddVar, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C1604a c1604a = o02.f52400d;
        if (c1604a != null) {
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            o03.X();
            c1604a.l(zzddVar);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivitySaveInstanceState(c cVar, InterfaceC2168f3 interfaceC2168f3, long j10) throws RemoteException {
        F0();
        onActivitySaveInstanceStateByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), interfaceC2168f3, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivitySaveInstanceStateByScionActivityInfo(zzdd zzddVar, InterfaceC2168f3 interfaceC2168f3, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C1604a c1604a = o02.f52400d;
        Bundle bundle = new Bundle();
        if (c1604a != null) {
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            o03.X();
            c1604a.m(zzddVar, bundle);
        }
        try {
            interfaceC2168f3.p0(bundle);
        } catch (RemoteException e10) {
            S s6 = this.f30803a.f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(e10, "Error returning bundle value to wrapper");
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityStarted(c cVar, long j10) throws RemoteException {
        F0();
        onActivityStartedByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityStartedByScionActivityInfo(zzdd zzddVar, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        if (o02.f52400d != null) {
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            o03.X();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityStopped(c cVar, long j10) throws RemoteException {
        F0();
        onActivityStoppedByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void onActivityStoppedByScionActivityInfo(zzdd zzddVar, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        if (o02.f52400d != null) {
            O0 o03 = this.f30803a.n;
            C4390i0.l(o03);
            o03.X();
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void performAction(Bundle bundle, InterfaceC2168f3 interfaceC2168f3, long j10) throws RemoteException {
        F0();
        interfaceC2168f3.p0(null);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void registerOnMeasurementEventListener(InterfaceC2218k3 interfaceC2218k3) throws RemoteException {
        InterfaceC4424x0 interfaceC4424x0;
        F0();
        C5263f c5263f = this.f30804b;
        synchronized (c5263f) {
            try {
                interfaceC4424x0 = (InterfaceC4424x0) c5263f.get(Integer.valueOf(interfaceC2218k3.w()));
                if (interfaceC4424x0 == null) {
                    interfaceC4424x0 = new L1(this, interfaceC2218k3);
                    c5263f.put(Integer.valueOf(interfaceC2218k3.w()), interfaceC4424x0);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.P(interfaceC4424x0);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    @Deprecated
    public void resetAnalyticsData(long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.f52404h.set(null);
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new D0(o02, j10, 1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void resetAnalyticsDataWithElapsedTime(long j10, long j11) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.f52404h.set(null);
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new D0(o02, j10, 1));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void retrieveAndUploadBatches(InterfaceC2188h3 interfaceC2188h3) {
        int i10;
        T0 t02;
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        RunnableC2926o0 runnableC2926o0 = new RunnableC2926o0(23, this, interfaceC2188h3, false);
        o02.C();
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        C4384g0 c4384g0 = c4390i0.f52674h;
        C4390i0.m(c4384g0);
        if (c4384g0.H()) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        C4384g0 c4384g02 = c4390i0.f52674h;
        C4390i0.m(c4384g02);
        if (Thread.currentThread() == c4384g02.f52633e) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.b("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        if (f.k()) {
            S s11 = c4390i0.f52673g;
            C4390i0.m(s11);
            s11.f52428g.b("Cannot retrieve and upload batches from main thread");
            return;
        }
        S s12 = c4390i0.f52673g;
        C4390i0.m(s12);
        s12.f52434o.b("[sgtm] Started client-side batch upload work.");
        boolean z5 = false;
        int i11 = 0;
        int i12 = 0;
        while (!z5) {
            S s13 = c4390i0.f52673g;
            C4390i0.m(s13);
            s13.f52434o.b("[sgtm] Getting upload batches from service (FE)");
            AtomicReference atomicReference = new AtomicReference();
            C4384g0 c4384g03 = c4390i0.f52674h;
            C4390i0.m(c4384g03);
            c4384g03.L(atomicReference, 10000L, "[sgtm] Getting upload batches", new H0(o02, atomicReference, 6));
            zzoq zzoqVar = (zzoq) atomicReference.get();
            if (zzoqVar == null) {
                break;
            }
            List list = zzoqVar.f30837a;
            if (list.isEmpty()) {
                break;
            }
            S s14 = c4390i0.f52673g;
            C4390i0.m(s14);
            s14.f52434o.c(Integer.valueOf(list.size()), "[sgtm] Retrieved upload batches. count");
            i11 += list.size();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z5 = false;
                    break;
                }
                zzom zzomVar = (zzom) it.next();
                try {
                    URL url = new URI(zzomVar.f30831c).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    C4360H r5 = ((C4390i0) o02.f50144b).r();
                    r5.C();
                    Preconditions.checkNotNull(r5.f52330h);
                    String str = r5.f52330h;
                    C4390i0 c4390i02 = (C4390i0) o02.f50144b;
                    S s15 = c4390i02.f52673g;
                    C4390i0.m(s15);
                    b bVar = s15.f52434o;
                    i10 = i11;
                    Long valueOf = Long.valueOf(zzomVar.f30829a);
                    bVar.e("[sgtm] Uploading data from app. row_id, url, uncompressed size", valueOf, zzomVar.f30831c, Integer.valueOf(zzomVar.f30830b.length));
                    if (!TextUtils.isEmpty(zzomVar.f30835g)) {
                        S s16 = c4390i02.f52673g;
                        C4390i0.m(s16);
                        s16.f52434o.d(valueOf, zzomVar.f30835g, "[sgtm] Uploading data from app. row_id");
                    }
                    HashMap hashMap = new HashMap();
                    Bundle bundle = zzomVar.f30832d;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(str2, string);
                        }
                    }
                    R0 r02 = c4390i02.f52680p;
                    C4390i0.m(r02);
                    byte[] bArr = zzomVar.f30830b;
                    C2637g c2637g = new C2637g(o02, atomicReference2, zzomVar, 15);
                    r02.D();
                    Preconditions.checkNotNull(url);
                    Preconditions.checkNotNull(bArr);
                    Preconditions.checkNotNull(c2637g);
                    C4384g0 c4384g04 = ((C4390i0) r02.f50144b).f52674h;
                    C4390i0.m(c4384g04);
                    c4384g04.N(new V(r02, str, url, bArr, hashMap, c2637g));
                    try {
                        K1 k12 = c4390i02.f52676j;
                        C4390i0.k(k12);
                        C4390i0 c4390i03 = (C4390i0) k12.f50144b;
                        long currentTimeMillis = c4390i03.f52678l.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long j10 = 60000; atomicReference2.get() == null && j10 > 0; j10 = currentTimeMillis - c4390i03.f52678l.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(j10);
                                } catch (Throwable th2) {
                                    throw th2;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        S s17 = ((C4390i0) o02.f50144b).f52673g;
                        C4390i0.m(s17);
                        s17.f52431j.b("[sgtm] Interrupted waiting for uploading batch");
                    }
                    t02 = atomicReference2.get() == null ? T0.UNKNOWN : (T0) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e10) {
                    i10 = i11;
                    S s18 = ((C4390i0) o02.f50144b).f52673g;
                    C4390i0.m(s18);
                    s18.f52428g.e("[sgtm] Bad upload url for row_id", zzomVar.f30831c, Long.valueOf(zzomVar.f30829a), e10);
                    t02 = T0.FAILURE;
                }
                if (t02 != T0.SUCCESS) {
                    if (t02 == T0.BACKOFF) {
                        z5 = true;
                        i11 = i10;
                        break;
                    }
                } else {
                    i12++;
                }
                i11 = i10;
            }
        }
        S s19 = c4390i0.f52673g;
        C4390i0.m(s19);
        s19.f52434o.d(Integer.valueOf(i11), Integer.valueOf(i12), "[sgtm] Completed client-side batch upload work. total, success");
        runnableC2926o0.run();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setConditionalUserProperty(Bundle bundle, long j10) throws RemoteException {
        F0();
        if (bundle == null) {
            S s6 = this.f30803a.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Conditional user property must not be null");
        } else {
            O0 o02 = this.f30803a.n;
            C4390i0.l(o02);
            o02.R(bundle, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setConsent(Bundle bundle, long j10) throws RemoteException {
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setConsentThirdParty(Bundle bundle, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.d0(bundle, -20, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setCurrentScreen(c cVar, String str, String str2, long j10) throws RemoteException {
        F0();
        setCurrentScreenByScionActivityInfo(zzdd.f((Activity) Preconditions.checkNotNull((Activity) ObjectWrapper.unwrap(cVar))), str, str2, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r3 > 500) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00af, code lost:
    
        if (r3 > 500) goto L34;
     */
    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzdd r6, java.lang.String r7, java.lang.String r8, long r9) throws android.os.RemoteException {
        /*
            r5 = this;
            r5.F0()
            nc.i0 r9 = r5.f30803a
            nc.Y0 r9 = r9.m
            nc.C4390i0.l(r9)
            java.lang.Object r10 = r9.f50144b
            nc.i0 r10 = (nc.C4390i0) r10
            nc.f r0 = r10.f52671e
            boolean r0 = r0.Q()
            if (r0 != 0) goto L23
            nc.S r6 = r10.f52673g
            nc.C4390i0.m(r6)
            Kl.b r6 = r6.f52433l
            java.lang.String r7 = "setCurrentScreen cannot be called while screen reporting is disabled."
            r6.b(r7)
            return
        L23:
            nc.V0 r0 = r9.f52526d
            if (r0 != 0) goto L34
            nc.S r6 = r10.f52673g
            nc.C4390i0.m(r6)
            Kl.b r6 = r6.f52433l
            java.lang.String r7 = "setCurrentScreen cannot be called while no activity active"
            r6.b(r7)
            return
        L34:
            java.util.concurrent.ConcurrentHashMap r1 = r9.f52529g
            int r2 = r6.f30540a
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r1.get(r2)
            if (r3 != 0) goto L4f
            nc.S r6 = r10.f52673g
            nc.C4390i0.m(r6)
            Kl.b r6 = r6.f52433l
            java.lang.String r7 = "setCurrentScreen must be called with an activity in the activity lifecycle"
            r6.b(r7)
            return
        L4f:
            if (r8 != 0) goto L57
            java.lang.String r8 = r6.f30541b
            java.lang.String r8 = r9.G(r8)
        L57:
            java.lang.String r3 = r0.f52463b
            java.lang.String r0 = r0.f52462a
            boolean r3 = java.util.Objects.equals(r3, r8)
            boolean r0 = java.util.Objects.equals(r0, r7)
            if (r3 == 0) goto L74
            if (r0 == 0) goto L74
            nc.S r6 = r10.f52673g
            nc.C4390i0.m(r6)
            Kl.b r6 = r6.f52433l
            java.lang.String r7 = "setCurrentScreen cannot be called with the same class and name"
            r6.b(r7)
            return
        L74:
            r0 = 500(0x1f4, float:7.0E-43)
            if (r7 == 0) goto L9e
            int r3 = r7.length()
            if (r3 <= 0) goto L89
            int r3 = r7.length()
            nc.f r4 = r10.f52671e
            r4.getClass()
            if (r3 <= r0) goto L9e
        L89:
            nc.S r6 = r10.f52673g
            nc.C4390i0.m(r6)
            Kl.b r6 = r6.f52433l
            int r7 = r7.length()
            java.lang.String r8 = "Invalid screen name length in setCurrentScreen. Length"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.c(r7, r8)
            return
        L9e:
            if (r8 == 0) goto Lc6
            int r3 = r8.length()
            if (r3 <= 0) goto Lb1
            int r3 = r8.length()
            nc.f r4 = r10.f52671e
            r4.getClass()
            if (r3 <= r0) goto Lc6
        Lb1:
            nc.S r6 = r10.f52673g
            nc.C4390i0.m(r6)
            Kl.b r6 = r6.f52433l
            int r7 = r8.length()
            java.lang.String r8 = "Invalid class name length in setCurrentScreen. Length"
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6.c(r7, r8)
            return
        Lc6:
            nc.S r0 = r10.f52673g
            nc.C4390i0.m(r0)
            Kl.b r0 = r0.f52434o
            if (r7 != 0) goto Ld2
            java.lang.String r3 = "null"
            goto Ld3
        Ld2:
            r3 = r7
        Ld3:
            java.lang.String r4 = "Setting current screen to name, class"
            r0.d(r3, r8, r4)
            nc.V0 r0 = new nc.V0
            nc.K1 r10 = r10.f52676j
            nc.C4390i0.k(r10)
            long r3 = r10.y0()
            r0.<init>(r7, r3, r8)
            r1.put(r2, r0)
            java.lang.String r6 = r6.f30541b
            r7 = 1
            r9.J(r6, r0, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.AppMeasurementDynamiteService.setCurrentScreenByScionActivityInfo(com.google.android.gms.internal.measurement.zzdd, java.lang.String, java.lang.String, long):void");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setDataCollectionEnabled(boolean z5) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.C();
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new n(o02, z5));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setDefaultEventParameters(Bundle bundle) {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new I0(o02, bundle2, 2));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setEventInterceptor(InterfaceC2218k3 interfaceC2218k3) throws RemoteException {
        F0();
        J j10 = new J(27, this, interfaceC2218k3);
        C4384g0 c4384g0 = this.f30803a.f52674h;
        C4390i0.m(c4384g0);
        if (c4384g0.H()) {
            O0 o02 = this.f30803a.n;
            C4390i0.l(o02);
            o02.O(j10);
        } else {
            C4384g0 c4384g02 = this.f30803a.f52674h;
            C4390i0.m(c4384g02);
            c4384g02.K(new RunnableC2926o0(17, this, j10));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setInstanceIdProvider(InterfaceC2248n3 interfaceC2248n3) throws RemoteException {
        F0();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setMeasurementEnabled(boolean z5, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        Boolean valueOf = Boolean.valueOf(z5);
        o02.C();
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new RunnableC2926o0(15, o02, valueOf));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setMinimumSessionDuration(long j10) throws RemoteException {
        F0();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setSessionTimeoutDuration(long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C4384g0 c4384g0 = ((C4390i0) o02.f50144b).f52674h;
        C4390i0.m(c4384g0);
        c4384g0.K(new D0(o02, j10, 0));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setSgtmDebugInfo(Intent intent) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        Uri data = intent.getData();
        if (data == null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.m.b("Activity intent has no data. Preview Mode was not enabled.");
            return;
        }
        String queryParameter = data.getQueryParameter("sgtm_debug_enable");
        if (queryParameter == null || !queryParameter.equals("1")) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.m.b("[sgtm] Preview Mode was not enabled.");
            c4390i0.f52671e.f52611d = null;
            return;
        }
        String queryParameter2 = data.getQueryParameter("sgtm_preview_key");
        if (TextUtils.isEmpty(queryParameter2)) {
            return;
        }
        S s11 = c4390i0.f52673g;
        C4390i0.m(s11);
        s11.m.c(queryParameter2, "[sgtm] Preview Mode was enabled. Using the sgtmPreviewKey: ");
        c4390i0.f52671e.f52611d = queryParameter2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setUserId(String str, long j10) throws RemoteException {
        F0();
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        C4390i0 c4390i0 = (C4390i0) o02.f50144b;
        if (str != null && TextUtils.isEmpty(str)) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52431j.b("User ID must be non-empty or null");
        } else {
            C4384g0 c4384g0 = c4390i0.f52674h;
            C4390i0.m(c4384g0);
            c4384g0.K(new h(9, o02, str));
            o02.L(null, "_id", str, true, j10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void setUserProperty(String str, String str2, c cVar, boolean z5, long j10) throws RemoteException {
        F0();
        Object unwrap = ObjectWrapper.unwrap(cVar);
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.L(str, str2, unwrap, z5, j10);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2148d3
    public void unregisterOnMeasurementEventListener(InterfaceC2218k3 interfaceC2218k3) throws RemoteException {
        InterfaceC4424x0 interfaceC4424x0;
        F0();
        C5263f c5263f = this.f30804b;
        synchronized (c5263f) {
            interfaceC4424x0 = (InterfaceC4424x0) c5263f.remove(Integer.valueOf(interfaceC2218k3.w()));
        }
        if (interfaceC4424x0 == null) {
            interfaceC4424x0 = new L1(this, interfaceC2218k3);
        }
        O0 o02 = this.f30803a.n;
        C4390i0.l(o02);
        o02.Q(interfaceC4424x0);
    }
}
