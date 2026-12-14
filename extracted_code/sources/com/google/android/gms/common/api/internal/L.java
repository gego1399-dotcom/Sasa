package com.google.android.gms.common.api.internal;

import Ib.InterfaceC0512a;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.signin.internal.zak;
import java.util.Set;

/* loaded from: classes3.dex */
public final class L implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28825a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f28826b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28827c;

    public /* synthetic */ L(int i10, Object obj, Object obj2) {
        this.f28825a = i10;
        this.f28827c = obj;
        this.f28826b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f28825a) {
            case 0:
                M m = (M) this.f28827c;
                if (m.f28833a) {
                    J j10 = (J) this.f28826b;
                    ConnectionResult connectionResult = j10.f28822b;
                    int i10 = connectionResult.f28685b;
                    GoogleApiAvailability googleApiAvailability = m.f28836d;
                    if (!googleApiAvailability.zaj(i10)) {
                        Log.w("BaseLifecycleHelper", "Not showing dialog since ConnectionResult is not user-facing: ".concat(String.valueOf(connectionResult)));
                        m.a(connectionResult, j10.f28821a);
                        return;
                    }
                    if (connectionResult.f28685b != 0 && connectionResult.f28686c != null) {
                        m.mLifecycleFragment.startActivityForResult(GoogleApiActivity.a(m.getActivity(), (PendingIntent) Preconditions.checkNotNull(connectionResult.f28686c), j10.f28821a, false), 1);
                        return;
                    }
                    if (googleApiAvailability.getErrorResolutionIntent(m.getActivity(), connectionResult.f28685b, null) != null) {
                        googleApiAvailability.zab(m.getActivity(), m.mLifecycleFragment, connectionResult.f28685b, 2, m);
                        googleApiAvailability.zae(m.getActivity().getApplicationContext(), connectionResult, true);
                        return;
                    } else {
                        if (connectionResult.f28685b != 18) {
                            m.a(connectionResult, j10.f28821a);
                            return;
                        }
                        googleApiAvailability.zag(m.getActivity().getApplicationContext(), new K(this, googleApiAvailability.zaf(m.getActivity(), m)));
                        googleApiAvailability.zae(m.getActivity().getApplicationContext(), connectionResult, true);
                        return;
                    }
                }
                return;
            case 1:
                ListenerHolder listenerHolder = (ListenerHolder) this.f28826b;
                ListenerHolder.Notifier notifier = (ListenerHolder.Notifier) this.f28827c;
                ListenerHolder.ListenerKey listenerKey = listenerHolder.f28830b;
                if (listenerKey == null) {
                    notifier.onNotifyListenerFailed();
                    return;
                }
                try {
                    notifier.notifyListener(listenerKey.f28831a);
                    return;
                } catch (RuntimeException e10) {
                    notifier.onNotifyListenerFailed();
                    throw e10;
                }
            case 2:
                NonGmsServiceBrokerClient nonGmsServiceBrokerClient = (NonGmsServiceBrokerClient) this.f28826b;
                IBinder iBinder = (IBinder) this.f28827c;
                nonGmsServiceBrokerClient.f28846i = false;
                nonGmsServiceBrokerClient.f28845h = iBinder;
                nonGmsServiceBrokerClient.b();
                nonGmsServiceBrokerClient.f28842e.onConnected(new Bundle());
                return;
            default:
                A a2 = (A) this.f28827c;
                zak zakVar = (zak) this.f28826b;
                a2.getClass();
                ConnectionResult connectionResult2 = zakVar.f30909b;
                if (connectionResult2.f()) {
                    zaaa zaaaVar = (zaaa) Preconditions.checkNotNull(zakVar.f30910c);
                    ConnectionResult connectionResult3 = zaaaVar.f29101c;
                    if (!connectionResult3.f()) {
                        String valueOf = String.valueOf(connectionResult3);
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(valueOf), new Exception());
                        a2.f28759v.a(connectionResult3);
                        a2.u.disconnect();
                        return;
                    }
                    C2043o c2043o = a2.f28759v;
                    InterfaceC0512a f6 = zaaaVar.f();
                    Set<Scope> set = a2.f28757s;
                    c2043o.getClass();
                    if (f6 == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        c2043o.a(new ConnectionResult(4, null, null));
                    } else {
                        c2043o.f28906c = f6;
                        c2043o.f28907d = set;
                        if (c2043o.f28908e) {
                            c2043o.f28904a.getRemoteService(f6, set);
                        }
                    }
                } else {
                    a2.f28759v.a(connectionResult2);
                }
                a2.u.disconnect();
                return;
        }
    }

    public /* synthetic */ L(int i10, Object obj, Object obj2, boolean z5) {
        this.f28825a = i10;
        this.f28826b = obj;
        this.f28827c = obj2;
    }
}
