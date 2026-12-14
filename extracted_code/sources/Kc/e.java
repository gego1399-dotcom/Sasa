package kc;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import h1.AbstractC3533l;
import java.util.concurrent.ConcurrentLinkedQueue;
import jc.l;
import lc.i;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static Context f50646a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile f f50647b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f50648c = new ConcurrentLinkedQueue();

    public static f a(Context context, int i10) {
        Preconditions.checkNotNull(context);
        "preferredRenderer: ".concat(AbstractC3533l.C(i10));
        if (f50647b == null) {
            int isGooglePlayServicesAvailable = GooglePlayServicesUtil.isGooglePlayServicesAvailable(context, 13400000);
            if (isGooglePlayServicesAvailable != 0) {
                throw new com.google.android.gms.common.b(isGooglePlayServicesAvailable);
            }
            f50647b = c(context, i10);
            try {
                int f6 = f50647b.f();
                String packageName = context.getPackageName();
                if (f6 == 2 && !packageName.equals("com.google.android.apps.photos")) {
                    try {
                        f50647b.P0(ObjectWrapper.wrap(b(context, i10)));
                    } catch (RemoteException e10) {
                        throw new i(e10);
                    } catch (UnsatisfiedLinkError unused) {
                        Log.w("e", "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                        f50646a = null;
                        f50647b = c(context, 1);
                    }
                }
                try {
                    f50647b.O0(ObjectWrapper.wrap(b(context, i10).getResources()));
                    while (true) {
                        ConcurrentLinkedQueue concurrentLinkedQueue = f50648c;
                        if (concurrentLinkedQueue.isEmpty()) {
                            break;
                        }
                        try {
                            l lVar = (l) Preconditions.checkNotNull((l) concurrentLinkedQueue.poll());
                            f fVar = f50647b;
                            lVar.getClass();
                            fVar.N0(ObjectWrapper.wrap(lVar.f50033a), lVar.f50034b);
                        } catch (RemoteException e11) {
                            throw new i(e11);
                        }
                    }
                } catch (RemoteException e12) {
                    throw new i(e12);
                }
            } catch (RemoteException e13) {
                throw new i(e13);
            }
        }
        return f50647b;
    }

    public static Context b(Context context, int i10) {
        Context remoteContext;
        Context context2 = f50646a;
        if (context2 != null) {
            return context2;
        }
        String str = i10 == 1 ? "com.google.android.gms.maps_legacy_dynamite" : "com.google.android.gms.maps_core_dynamite";
        try {
            remoteContext = DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, str).getModuleContext();
        } catch (Exception e10) {
            if (str.equals("com.google.android.gms.maps_dynamite")) {
                Log.e("e", "Failed to load maps module, use pre-Chimera", e10);
                remoteContext = GooglePlayServicesUtil.getRemoteContext(context);
            } else {
                try {
                    remoteContext = DynamiteModule.load(context, DynamiteModule.PREFER_REMOTE, "com.google.android.gms.maps_dynamite").getModuleContext();
                } catch (Exception e11) {
                    Log.e("e", "Failed to load maps module, use pre-Chimera", e11);
                    remoteContext = GooglePlayServicesUtil.getRemoteContext(context);
                }
            }
        }
        f50646a = remoteContext;
        if (remoteContext != null) {
            return remoteContext;
        }
        throw new RuntimeException("Unable to load maps module, maps container context is null");
    }

    public static f c(Context context, int i10) {
        try {
            Class<?> loadClass = ((ClassLoader) Preconditions.checkNotNull(b(context, i10).getClassLoader())).loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        throw new RuntimeException("Unable to load maps module, IBinder for com.google.android.gms.maps.internal.CreatorImpl is null");
                    }
                    IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                    return queryLocalInterface instanceof f ? (f) queryLocalInterface : new f(iBinder);
                } catch (InstantiationException e10) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()), e10);
                }
            } catch (IllegalAccessException e11) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()), e11);
            }
        } catch (ClassNotFoundException e12) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e12);
        }
    }
}
