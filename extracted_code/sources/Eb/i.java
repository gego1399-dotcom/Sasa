package Eb;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzd;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4183a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f4184b;

    public /* synthetic */ i(k kVar, int i10) {
        this.f4183a = i10;
        this.f4184b = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f4183a) {
            case 0:
                break;
            default:
                k kVar = this.f4184b;
                synchronized (kVar) {
                    if (kVar.f4187a == 1) {
                        kVar.a("Timed out while binding");
                    }
                }
                return;
        }
        while (true) {
            k kVar2 = this.f4184b;
            synchronized (kVar2) {
                try {
                    if (kVar2.f4187a != 2) {
                        return;
                    }
                    if (kVar2.f4190d.isEmpty()) {
                        kVar2.c();
                        return;
                    }
                    l lVar = (l) kVar2.f4190d.poll();
                    kVar2.f4191e.put(lVar.f4193a, lVar);
                    ((ScheduledExecutorService) kVar2.f4192f.f4201c).schedule(new h(1, kVar2, lVar), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(lVar));
                    }
                    n nVar = kVar2.f4192f;
                    Messenger messenger = kVar2.f4188b;
                    int i10 = lVar.f4195c;
                    Context context = (Context) nVar.f4200b;
                    Message obtain = Message.obtain();
                    obtain.what = i10;
                    obtain.arg1 = lVar.f4193a;
                    obtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", lVar.a());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", lVar.f4196d);
                    obtain.setData(bundle);
                    try {
                        Ae.d dVar = kVar2.f4189c;
                        Messenger messenger2 = (Messenger) dVar.f803a;
                        if (messenger2 != null) {
                            messenger2.send(obtain);
                        } else {
                            zzd zzdVar = (zzd) dVar.f804b;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            Messenger messenger3 = zzdVar.f28681a;
                            messenger3.getClass();
                            messenger3.send(obtain);
                        }
                    } catch (RemoteException e10) {
                        kVar2.a(e10.getMessage());
                    }
                } finally {
                }
            }
        }
    }
}
