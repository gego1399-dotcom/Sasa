package com.google.android.gms.common.api.internal;

import ac.HandlerC1144e;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.GmsClientFlags;
import com.google.android.gms.common.internal.GmsClientSupervisor;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.RootTelemetryConfigManager;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.DeviceProperties;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import tc.C4874j;
import tc.C4881q;
import y.AbstractC5266i;
import y.C5258a;
import y.C5264g;

/* loaded from: classes.dex */
public class GoogleApiManager implements Handler.Callback {

    /* renamed from: s, reason: collision with root package name */
    public static GoogleApiManager f28794s;

    /* renamed from: c, reason: collision with root package name */
    public TelemetryData f28798c;

    /* renamed from: d, reason: collision with root package name */
    public TelemetryLoggingClient f28799d;

    /* renamed from: e, reason: collision with root package name */
    public final Context f28800e;

    /* renamed from: f, reason: collision with root package name */
    public final GoogleApiAvailability f28801f;

    /* renamed from: g, reason: collision with root package name */
    public final Ib.l f28802g;
    public final HandlerC1144e n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f28808o;

    /* renamed from: p, reason: collision with root package name */
    public static final Status f28791p = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* renamed from: q, reason: collision with root package name */
    public static final Status f28792q = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* renamed from: r, reason: collision with root package name */
    public static final Object f28793r = new Object();

    /* renamed from: t, reason: collision with root package name */
    public static volatile boolean f28795t = false;

    /* renamed from: a, reason: collision with root package name */
    public long f28796a = 10000;

    /* renamed from: b, reason: collision with root package name */
    public boolean f28797b = false;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicInteger f28803h = new AtomicInteger(1);

    /* renamed from: i, reason: collision with root package name */
    public final AtomicInteger f28804i = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f28805j = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: k, reason: collision with root package name */
    public C2033e f28806k = null;

    /* renamed from: l, reason: collision with root package name */
    public final C5264g f28807l = new C5264g(0);
    public final C5264g m = new C5264g(0);

    private GoogleApiManager(Context context, Looper looper, GoogleApiAvailability googleApiAvailability) {
        this.f28808o = true;
        this.f28800e = context;
        HandlerC1144e handlerC1144e = new HandlerC1144e(looper, this);
        Looper.getMainLooper();
        this.n = handlerC1144e;
        this.f28801f = googleApiAvailability;
        this.f28802g = new Ib.l(googleApiAvailability);
        if (DeviceProperties.isAuto(context)) {
            this.f28808o = false;
        }
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(6));
    }

    public static Status c(ApiKey apiKey, ConnectionResult connectionResult) {
        String str = apiKey.f28761b.f28703c;
        String valueOf = String.valueOf(connectionResult);
        return new Status(connectionResult, A.B.r(new StringBuilder(String.valueOf(str).length() + 63 + valueOf.length()), "API: ", str, " is not available on this device. Connection failed with: ", valueOf), 17);
    }

    public static GoogleApiManager d(Context context) {
        GoogleApiManager googleApiManager;
        synchronized (f28793r) {
            try {
                if (f28794s == null) {
                    Looper looper = GmsClientSupervisor.getOrStartHandlerThread().getLooper();
                    boolean isBindServiceOptimizationEnabled = GmsClientFlags.isBindServiceOptimizationEnabled(context.getPackageName());
                    f28795t = isBindServiceOptimizationEnabled;
                    GoogleApiManager googleApiManager2 = new GoogleApiManager(context.getApplicationContext(), looper, GoogleApiAvailability.getInstance());
                    if (isBindServiceOptimizationEnabled) {
                        GmsClient.f29045J = Ib.k.a(googleApiManager2.f28800e);
                    }
                    f28794s = googleApiManager2;
                }
                googleApiManager = f28794s;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return googleApiManager;
    }

    public static void reportSignOut() {
        synchronized (f28793r) {
            try {
                GoogleApiManager googleApiManager = f28794s;
                if (googleApiManager != null) {
                    googleApiManager.f28804i.incrementAndGet();
                    HandlerC1144e handlerC1144e = googleApiManager.n;
                    handlerC1144e.sendMessageAtFrontOfQueue(handlerC1144e.obtainMessage(10));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final C2040l a(GoogleApi googleApi) {
        ApiKey apiKey = googleApi.f28726f;
        ConcurrentHashMap concurrentHashMap = this.f28805j;
        C2040l c2040l = (C2040l) concurrentHashMap.get(apiKey);
        if (c2040l == null) {
            c2040l = new C2040l(this, googleApi);
            concurrentHashMap.put(apiKey, c2040l);
        }
        if (c2040l.f28890b.requiresSignIn()) {
            this.m.add(apiKey);
        }
        c2040l.p();
        return c2040l;
    }

    public final void b(C4874j c4874j, int i10, GoogleApi googleApi) {
        t a2;
        if (i10 == 0 || (a2 = t.a(this, i10, googleApi.f28726f)) == null) {
            return;
        }
        C4881q c4881q = c4874j.f55147a;
        HandlerC1144e handlerC1144e = this.n;
        Objects.requireNonNull(handlerC1144e);
        c4881q.b(new N1.d(2, handlerC1144e), a2);
    }

    public final void e(C2033e c2033e) {
        synchronized (f28793r) {
            try {
                if (this.f28806k != c2033e) {
                    this.f28806k = c2033e;
                    this.f28807l.clear();
                }
                this.f28807l.addAll(c2033e.f28880e);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean f() {
        int i10;
        if (this.f28797b) {
            return false;
        }
        RootTelemetryConfiguration config = RootTelemetryConfigManager.getInstance().getConfig();
        if (config != null && !config.getMethodInvocationTelemetryEnabled()) {
            return false;
        }
        SparseIntArray sparseIntArray = this.f28802g.f7768a;
        synchronized (sparseIntArray) {
            i10 = sparseIntArray.get(203400000, -1);
        }
        return i10 == -1 || i10 == 0;
    }

    public final C4881q g(GoogleApi googleApi, RegisterListenerMethod registerListenerMethod, UnregisterListenerMethod unregisterListenerMethod, Runnable runnable) {
        C4874j c4874j = new C4874j();
        b(c4874j, registerListenerMethod.a(), googleApi);
        w wVar = new w(new E(new x(registerListenerMethod, unregisterListenerMethod, runnable), c4874j), this.f28804i.get(), googleApi);
        HandlerC1144e handlerC1144e = this.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(8, wVar));
        return c4874j.f55147a;
    }

    public final boolean h(ConnectionResult connectionResult, int i10) {
        int i11 = connectionResult.f28685b;
        GoogleApiAvailability googleApiAvailability = this.f28801f;
        if (googleApiAvailability.zaj(i11)) {
            return googleApiAvailability.zad(this.f28800e, connectionResult, i10);
        }
        Log.w("GoogleApiManager", "Not showing notification since connectionResult is not user-facing: ".concat(String.valueOf(connectionResult)));
        return false;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        C2040l c2040l;
        Feature[] f6;
        int i10 = message.what;
        Context context = this.f28800e;
        HandlerC1144e handlerC1144e = this.n;
        ConcurrentHashMap concurrentHashMap = this.f28805j;
        switch (i10) {
            case 1:
                this.f28796a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                handlerC1144e.removeMessages(12);
                Iterator it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    handlerC1144e.sendMessageDelayed(handlerC1144e.obtainMessage(12, (ApiKey) it.next()), this.f28796a);
                }
                return true;
            case 2:
                I i11 = (I) message.obj;
                Iterator it2 = i11.a().iterator();
                while (true) {
                    AbstractC5266i abstractC5266i = (AbstractC5266i) it2;
                    if (!abstractC5266i.hasNext()) {
                        break;
                    } else {
                        ApiKey apiKey = (ApiKey) abstractC5266i.next();
                        C2040l c2040l2 = (C2040l) concurrentHashMap.get(apiKey);
                        if (c2040l2 == null) {
                            i11.c(apiKey, new ConnectionResult(13, null, null), null);
                            return true;
                        }
                        GoogleApiManager googleApiManager = c2040l2.f28888A;
                        Api.Client client = c2040l2.f28890b;
                        if (client.isConnected()) {
                            i11.c(apiKey, ConnectionResult.RESULT_SUCCESS, client.getEndpointPackageName());
                        } else {
                            Preconditions.checkHandlerThread(googleApiManager.n);
                            ConnectionResult connectionResult = c2040l2.f28898y;
                            if (connectionResult != null) {
                                i11.c(apiKey, connectionResult, null);
                            } else {
                                Preconditions.checkHandlerThread(googleApiManager.n);
                                c2040l2.f28893s.add(i11);
                                c2040l2.p();
                            }
                        }
                    }
                }
            case 3:
                for (C2040l c2040l3 : concurrentHashMap.values()) {
                    Preconditions.checkHandlerThread(c2040l3.f28888A.n);
                    c2040l3.f28898y = null;
                    c2040l3.p();
                }
                return true;
            case 4:
            case 8:
            case 13:
                w wVar = (w) message.obj;
                GoogleApi googleApi = wVar.f28925c;
                H h6 = wVar.f28923a;
                C2040l c2040l4 = (C2040l) concurrentHashMap.get(googleApi.f28726f);
                if (c2040l4 == null) {
                    c2040l4 = a(googleApi);
                }
                if (!c2040l4.f28890b.requiresSignIn() || this.f28804i.get() == wVar.f28924b) {
                    c2040l4.n(h6);
                    return true;
                }
                h6.a(f28791p);
                c2040l4.o();
                return true;
            case 5:
                int i12 = message.arg1;
                ConnectionResult connectionResult2 = (ConnectionResult) message.obj;
                Iterator it3 = concurrentHashMap.values().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        c2040l = (C2040l) it3.next();
                        if (c2040l.u == i12) {
                        }
                    } else {
                        c2040l = null;
                    }
                }
                if (c2040l == null) {
                    Log.wtf("GoogleApiManager", Rh.C.t(new StringBuilder(String.valueOf(i12).length() + 65), "Could not find API instance ", i12, " while trying to fail enqueued calls."), new Exception());
                    return true;
                }
                if (connectionResult2.f28685b != 13) {
                    c2040l.g(c(c2040l.f28891q, connectionResult2));
                    return true;
                }
                String errorString = this.f28801f.getErrorString(connectionResult2.f28685b);
                String str = connectionResult2.f28687d;
                c2040l.g(new Status(17, A.B.r(new StringBuilder(String.valueOf(errorString).length() + 69 + String.valueOf(str).length()), "Error resolution was canceled by the user, original error message: ", errorString, ": ", str), null, null));
                return true;
            case 6:
                if (context.getApplicationContext() instanceof Application) {
                    BackgroundDetector.initialize((Application) context.getApplicationContext());
                    BackgroundDetector.getInstance().addListener(new C2037i(this));
                    if (!BackgroundDetector.getInstance().readCurrentStateIfPossible(true)) {
                        this.f28796a = 300000L;
                        return true;
                    }
                }
                return true;
            case 7:
                a((GoogleApi) message.obj);
                return true;
            case 9:
                if (concurrentHashMap.containsKey(message.obj)) {
                    C2040l c2040l5 = (C2040l) concurrentHashMap.get(message.obj);
                    Preconditions.checkHandlerThread(c2040l5.f28888A.n);
                    if (c2040l5.f28896w) {
                        c2040l5.p();
                        return true;
                    }
                }
                return true;
            case 10:
                C5264g c5264g = this.m;
                c5264g.getClass();
                C5258a c5258a = new C5258a(c5264g);
                while (c5258a.hasNext()) {
                    C2040l c2040l6 = (C2040l) concurrentHashMap.remove((ApiKey) c5258a.next());
                    if (c2040l6 != null) {
                        c2040l6.o();
                    }
                }
                c5264g.clear();
                return true;
            case 11:
                if (concurrentHashMap.containsKey(message.obj)) {
                    C2040l c2040l7 = (C2040l) concurrentHashMap.get(message.obj);
                    GoogleApiManager googleApiManager2 = c2040l7.f28888A;
                    Preconditions.checkHandlerThread(googleApiManager2.n);
                    boolean z5 = c2040l7.f28896w;
                    if (z5) {
                        if (z5) {
                            GoogleApiManager googleApiManager3 = c2040l7.f28888A;
                            ApiKey apiKey2 = c2040l7.f28891q;
                            googleApiManager3.n.removeMessages(11, apiKey2);
                            googleApiManager3.n.removeMessages(9, apiKey2);
                            c2040l7.f28896w = false;
                        }
                        c2040l7.g(googleApiManager2.f28801f.isGooglePlayServicesAvailable(googleApiManager2.f28800e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.", null, null) : new Status(22, "API failed to connect while resuming due to an unknown error.", null, null));
                        c2040l7.f28890b.disconnect("Timing out connection while resuming.");
                        return true;
                    }
                }
                return true;
            case 12:
                if (concurrentHashMap.containsKey(message.obj)) {
                    ((C2040l) concurrentHashMap.get(message.obj)).i(true);
                    return true;
                }
                return true;
            case 14:
                C2034f c2034f = (C2034f) message.obj;
                ApiKey a2 = c2034f.a();
                if (concurrentHashMap.containsKey(a2)) {
                    c2034f.b().b(Boolean.valueOf(((C2040l) concurrentHashMap.get(a2)).i(false)));
                    return true;
                }
                c2034f.b().b(Boolean.FALSE);
                return true;
            case 15:
                C2041m c2041m = (C2041m) message.obj;
                if (concurrentHashMap.containsKey(c2041m.a())) {
                    C2040l c2040l8 = (C2040l) concurrentHashMap.get(c2041m.a());
                    if (c2040l8.f28897x.contains(c2041m) && !c2040l8.f28896w) {
                        if (c2040l8.f28890b.isConnected()) {
                            c2040l8.d();
                            return true;
                        }
                        c2040l8.p();
                        return true;
                    }
                }
                return true;
            case 16:
                C2041m c2041m2 = (C2041m) message.obj;
                if (concurrentHashMap.containsKey(c2041m2.a())) {
                    C2040l c2040l9 = (C2040l) concurrentHashMap.get(c2041m2.a());
                    if (c2040l9.f28897x.remove(c2041m2)) {
                        GoogleApiManager googleApiManager4 = c2040l9.f28888A;
                        googleApiManager4.n.removeMessages(15, c2041m2);
                        googleApiManager4.n.removeMessages(16, c2041m2);
                        Feature b7 = c2041m2.b();
                        LinkedList<H> linkedList = c2040l9.f28889a;
                        ArrayList arrayList = new ArrayList(linkedList.size());
                        for (H h10 : linkedList) {
                            if ((h10 instanceof v) && (f6 = ((v) h10).f(c2040l9)) != null && ArrayUtils.contains(f6, b7)) {
                                arrayList.add(h10);
                            }
                        }
                        int size = arrayList.size();
                        for (int i13 = 0; i13 < size; i13++) {
                            H h11 = (H) arrayList.get(i13);
                            linkedList.remove(h11);
                            h11.b(new UnsupportedApiCallException(b7));
                        }
                    }
                }
                return true;
            case 17:
                TelemetryData telemetryData = this.f28798c;
                if (telemetryData != null) {
                    if (telemetryData.f29081a > 0 || f()) {
                        if (this.f28799d == null) {
                            this.f28799d = TelemetryLogging.getClient(context);
                        }
                        this.f28799d.log(telemetryData);
                    }
                    this.f28798c = null;
                    return true;
                }
                return true;
            case 18:
                u uVar = (u) message.obj;
                long j10 = uVar.f28921c;
                MethodInvocation methodInvocation = uVar.f28919a;
                int i14 = uVar.f28920b;
                if (j10 == 0) {
                    TelemetryData telemetryData2 = new TelemetryData(i14, Arrays.asList(methodInvocation));
                    if (this.f28799d == null) {
                        this.f28799d = TelemetryLogging.getClient(context);
                    }
                    this.f28799d.log(telemetryData2);
                    return true;
                }
                TelemetryData telemetryData3 = this.f28798c;
                if (telemetryData3 != null) {
                    List list = telemetryData3.f29082b;
                    if (telemetryData3.f29081a != i14 || (list != null && list.size() >= uVar.f28922d)) {
                        handlerC1144e.removeMessages(17);
                        TelemetryData telemetryData4 = this.f28798c;
                        if (telemetryData4 != null) {
                            if (telemetryData4.f29081a > 0 || f()) {
                                if (this.f28799d == null) {
                                    this.f28799d = TelemetryLogging.getClient(context);
                                }
                                this.f28799d.log(telemetryData4);
                            }
                            this.f28798c = null;
                        }
                    } else {
                        TelemetryData telemetryData5 = this.f28798c;
                        if (telemetryData5.f29082b == null) {
                            telemetryData5.f29082b = new ArrayList();
                        }
                        telemetryData5.f29082b.add(methodInvocation);
                    }
                }
                if (this.f28798c == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(methodInvocation);
                    this.f28798c = new TelemetryData(i14, arrayList2);
                    handlerC1144e.sendMessageDelayed(handlerC1144e.obtainMessage(17), j10);
                    return true;
                }
                return true;
            case 19:
                this.f28797b = false;
                return true;
            default:
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 20);
                sb2.append("Unknown message id: ");
                sb2.append(i10);
                Log.w("GoogleApiManager", sb2.toString());
                return false;
        }
    }

    public final void i(ConnectionResult connectionResult, int i10) {
        if (h(connectionResult, i10)) {
            return;
        }
        HandlerC1144e handlerC1144e = this.n;
        handlerC1144e.sendMessage(handlerC1144e.obtainMessage(5, i10, 0, connectionResult));
    }
}
