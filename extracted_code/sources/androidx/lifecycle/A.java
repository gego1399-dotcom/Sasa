package androidx.lifecycle;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import kotlin.jvm.internal.Intrinsics;
import vi.C5066c;

/* loaded from: classes3.dex */
public abstract class A extends Service implements InterfaceC1349x {

    /* renamed from: a, reason: collision with root package name */
    public final C5066c f21652a = new C5066c(this);

    @Override // androidx.lifecycle.InterfaceC1349x
    public final r getLifecycle() {
        return (C1351z) this.f21652a.f56856b;
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        Intrinsics.d(intent, "intent");
        C5066c c5066c = this.f21652a;
        c5066c.getClass();
        c5066c.E(EnumC1342p.ON_START);
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        C5066c c5066c = this.f21652a;
        c5066c.getClass();
        c5066c.E(EnumC1342p.ON_CREATE);
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        C5066c c5066c = this.f21652a;
        c5066c.getClass();
        c5066c.E(EnumC1342p.ON_STOP);
        c5066c.E(EnumC1342p.ON_DESTROY);
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onStart(Intent intent, int i10) {
        C5066c c5066c = this.f21652a;
        c5066c.getClass();
        c5066c.E(EnumC1342p.ON_START);
        super.onStart(intent, i10);
    }
}
