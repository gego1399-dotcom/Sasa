package Mg;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import dl.C3067t;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class o implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f10299a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ServiceConnection f10300b;

    public o(p pVar, ServiceConnection serviceConnection) {
        this.f10299a = pVar;
        this.f10300b = serviceConnection;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        ServiceConnection serviceConnection = this.f10300b;
        p pVar = this.f10299a;
        pVar.getClass();
        try {
            serviceConnection.onBindingDied(componentName);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            Log.w("SafeJsSandboxProvider", "JavaScriptSandbox service callback threw; Open Measurement will fall back to WebView", e10);
            ((C3067t) pVar.f10301a).U(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        try {
            this.f10300b.onNullBinding(componentName);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            Log.w("SafeJsSandboxProvider", "JavaScriptSandbox service callback threw; Open Measurement will fall back to WebView", e10);
            ((C3067t) this.f10299a.f10301a).U(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        ServiceConnection serviceConnection = this.f10300b;
        p pVar = this.f10299a;
        pVar.getClass();
        try {
            serviceConnection.onServiceConnected(componentName, iBinder);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            Log.w("SafeJsSandboxProvider", "JavaScriptSandbox service callback threw; Open Measurement will fall back to WebView", e10);
            ((C3067t) pVar.f10301a).U(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        ServiceConnection serviceConnection = this.f10300b;
        p pVar = this.f10299a;
        pVar.getClass();
        try {
            serviceConnection.onServiceDisconnected(componentName);
            Unit unit = Unit.INSTANCE;
        } catch (Exception e10) {
            Log.w("SafeJsSandboxProvider", "JavaScriptSandbox service callback threw; Open Measurement will fall back to WebView", e10);
            ((C3067t) pVar.f10301a).U(null);
        }
    }
}
