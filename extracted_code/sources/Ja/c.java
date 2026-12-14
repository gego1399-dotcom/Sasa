package Ja;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final CountDownLatch f8437a = new CountDownLatch(1);

    /* renamed from: b, reason: collision with root package name */
    public IBinder f8438b;

    public final IBinder a() {
        this.f8437a.await(5L, TimeUnit.SECONDS);
        return this.f8438b;
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName name) {
        Intrinsics.d(name, "name");
        this.f8437a.countDown();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName name, IBinder serviceBinder) {
        Intrinsics.d(name, "name");
        Intrinsics.d(serviceBinder, "serviceBinder");
        this.f8438b = serviceBinder;
        this.f8437a.countDown();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName name) {
        Intrinsics.d(name, "name");
    }
}
