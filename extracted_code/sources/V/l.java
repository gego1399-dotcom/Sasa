package v;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import b.AbstractBinderC1424d;
import b.C1423c;
import b.InterfaceC1425e;

/* loaded from: classes3.dex */
public abstract class l implements ServiceConnection {
    private Context mApplicationContext;

    public Context getApplicationContext() {
        return this.mApplicationContext;
    }

    public abstract void onCustomTabsServiceConnected(ComponentName componentName, h hVar);

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        InterfaceC1425e interfaceC1425e;
        if (this.mApplicationContext == null) {
            throw new IllegalStateException("Custom Tabs Service connected before an applicationcontext has been provided.");
        }
        int i10 = AbstractBinderC1424d.f22616a;
        if (iBinder == null) {
            interfaceC1425e = null;
        } else {
            IInterface queryLocalInterface = iBinder.queryLocalInterface(InterfaceC1425e.m);
            if (queryLocalInterface == null || !(queryLocalInterface instanceof InterfaceC1425e)) {
                C1423c c1423c = new C1423c();
                c1423c.f22615a = iBinder;
                interfaceC1425e = c1423c;
            } else {
                interfaceC1425e = (InterfaceC1425e) queryLocalInterface;
            }
        }
        onCustomTabsServiceConnected(componentName, new k(interfaceC1425e, componentName));
    }

    public void setApplicationContext(Context context) {
        this.mApplicationContext = context;
    }
}
