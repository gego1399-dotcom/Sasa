package E1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import c.AbstractBinderC1546b;
import c.C1545a;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* loaded from: classes3.dex */
public final class W implements Handler.Callback, ServiceConnection {

    /* renamed from: a, reason: collision with root package name */
    public final Context f3665a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f3666b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f3667c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public Set f3668d = new HashSet();

    public W(Context context) {
        this.f3665a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.f3666b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(V v10) {
        boolean z5;
        ArrayDeque arrayDeque = v10.f3663d;
        ComponentName componentName = v10.f3660a;
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
            arrayDeque.size();
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        if (v10.f3661b) {
            z5 = true;
        } else {
            Intent component = new Intent(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL).setComponent(componentName);
            Context context = this.f3665a;
            boolean bindService = context.bindService(component, this, 33);
            v10.f3661b = bindService;
            if (bindService) {
                v10.f3664e = 0;
            } else {
                Log.w("NotifManCompat", "Unable to bind to listener " + componentName);
                context.unbindService(this);
            }
            z5 = v10.f3661b;
        }
        if (!z5 || v10.f3662c == null) {
            b(v10);
            return;
        }
        while (true) {
            X x10 = (X) arrayDeque.peek();
            if (x10 == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    x10.toString();
                }
                ((T) x10).a(v10.f3662c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException e10) {
                Log.w("NotifManCompat", "RemoteException communicating with " + componentName, e10);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(v10);
    }

    public final void b(V v10) {
        ComponentName componentName = v10.f3660a;
        ArrayDeque arrayDeque = v10.f3663d;
        Handler handler = this.f3666b;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i10 = v10.f3664e + 1;
        v10.f3664e = i10;
        if (i10 <= 6) {
            Log.isLoggable("NotifManCompat", 3);
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << r4) * 1000);
            return;
        }
        Log.w("NotifManCompat", "Giving up on delivering " + arrayDeque.size() + " tasks to " + componentName + " after " + v10.f3664e + " retries");
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        c.c cVar = null;
        Context context = this.f3665a;
        HashMap hashMap = this.f3667c;
        if (i10 == 0) {
            X x10 = (X) message.obj;
            Set<String> enabledListenerPackages = NotificationManagerCompat.getEnabledListenerPackages(context);
            if (!enabledListenerPackages.equals(this.f3668d)) {
                this.f3668d = enabledListenerPackages;
                List<ResolveInfo> queryIntentServices = context.getPackageManager().queryIntentServices(new Intent().setAction(NotificationManagerCompat.ACTION_BIND_SIDE_CHANNEL), 0);
                HashSet hashSet = new HashSet();
                for (ResolveInfo resolveInfo : queryIntentServices) {
                    if (enabledListenerPackages.contains(resolveInfo.serviceInfo.packageName)) {
                        ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                        ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                        if (resolveInfo.serviceInfo.permission != null) {
                            Log.w("NotifManCompat", "Permission present on component " + componentName + ", not adding listener record.");
                        } else {
                            hashSet.add(componentName);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ComponentName componentName2 = (ComponentName) it.next();
                    if (!hashMap.containsKey(componentName2)) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(componentName2);
                        }
                        hashMap.put(componentName2, new V(componentName2));
                    }
                }
                Iterator it2 = hashMap.entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    if (!hashSet.contains(entry.getKey())) {
                        if (Log.isLoggable("NotifManCompat", 3)) {
                            Objects.toString(entry.getKey());
                        }
                        V v10 = (V) entry.getValue();
                        if (v10.f3661b) {
                            context.unbindService(this);
                            v10.f3661b = false;
                        }
                        v10.f3662c = null;
                        it2.remove();
                    }
                }
            }
            for (V v11 : hashMap.values()) {
                v11.f3663d.add(x10);
                a(v11);
            }
        } else if (i10 == 1) {
            U u = (U) message.obj;
            ComponentName componentName3 = u.f3658a;
            IBinder iBinder = u.f3659b;
            V v12 = (V) hashMap.get(componentName3);
            if (v12 != null) {
                int i11 = AbstractBinderC1546b.f23250a;
                if (iBinder != null) {
                    IInterface queryLocalInterface = iBinder.queryLocalInterface(c.c.f23251o);
                    if (queryLocalInterface == null || !(queryLocalInterface instanceof c.c)) {
                        C1545a c1545a = new C1545a();
                        c1545a.f23249a = iBinder;
                        cVar = c1545a;
                    } else {
                        cVar = (c.c) queryLocalInterface;
                    }
                }
                v12.f3662c = cVar;
                v12.f3664e = 0;
                a(v12);
                return true;
            }
        } else if (i10 == 2) {
            V v13 = (V) hashMap.get((ComponentName) message.obj);
            if (v13 != null) {
                if (v13.f3661b) {
                    context.unbindService(this);
                    v13.f3661b = false;
                }
                v13.f3662c = null;
                return true;
            }
        } else {
            if (i10 != 3) {
                return false;
            }
            V v14 = (V) hashMap.get((ComponentName) message.obj);
            if (v14 != null) {
                a(v14);
                return true;
            }
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f3666b.obtainMessage(1, new U(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.f3666b.obtainMessage(2, componentName).sendToTarget();
    }
}
