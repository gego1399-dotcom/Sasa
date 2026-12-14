package Eb;

import Ib.v;
import Ib.w;
import Ib.x;
import android.content.ComponentName;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.android.SystemUtils;

/* loaded from: classes.dex */
public final /* synthetic */ class j implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4185a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4186b;

    public /* synthetic */ j(int i10, Object obj) {
        this.f4185a = i10;
        this.f4186b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f4185a) {
            case 0:
                int i10 = message.arg1;
                Log.isLoggable("MessengerIpcClient", 3);
                k kVar = (k) this.f4186b;
                synchronized (kVar) {
                    try {
                        l lVar = (l) kVar.f4191e.get(i10);
                        if (lVar == null) {
                            Log.w("MessengerIpcClient", "Received response for unknown request: " + i10);
                            return true;
                        }
                        kVar.f4191e.remove(i10);
                        kVar.c();
                        Bundle data = message.getData();
                        if (data.getBoolean("unsupported", false)) {
                            lVar.b(new m("Not supported by GmsCore", null));
                            return true;
                        }
                        switch (lVar.f4197e) {
                            case 0:
                                if (!data.getBoolean("ack", false)) {
                                    lVar.b(new m("Invalid response to one way request", null));
                                    return true;
                                }
                                if (Log.isLoggable("MessengerIpcClient", 3)) {
                                    lVar.toString();
                                }
                                lVar.f4194b.b(null);
                                return true;
                            default:
                                Bundle bundle = data.getBundle("data");
                                if (bundle == null) {
                                    bundle = Bundle.EMPTY;
                                }
                                if (Log.isLoggable("MessengerIpcClient", 3)) {
                                    lVar.toString();
                                    String.valueOf(bundle);
                                }
                                lVar.f4194b.b(bundle);
                                return true;
                        }
                    } finally {
                    }
                }
            default:
                int i11 = message.what;
                if (i11 == 0) {
                    x xVar = (x) this.f4186b;
                    synchronized (xVar.f7797g) {
                        try {
                            v vVar = (v) message.obj;
                            w wVar = (w) xVar.f7797g.get(vVar);
                            if (wVar != null && wVar.f7790a.isEmpty()) {
                                if (wVar.f7792c) {
                                    v vVar2 = wVar.f7794e;
                                    x xVar2 = wVar.f7796g;
                                    xVar2.f7799i.removeMessages(1, vVar2);
                                    xVar2.f7801k.unbindService(xVar2.f7798h, wVar);
                                    wVar.f7792c = false;
                                    wVar.f7791b = 2;
                                }
                                xVar.f7797g.remove(vVar);
                            }
                        } finally {
                        }
                    }
                } else {
                    if (i11 != 1) {
                        return false;
                    }
                    x xVar3 = (x) this.f4186b;
                    synchronized (xVar3.f7797g) {
                        try {
                            v vVar3 = (v) message.obj;
                            w wVar2 = (w) xVar3.f7797g.get(vVar3);
                            if (wVar2 != null && wVar2.f7791b == 3) {
                                String valueOf = String.valueOf(vVar3);
                                StringBuilder sb2 = new StringBuilder(valueOf.length() + 47);
                                sb2.append("Timeout waiting for ServiceConnection callback ");
                                sb2.append(valueOf);
                                Log.e("GmsClientSupervisor", sb2.toString(), new Exception());
                                ComponentName componentName = wVar2.f7795f;
                                if (componentName == null) {
                                    componentName = vVar3.f7787c;
                                }
                                if (componentName == null) {
                                    String str = vVar3.f7786b;
                                    Preconditions.checkNotNull(str);
                                    componentName = new ComponentName(str, SystemUtils.UNKNOWN);
                                }
                                wVar2.onServiceDisconnected(componentName);
                            }
                        } finally {
                        }
                    }
                }
                return true;
        }
    }
}
