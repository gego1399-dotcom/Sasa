package com.google.android.gms.common.api.internal;

import ac.HandlerC1144e;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.AttributionSourceWrapper;
import com.google.android.gms.signin.internal.SignInClientImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import tc.C4874j;
import y.C5263f;

/* renamed from: com.google.android.gms.common.api.internal.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2040l implements Fb.e, Fb.f {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ GoogleApiManager f28888A;

    /* renamed from: b, reason: collision with root package name */
    public final Api.Client f28890b;

    /* renamed from: q, reason: collision with root package name */
    public final ApiKey f28891q;

    /* renamed from: r, reason: collision with root package name */
    public final C2032d f28892r;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final A f28895v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f28896w;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f28889a = new LinkedList();

    /* renamed from: s, reason: collision with root package name */
    public final HashSet f28893s = new HashSet();

    /* renamed from: t, reason: collision with root package name */
    public final HashMap f28894t = new HashMap();

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList f28897x = new ArrayList();

    /* renamed from: y, reason: collision with root package name */
    public ConnectionResult f28898y = null;

    /* renamed from: z, reason: collision with root package name */
    public int f28899z = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public C2040l(GoogleApiManager googleApiManager, GoogleApi googleApi) {
        String contextAttributionTag;
        this.f28888A = googleApiManager;
        HandlerC1144e handlerC1144e = googleApiManager.n;
        Api.Client buildClient = ((Api.AbstractClientBuilder) Preconditions.checkNotNull(googleApi.f28724d.f28701a)).buildClient(googleApi.f28721a, handlerC1144e.getLooper(), googleApi.createClientSettingsBuilder().build(), (ClientSettings) googleApi.f28725e, (Fb.e) this, (Fb.f) this);
        UserHandle userHandle = googleApi.f28729i;
        if (userHandle != null && (buildClient instanceof BaseGmsClient)) {
            ((BaseGmsClient) buildClient).setUserHandle(userHandle);
        }
        AttributionSourceWrapper attributionSourceWrapper = googleApi.f28723c;
        if (attributionSourceWrapper != null && (buildClient instanceof BaseGmsClient)) {
            ((BaseGmsClient) buildClient).setAttributionSourceWrapper(attributionSourceWrapper);
        } else if ((attributionSourceWrapper == null || !(buildClient instanceof NonGmsServiceBrokerClient)) && (contextAttributionTag = googleApi.getContextAttributionTag()) != null && (buildClient instanceof BaseGmsClient)) {
            ((BaseGmsClient) buildClient).setAttributionTag(contextAttributionTag);
        }
        this.f28890b = buildClient;
        this.f28891q = googleApi.f28726f;
        this.f28892r = new C2032d();
        this.u = googleApi.f28728h;
        if (buildClient.requiresSignIn()) {
            this.f28895v = new A(googleApiManager.f28800e, handlerC1144e, googleApi.createClientSettingsBuilder().build());
        } else {
            this.f28895v = null;
        }
    }

    public final void a() {
        Api.Client client = this.f28890b;
        GoogleApiManager googleApiManager = this.f28888A;
        Preconditions.checkHandlerThread(googleApiManager.n);
        this.f28898y = null;
        j(ConnectionResult.RESULT_SUCCESS);
        if (this.f28896w) {
            HandlerC1144e handlerC1144e = googleApiManager.n;
            ApiKey apiKey = this.f28891q;
            handlerC1144e.removeMessages(11, apiKey);
            googleApiManager.n.removeMessages(9, apiKey);
            this.f28896w = false;
        }
        Iterator it = this.f28894t.values().iterator();
        while (it.hasNext()) {
            RegisterListenerMethod registerListenerMethod = ((x) it.next()).f28926a;
            if (k(registerListenerMethod.getRequiredFeatures()) != null) {
                it.remove();
            } else {
                try {
                    registerListenerMethod.registerListener(client, new C4874j());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    client.disconnect("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException e10) {
                    e = e10;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                } catch (RuntimeException e11) {
                    e = e11;
                    Log.e("GoogleApiManager", "Failed to register listener on re-connection.", e);
                    it.remove();
                }
            }
        }
        d();
        h();
    }

    public final void b(int i10) {
        Preconditions.checkHandlerThread(this.f28888A.n);
        this.f28898y = null;
        this.f28896w = true;
        String lastDisconnectMessage = this.f28890b.getLastDisconnectMessage();
        C2032d c2032d = this.f28892r;
        c2032d.getClass();
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i10 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i10 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (lastDisconnectMessage != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(lastDisconnectMessage);
        }
        c2032d.a(new Status(20, sb2.toString(), null, null), true);
        ApiKey apiKey = this.f28891q;
        GoogleApiManager googleApiManager = this.f28888A;
        HandlerC1144e handlerC1144e = googleApiManager.n;
        handlerC1144e.sendMessageDelayed(Message.obtain(handlerC1144e, 9, apiKey), 5000L);
        HandlerC1144e handlerC1144e2 = googleApiManager.n;
        handlerC1144e2.sendMessageDelayed(Message.obtain(handlerC1144e2, 11, apiKey), 120000L);
        SparseIntArray sparseIntArray = googleApiManager.f28802g.f7768a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        Iterator it = this.f28894t.values().iterator();
        while (it.hasNext()) {
            ((x) it.next()).f28928c.run();
        }
    }

    public final boolean c(ConnectionResult connectionResult) {
        synchronized (GoogleApiManager.f28793r) {
            try {
                GoogleApiManager googleApiManager = this.f28888A;
                if (googleApiManager.f28806k == null || !googleApiManager.f28807l.contains(this.f28891q)) {
                    return false;
                }
                googleApiManager.f28806k.d(connectionResult, this.u);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void d() {
        LinkedList linkedList = this.f28889a;
        ArrayList arrayList = new ArrayList(linkedList);
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            H h6 = (H) arrayList.get(i10);
            if (!this.f28890b.isConnected()) {
                return;
            }
            if (e(h6)) {
                linkedList.remove(h6);
            }
        }
    }

    public final boolean e(H h6) {
        if (!(h6 instanceof v)) {
            C2032d c2032d = this.f28892r;
            Api.Client client = this.f28890b;
            h6.c(c2032d, client.requiresSignIn());
            try {
                h6.d(this);
                return true;
            } catch (DeadObjectException unused) {
                onConnectionSuspended(1);
                client.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        v vVar = (v) h6;
        Feature k10 = k(vVar.f(this));
        if (k10 == null) {
            C2032d c2032d2 = this.f28892r;
            Api.Client client2 = this.f28890b;
            h6.c(c2032d2, client2.requiresSignIn());
            try {
                h6.d(this);
                return true;
            } catch (DeadObjectException unused2) {
                onConnectionSuspended(1);
                client2.disconnect("DeadObjectException thrown while running ApiCallRunner.");
                return true;
            }
        }
        String name = this.f28890b.getClass().getName();
        String name2 = k10.getName();
        long version = k10.getVersion();
        int length = name.length();
        StringBuilder sb2 = new StringBuilder(length + 53 + String.valueOf(name2).length() + 2 + String.valueOf(version).length() + 2);
        A.B.z(sb2, name, " could not execute call because it requires feature (", name2, ", ");
        sb2.append(version);
        sb2.append(").");
        Log.w("GoogleApiManager", sb2.toString());
        GoogleApiManager googleApiManager = this.f28888A;
        if (!googleApiManager.f28808o || !vVar.g(this)) {
            vVar.b(new UnsupportedApiCallException(k10));
            return true;
        }
        int h10 = vVar.h(this);
        C2041m c2041m = new C2041m(this.f28891q, k10);
        ArrayList arrayList = this.f28897x;
        int indexOf = arrayList.indexOf(c2041m);
        if (indexOf >= 0) {
            C2041m c2041m2 = (C2041m) arrayList.get(indexOf);
            googleApiManager.n.removeMessages(15, c2041m2);
            googleApiManager.n.sendMessageDelayed(Message.obtain(googleApiManager.n, 15, c2041m2), 5000L);
            return false;
        }
        arrayList.add(c2041m);
        googleApiManager.n.sendMessageDelayed(Message.obtain(googleApiManager.n, 15, c2041m), 5000L);
        googleApiManager.n.sendMessageDelayed(Message.obtain(googleApiManager.n, 16, c2041m), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null, null, Integer.valueOf(h10));
        if (c(connectionResult)) {
            String name3 = k10.getName();
            long version2 = k10.getVersion();
            StringBuilder sb3 = new StringBuilder(String.valueOf(name3).length() + 61 + String.valueOf(version2).length());
            sb3.append("A dialog should be displayed for missing feature: ");
            sb3.append(name3);
            sb3.append(", version: ");
            sb3.append(version2);
            Log.w("GoogleApiManager", sb3.toString());
            return false;
        }
        if (!googleApiManager.h(connectionResult, this.u)) {
            return false;
        }
        String name4 = k10.getName();
        long version3 = k10.getVersion();
        StringBuilder sb4 = new StringBuilder(String.valueOf(name4).length() + 55 + String.valueOf(version3).length());
        sb4.append("Notification displayed for missing feature: ");
        sb4.append(name4);
        sb4.append(", version: ");
        sb4.append(version3);
        Log.w("GoogleApiManager", sb4.toString());
        return false;
    }

    public final void f(Status status, Exception exc, boolean z5) {
        Preconditions.checkHandlerThread(this.f28888A.n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f28889a.iterator();
        while (it.hasNext()) {
            H h6 = (H) it.next();
            if (!z5 || h6.f28815a == 2) {
                if (status != null) {
                    h6.a(status);
                } else {
                    h6.b(exc);
                }
                it.remove();
            }
        }
    }

    public final void g(Status status) {
        Preconditions.checkHandlerThread(this.f28888A.n);
        f(status, null, false);
    }

    public final void h() {
        GoogleApiManager googleApiManager = this.f28888A;
        HandlerC1144e handlerC1144e = googleApiManager.n;
        ApiKey apiKey = this.f28891q;
        handlerC1144e.removeMessages(12, apiKey);
        HandlerC1144e handlerC1144e2 = googleApiManager.n;
        handlerC1144e2.sendMessageDelayed(handlerC1144e2.obtainMessage(12, apiKey), googleApiManager.f28796a);
    }

    public final boolean i(boolean z5) {
        Preconditions.checkHandlerThread(this.f28888A.n);
        Api.Client client = this.f28890b;
        if (!client.isConnected() || !this.f28894t.isEmpty()) {
            return false;
        }
        C2032d c2032d = this.f28892r;
        if (c2032d.f28878a.isEmpty() && c2032d.f28879b.isEmpty()) {
            client.disconnect("Timing out service connection.");
            return true;
        }
        if (!z5) {
            return false;
        }
        h();
        return false;
    }

    public final void j(ConnectionResult connectionResult) {
        HashSet hashSet = this.f28893s;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((I) it.next()).c(this.f28891q, connectionResult, Objects.equal(connectionResult, ConnectionResult.RESULT_SUCCESS) ? this.f28890b.getEndpointPackageName() : null);
        }
        hashSet.clear();
    }

    public final Feature k(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] availableFeatures = this.f28890b.getAvailableFeatures();
            if (availableFeatures == null) {
                availableFeatures = new Feature[0];
            }
            C5263f c5263f = new C5263f(availableFeatures.length);
            for (Feature feature : availableFeatures) {
                c5263f.put(feature.getName(), Long.valueOf(feature.getVersion()));
            }
            for (Feature feature2 : featureArr) {
                Long l10 = (Long) c5263f.get(feature2.getName());
                if (l10 == null || l10.longValue() < feature2.getVersion()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    public final void l(ConnectionResult connectionResult) {
        Preconditions.checkHandlerThread(this.f28888A.n);
        Api.Client client = this.f28890b;
        String name = client.getClass().getName();
        String valueOf = String.valueOf(connectionResult);
        client.disconnect(A.B.r(new StringBuilder(name.length() + 25 + valueOf.length()), "onSignInFailed for ", name, " with ", valueOf));
        m(connectionResult, null);
    }

    public final void m(ConnectionResult connectionResult, RuntimeException runtimeException) {
        pc.e eVar;
        GoogleApiManager googleApiManager = this.f28888A;
        Preconditions.checkHandlerThread(googleApiManager.n);
        A a2 = this.f28895v;
        if (a2 != null && (eVar = a2.u) != null) {
            eVar.disconnect();
        }
        Preconditions.checkHandlerThread(this.f28888A.n);
        this.f28898y = null;
        SparseIntArray sparseIntArray = googleApiManager.f28802g.f7768a;
        synchronized (sparseIntArray) {
            sparseIntArray.clear();
        }
        j(connectionResult);
        if ((this.f28890b instanceof Kb.k) && connectionResult.f28685b != 24) {
            googleApiManager.f28797b = true;
            HandlerC1144e handlerC1144e = googleApiManager.n;
            handlerC1144e.sendMessageDelayed(handlerC1144e.obtainMessage(19), 300000L);
        }
        int i10 = connectionResult.f28685b;
        if (i10 == 4) {
            g(GoogleApiManager.f28792q);
            return;
        }
        if (i10 == 25) {
            g(GoogleApiManager.c(this.f28891q, connectionResult));
            return;
        }
        LinkedList linkedList = this.f28889a;
        if (linkedList.isEmpty()) {
            this.f28898y = connectionResult;
            return;
        }
        if (runtimeException != null) {
            Preconditions.checkHandlerThread(googleApiManager.n);
            f(null, runtimeException, false);
            return;
        }
        if (!googleApiManager.f28808o) {
            g(GoogleApiManager.c(this.f28891q, connectionResult));
            return;
        }
        ApiKey apiKey = this.f28891q;
        f(GoogleApiManager.c(apiKey, connectionResult), null, true);
        if (linkedList.isEmpty() || c(connectionResult) || googleApiManager.h(connectionResult, this.u)) {
            return;
        }
        if (connectionResult.f28685b == 18) {
            this.f28896w = true;
        }
        if (!this.f28896w) {
            g(GoogleApiManager.c(apiKey, connectionResult));
        } else {
            HandlerC1144e handlerC1144e2 = googleApiManager.n;
            handlerC1144e2.sendMessageDelayed(Message.obtain(handlerC1144e2, 9, apiKey), 5000L);
        }
    }

    public final void n(H h6) {
        Preconditions.checkHandlerThread(this.f28888A.n);
        boolean isConnected = this.f28890b.isConnected();
        LinkedList linkedList = this.f28889a;
        if (isConnected) {
            if (e(h6)) {
                h();
                return;
            } else {
                linkedList.add(h6);
                return;
            }
        }
        linkedList.add(h6);
        ConnectionResult connectionResult = this.f28898y;
        if (connectionResult == null || connectionResult.f28685b == 0 || connectionResult.f28686c == null) {
            p();
        } else {
            m(connectionResult, null);
        }
    }

    public final void o() {
        Preconditions.checkHandlerThread(this.f28888A.n);
        Status status = GoogleApiManager.f28791p;
        g(status);
        C2032d c2032d = this.f28892r;
        c2032d.getClass();
        c2032d.a(status, false);
        for (ListenerHolder.ListenerKey listenerKey : (ListenerHolder.ListenerKey[]) this.f28894t.keySet().toArray(new ListenerHolder.ListenerKey[0])) {
            n(new G(listenerKey, new C4874j()));
        }
        j(new ConnectionResult(4, null, null));
        Api.Client client = this.f28890b;
        if (client.isConnected()) {
            client.onUserSignOut(new C2039k(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        GoogleApiManager googleApiManager = this.f28888A;
        if (Looper.myLooper() == googleApiManager.n.getLooper()) {
            a();
        } else {
            googleApiManager.n.post(new Dc.f(16, this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    public final void onConnectionFailed(ConnectionResult connectionResult) {
        m(connectionResult, null);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i10) {
        GoogleApiManager googleApiManager = this.f28888A;
        if (Looper.myLooper() == googleApiManager.n.getLooper()) {
            b(i10);
        } else {
            googleApiManager.n.post(new O1.a(i10, 2, this));
        }
    }

    public final void p() {
        GoogleApiManager googleApiManager = this.f28888A;
        Preconditions.checkHandlerThread(googleApiManager.n);
        Api.Client client = this.f28890b;
        if (client.isConnected() || client.isConnecting()) {
            return;
        }
        try {
            int a2 = googleApiManager.f28802g.a(googleApiManager.f28800e, client);
            if (a2 != 0) {
                ConnectionResult connectionResult = new ConnectionResult(a2, null, null);
                String name = client.getClass().getName();
                String connectionResult2 = connectionResult.toString();
                StringBuilder sb2 = new StringBuilder(name.length() + 35 + connectionResult2.length());
                sb2.append("The service for ");
                sb2.append(name);
                sb2.append(" is not available: ");
                sb2.append(connectionResult2);
                Log.w("GoogleApiManager", sb2.toString());
                m(connectionResult, null);
                return;
            }
            C2043o c2043o = new C2043o(googleApiManager, client, this.f28891q);
            if (client.requiresSignIn()) {
                A a10 = (A) Preconditions.checkNotNull(this.f28895v);
                pc.e eVar = a10.u;
                if (eVar != null) {
                    eVar.disconnect();
                }
                ClientSettings clientSettings = a10.f28758t;
                clientSettings.f29019j = Integer.valueOf(System.identityHashCode(a10));
                pc.b bVar = a10.f28756r;
                Context context = a10.f28754b;
                Handler handler = a10.f28755q;
                a10.u = (pc.e) bVar.buildClient(context, handler.getLooper(), clientSettings, (Object) clientSettings.f29018i, (Fb.e) a10, (Fb.f) a10);
                a10.f28759v = c2043o;
                Set set = a10.f28757s;
                if (set == null || set.isEmpty()) {
                    handler.post(new Dc.f(18, a10));
                } else {
                    ((SignInClientImpl) a10.u).i();
                }
            }
            try {
                client.connect(c2043o);
            } catch (SecurityException e10) {
                m(new ConnectionResult(10, null, null), e10);
            }
        } catch (IllegalStateException e11) {
            m(new ConnectionResult(10, null, null), e11);
        }
    }
}
