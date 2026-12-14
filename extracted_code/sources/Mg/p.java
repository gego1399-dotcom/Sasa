package Mg;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.util.Log;
import dl.C3067t;
import dl.InterfaceC3065s;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class p extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC3065s f10301a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f10302b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, C3067t sandboxDeferred) {
        super(context);
        Intrinsics.d(sandboxDeferred, "sandboxDeferred");
        this.f10301a = sandboxDeferred;
        this.f10302b = new ConcurrentHashMap();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final boolean bindService(Intent service, ServiceConnection conn, int i10) {
        boolean z5;
        Intrinsics.d(service, "service");
        Intrinsics.d(conn, "conn");
        o oVar = new o(this, conn);
        ConcurrentHashMap concurrentHashMap = this.f10302b;
        concurrentHashMap.put(conn, oVar);
        try {
            z5 = super.bindService(service, oVar, i10);
        } catch (Exception e10) {
            Log.w("SafeJsSandboxProvider", "JavaScriptSandbox service bind failed; Open Measurement will fall back to WebView", e10);
            ((C3067t) this.f10301a).U(null);
            z5 = false;
        }
        if (!z5) {
            concurrentHashMap.remove(conn);
        }
        return z5;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unbindService(ServiceConnection conn) {
        Intrinsics.d(conn, "conn");
        ServiceConnection serviceConnection = (ServiceConnection) this.f10302b.remove(conn);
        if (serviceConnection != null) {
            conn = serviceConnection;
        }
        try {
            super.unbindService(conn);
        } catch (Exception e10) {
            Log.w("SafeJsSandboxProvider", "JavaScriptSandbox service unbind failed", e10);
        }
    }
}
