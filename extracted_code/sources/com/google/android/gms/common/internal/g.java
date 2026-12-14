package com.google.android.gms.common.internal;

import A.B;
import Ib.m;
import ac.HandlerC1144e;
import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.BaseGmsClient;

/* loaded from: classes.dex */
public final class g extends HandlerC1144e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BaseGmsClient f29093a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(BaseGmsClient baseGmsClient, Looper looper) {
        super(looper, 2);
        this.f29093a = baseGmsClient;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        m mVar;
        BaseGmsClient baseGmsClient = this.f29093a;
        if (baseGmsClient.f28984E.get() != message.arg1) {
            int i10 = message.what;
            if ((i10 == 2 || i10 == 1 || i10 == 7) && (mVar = (m) message.obj) != null) {
                synchronized (mVar) {
                    mVar.f7770a = null;
                }
                BaseGmsClient baseGmsClient2 = mVar.f7772c;
                synchronized (baseGmsClient2.f29000r) {
                    baseGmsClient2.f29000r.remove(mVar);
                }
                return;
            }
            return;
        }
        int i11 = message.what;
        if ((i11 == 1 || i11 == 7 || ((i11 == 4 && !baseGmsClient.enableLocalFallback()) || message.what == 5)) && !baseGmsClient.isConnecting()) {
            m mVar2 = (m) message.obj;
            if (mVar2 != null) {
                synchronized (mVar2) {
                    mVar2.f7770a = null;
                }
                BaseGmsClient baseGmsClient3 = mVar2.f7772c;
                synchronized (baseGmsClient3.f29000r) {
                    baseGmsClient3.f29000r.remove(mVar2);
                }
                return;
            }
            return;
        }
        int i12 = message.what;
        if (i12 == 4) {
            baseGmsClient.f28980A = new ConnectionResult(message.arg2, null, null);
            if (baseGmsClient.d() && !baseGmsClient.f28981B) {
                baseGmsClient.e(3, null);
                return;
            }
            ConnectionResult connectionResult = baseGmsClient.f28980A;
            if (connectionResult == null) {
                connectionResult = new ConnectionResult(8, null, null);
            }
            baseGmsClient.f28998p.onReportServiceBinding(connectionResult);
            baseGmsClient.onConnectionFailed(connectionResult);
            return;
        }
        if (i12 == 5) {
            ConnectionResult connectionResult2 = baseGmsClient.f28980A;
            if (connectionResult2 == null) {
                connectionResult2 = new ConnectionResult(8, null, null);
            }
            baseGmsClient.f28998p.onReportServiceBinding(connectionResult2);
            baseGmsClient.onConnectionFailed(connectionResult2);
            return;
        }
        if (i12 == 3) {
            Object obj = message.obj;
            ConnectionResult connectionResult3 = new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null);
            baseGmsClient.f28998p.onReportServiceBinding(connectionResult3);
            baseGmsClient.onConnectionFailed(connectionResult3);
            return;
        }
        if (i12 == 6) {
            baseGmsClient.e(5, null);
            BaseGmsClient.BaseConnectionCallbacks baseConnectionCallbacks = baseGmsClient.u;
            if (baseConnectionCallbacks != null) {
                baseConnectionCallbacks.onConnectionSuspended(message.arg2);
            }
            baseGmsClient.onConnectionSuspended(message.arg2);
            baseGmsClient.b(5, 1, null);
            return;
        }
        if (i12 == 2 && !baseGmsClient.isConnected()) {
            m mVar3 = (m) message.obj;
            if (mVar3 != null) {
                synchronized (mVar3) {
                    mVar3.f7770a = null;
                }
                BaseGmsClient baseGmsClient4 = mVar3.f7772c;
                synchronized (baseGmsClient4.f29000r) {
                    baseGmsClient4.f29000r.remove(mVar3);
                }
                return;
            }
            return;
        }
        int i13 = message.what;
        if (i13 != 2 && i13 != 1 && i13 != 7) {
            Log.wtf("GmsClient", B.j(i13, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i13).length() + 34)), new Exception());
            return;
        }
        m mVar4 = (m) message.obj;
        synchronized (mVar4) {
            try {
                bool = mVar4.f7770a;
                if (mVar4.f7771b) {
                    String obj2 = mVar4.toString();
                    StringBuilder sb2 = new StringBuilder(obj2.length() + 47);
                    sb2.append("Callback proxy ");
                    sb2.append(obj2);
                    sb2.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb2.toString());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (bool != null) {
            BaseGmsClient baseGmsClient5 = mVar4.f7775f;
            int i14 = mVar4.f7773d;
            if (i14 != 0) {
                baseGmsClient5.e(1, null);
                Bundle bundle = mVar4.f7774e;
                mVar4.b(new ConnectionResult(i14, bundle != null ? (PendingIntent) bundle.getParcelable(BaseGmsClient.KEY_PENDING_INTENT) : null, null));
            } else if (!mVar4.a()) {
                baseGmsClient5.e(1, null);
                mVar4.b(new ConnectionResult(8, null, null));
            }
        }
        synchronized (mVar4) {
            mVar4.f7771b = true;
        }
        synchronized (mVar4) {
            mVar4.f7770a = null;
        }
        BaseGmsClient baseGmsClient6 = mVar4.f7772c;
        synchronized (baseGmsClient6.f29000r) {
            baseGmsClient6.f29000r.remove(mVar4);
        }
    }
}
