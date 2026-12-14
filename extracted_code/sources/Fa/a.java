package Fa;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import ya.o;

/* loaded from: classes3.dex */
public final class a implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5055a;

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder service) {
        switch (this.f5055a) {
            case 0:
                Intrinsics.d(name, "name");
                Intrinsics.d(service, "service");
                AtomicBoolean atomicBoolean = d.f5057a;
                HashMap hashMap = g.f5086a;
                d.f5063g = g.h(o.a(), "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{service});
                break;
            default:
                Intrinsics.d(name, "className");
                Intrinsics.d(service, "service");
                break;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        String str;
        switch (this.f5055a) {
            case 0:
                str = "name";
                break;
            default:
                str = "className";
                break;
        }
        Intrinsics.d(componentName, str);
    }
}
