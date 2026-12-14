package dc;

import android.content.Context;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.InterfaceC2168f3;
import com.google.android.gms.measurement.internal.zzr;
import io.sentry.ILogger;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.android.replay.util.MainLooperHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import nc.BinderC4405n0;
import nc.C4390i0;
import nc.C4394j1;
import nc.E1;
import nc.InterfaceC4355C;
import nc.InterfaceC4357E;
import nc.K1;

/* renamed from: dc.q0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2930q0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42210a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f42211b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f42212c;

    /* renamed from: d, reason: collision with root package name */
    public Object f42213d;

    /* renamed from: e, reason: collision with root package name */
    public Object f42214e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f42215f;

    public /* synthetic */ RunnableC2930q0(Object obj, String str, String str2, Object obj2, IInterface iInterface, int i10) {
        this.f42210a = i10;
        this.f42215f = obj;
        this.f42211b = str;
        this.f42212c = str2;
        this.f42213d = obj2;
        this.f42214e = iInterface;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        AtomicReference atomicReference;
        C4394j1 c4394j1;
        InterfaceC4355C interfaceC4355C;
        K1 k12;
        InterfaceC4355C interfaceC4355C2;
        switch (this.f42210a) {
            case 0:
                String str = (String) this.f42211b;
                BinderC2928p0 binderC2928p0 = (BinderC2928p0) this.f42215f;
                Context context = binderC2928p0.f42207t;
                HashMap hashMap = binderC2928p0.f42203b;
                try {
                    z5 = true;
                    if (!hashMap.containsKey(str)) {
                        hashMap.put(str, binderC2928p0.f42205r.Z(str, (String) this.f42212c, (String) this.f42213d));
                    }
                } catch (Exception e10) {
                    AbstractC2931r0.p("Fail to load container: ", e10, context);
                    z5 = false;
                }
                try {
                    U u = (U) this.f42214e;
                    if (u != null) {
                        u.V(str, z5);
                        return;
                    }
                    return;
                } catch (RemoteException e11) {
                    AbstractC2931r0.p("Error relaying callback: ", e11, context);
                    return;
                }
            case 1:
                SentryOptions sentryOptions = (SentryOptions) this.f42211b;
                if (!((AtomicBoolean) this.f42215f).get()) {
                    if (sentryOptions.getSessionReplay().isDebug()) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Not capturing frames, recording is not running.", new Object[0]);
                        return;
                    }
                    return;
                }
                try {
                    if (sentryOptions.getSessionReplay().isDebug()) {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Capturing a frame.", new Object[0]);
                    }
                    io.sentry.android.replay.u uVar = (io.sentry.android.replay.u) this.f42213d;
                    if (uVar != null) {
                        uVar.b();
                    }
                } catch (Throwable th2) {
                    sentryOptions.getLogger().j(SentryLevel.ERROR, "Failed to capture a frame", th2);
                }
                if (sentryOptions.getSessionReplay().isDebug()) {
                    ILogger logger = sentryOptions.getLogger();
                    SentryLevel sentryLevel = SentryLevel.DEBUG;
                    StringBuilder sb2 = new StringBuilder("Posting the capture runnable again, frame rate is ");
                    ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f42214e;
                    logger.n(sentryLevel, Rh.C.k(screenshotRecorderConfig != null ? screenshotRecorderConfig.getFrameRate() : 1, " fps.", sb2), new Object[0]);
                }
                if (((MainLooperHandler) this.f42212c).f48936a.postDelayed(this, 1000 / (((ScreenshotRecorderConfig) this.f42214e) != null ? r4.getFrameRate() : 1))) {
                    return;
                }
                sentryOptions.getLogger().n(SentryLevel.WARNING, "Failed to post the capture runnable, main looper is shutting down.", new Object[0]);
                return;
            case 2:
                BinderC4405n0 binderC4405n0 = (BinderC4405n0) this.f42212c;
                zzr zzrVar = (zzr) this.f42213d;
                Bundle bundle = (Bundle) this.f42214e;
                InterfaceC4357E interfaceC4357E = (InterfaceC4357E) this.f42215f;
                String str2 = (String) this.f42211b;
                E1 e12 = binderC4405n0.f52753a;
                e12.W();
                try {
                    interfaceC4357E.Q(e12.e0(bundle, zzrVar));
                    return;
                } catch (RemoteException e13) {
                    e12.b().f52428g.d(str2, e13, "Failed to return trigger URIs for app");
                    return;
                }
            case 3:
                AtomicReference atomicReference2 = (AtomicReference) this.f42213d;
                synchronized (atomicReference2) {
                    try {
                        try {
                            c4394j1 = (C4394j1) this.f42215f;
                            interfaceC4355C = c4394j1.f52698e;
                        } catch (RemoteException e14) {
                            nc.S s6 = ((C4390i0) ((C4394j1) this.f42215f).f50144b).f52673g;
                            C4390i0.m(s6);
                            s6.f52428g.e("(legacy) Failed to get conditional properties; remote exception", null, (String) this.f42211b, e14);
                            ((AtomicReference) this.f42213d).set(Collections.EMPTY_LIST);
                            atomicReference = (AtomicReference) this.f42213d;
                        }
                        if (interfaceC4355C == null) {
                            nc.S s10 = ((C4390i0) c4394j1.f50144b).f52673g;
                            C4390i0.m(s10);
                            s10.f52428g.e("(legacy) Failed to get conditional properties; not connected to service", null, (String) this.f42211b, (String) this.f42212c);
                            atomicReference2.set(Collections.EMPTY_LIST);
                            atomicReference2.notify();
                            return;
                        }
                        if (TextUtils.isEmpty(null)) {
                            zzr zzrVar2 = (zzr) this.f42214e;
                            Preconditions.checkNotNull(zzrVar2);
                            atomicReference2.set(interfaceC4355C.A0((String) this.f42211b, (String) this.f42212c, zzrVar2));
                        } else {
                            atomicReference2.set(interfaceC4355C.l(null, (String) this.f42211b, (String) this.f42212c));
                        }
                        c4394j1.O();
                        atomicReference = (AtomicReference) this.f42213d;
                        atomicReference.notify();
                        return;
                    } catch (Throwable th3) {
                        ((AtomicReference) this.f42213d).notify();
                        throw th3;
                    }
                }
            default:
                InterfaceC2168f3 interfaceC2168f3 = (InterfaceC2168f3) this.f42214e;
                String str3 = (String) this.f42212c;
                String str4 = (String) this.f42211b;
                C4394j1 c4394j12 = (C4394j1) this.f42215f;
                ArrayList arrayList = new ArrayList();
                try {
                    try {
                        interfaceC4355C2 = c4394j12.f52698e;
                    } catch (RemoteException e15) {
                        nc.S s11 = ((C4390i0) c4394j12.f50144b).f52673g;
                        C4390i0.m(s11);
                        s11.f52428g.e("Failed to get conditional properties; remote exception", str4, str3, e15);
                    }
                    if (interfaceC4355C2 == null) {
                        C4390i0 c4390i0 = (C4390i0) c4394j12.f50144b;
                        nc.S s12 = c4390i0.f52673g;
                        C4390i0.m(s12);
                        s12.f52428g.d(str4, str3, "Failed to get conditional properties; not connected to service");
                        k12 = c4390i0.f52676j;
                        C4390i0.k(k12);
                        k12.t0(interfaceC2168f3, arrayList);
                        return;
                    }
                    zzr zzrVar3 = (zzr) this.f42213d;
                    Preconditions.checkNotNull(zzrVar3);
                    arrayList = K1.u0(interfaceC4355C2.A0(str4, str3, zzrVar3));
                    c4394j12.O();
                    k12 = ((C4390i0) c4394j12.f50144b).f52676j;
                    C4390i0.k(k12);
                    k12.t0(interfaceC2168f3, arrayList);
                    return;
                } catch (Throwable th4) {
                    K1 k13 = ((C4390i0) c4394j12.f50144b).f52676j;
                    C4390i0.k(k13);
                    k13.t0(interfaceC2168f3, arrayList);
                    throw th4;
                }
        }
    }

    public /* synthetic */ RunnableC2930q0(BinderC4405n0 binderC4405n0, zzr zzrVar, Bundle bundle, InterfaceC4357E interfaceC4357E, String str) {
        this.f42210a = 2;
        this.f42212c = binderC4405n0;
        this.f42213d = zzrVar;
        this.f42214e = bundle;
        this.f42215f = interfaceC4357E;
        this.f42211b = str;
    }

    public RunnableC2930q0(C4394j1 c4394j1, AtomicReference atomicReference, String str, String str2, zzr zzrVar) {
        this.f42210a = 3;
        this.f42213d = atomicReference;
        this.f42211b = str;
        this.f42212c = str2;
        this.f42214e = zzrVar;
        this.f42215f = c4394j1;
    }

    public RunnableC2930q0(SentryOptions options, MainLooperHandler mainLooperHandler) {
        this.f42210a = 1;
        Intrinsics.d(options, "options");
        Intrinsics.d(mainLooperHandler, "mainLooperHandler");
        this.f42211b = options;
        this.f42212c = mainLooperHandler;
        this.f42215f = new AtomicBoolean(true);
    }
}
