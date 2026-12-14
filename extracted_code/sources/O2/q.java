package o2;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.internal.auth.AbstractC2083t;

/* loaded from: classes.dex */
public final class q implements ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public v1.i f53377a;

    /* renamed from: b, reason: collision with root package name */
    public r f53378b;

    /* renamed from: c, reason: collision with root package name */
    public final Mg.p f53379c;

    public q(Mg.p pVar, v1.i iVar) {
        this.f53379c = pVar;
        this.f53377a = iVar;
    }

    public final void a(Exception exc) {
        if (this.f53378b != null) {
            Log.e("JavaScriptSandbox", "Sandbox has died", exc);
            this.f53378b.e();
        } else {
            this.f53379c.unbindService(this);
            r.f53380j.set(true);
        }
        v1.i iVar = this.f53377a;
        if (iVar != null) {
            iVar.b(exc);
        }
        this.f53377a = null;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        a(new RuntimeException("JavaScriptSandbox internal error: onBindingDied()"));
    }

    @Override // android.content.ServiceConnection
    public final void onNullBinding(ComponentName componentName) {
        a(new RuntimeException("JavaScriptSandbox internal error: onNullBinding()"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [Xl.j] */
    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        Xl.h hVar;
        if (this.f53377a == null) {
            return;
        }
        int i10 = Xl.i.f18510a;
        if (iBinder == null) {
            hVar = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(Xl.j.f18511h);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof Xl.j)) {
                Xl.h hVar2 = new Xl.h();
                hVar2.f18509a = iBinder;
                hVar = hVar2;
            } else {
                hVar = (Xl.j) queryLocalInterface;
            }
        }
        try {
            r rVar = new r(this.f53379c, this, hVar);
            this.f53378b = rVar;
            this.f53377a.a(rVar);
            this.f53377a = null;
        } catch (DeadObjectException e10) {
            a(e10);
        } catch (RemoteException e11) {
            e = e11;
            a(e);
            throw AbstractC2083t.r(e);
        } catch (RuntimeException e12) {
            e = e12;
            a(e);
            throw AbstractC2083t.r(e);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        a(new RuntimeException("JavaScriptSandbox internal error: onServiceDisconnected()"));
    }
}
