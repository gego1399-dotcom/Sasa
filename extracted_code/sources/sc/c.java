package sc;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.tagmanager.ModuleDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static volatile DynamiteModule f54864a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile q f54865b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f54866c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f54867d = new HashMap();

    public static Object a(String str, Class cls) {
        try {
            Class<?> cls2 = Class.forName(str);
            for (Class<?> cls3 : cls2.getInterfaces()) {
                if (cls3.equals(cls)) {
                    try {
                        try {
                            return cls2.getConstructor(null).newInstance(null);
                        } catch (SecurityException unused) {
                            Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" doesn't have an accessible no-arg constructor"));
                            return null;
                        } catch (InvocationTargetException unused2) {
                            Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" construction threw an exception."));
                            return null;
                        }
                    } catch (IllegalAccessException unused3) {
                        Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" doesn't have an accessible no-arg constructor"));
                        return null;
                    } catch (InstantiationException unused4) {
                        Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" is an abstract class."));
                        return null;
                    } catch (NoSuchMethodException unused5) {
                        Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" doesn't have a valid no-arg constructor"));
                        return null;
                    }
                }
            }
            String canonicalName = cls.getCanonicalName();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 30 + String.valueOf(canonicalName).length());
            sb2.append(str);
            sb2.append(" doesn't implement ");
            sb2.append(canonicalName);
            sb2.append(" interface.");
            Log.e("GoogleTagManagerAPI", sb2.toString());
            return null;
        } catch (ClassNotFoundException unused6) {
            Log.e("GoogleTagManagerAPI", String.valueOf(str).concat(" can't be found in the application."));
        }
    }

    public static q b(Context context) {
        q qVar;
        q qVar2 = f54865b;
        if (qVar2 != null) {
            return qVar2;
        }
        synchronized (c.class) {
            qVar = f54865b;
            if (qVar == null) {
                try {
                    qVar = r.asInterface(c(context).instantiate("com.google.android.gms.tagmanager.TagManagerApiImpl"));
                    f54865b = qVar;
                } catch (DynamiteModule.LoadingException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return qVar;
    }

    public static DynamiteModule c(Context context) {
        DynamiteModule dynamiteModule;
        DynamiteModule dynamiteModule2 = f54864a;
        if (dynamiteModule2 != null) {
            return dynamiteModule2;
        }
        synchronized (c.class) {
            try {
                dynamiteModule = f54864a;
                if (f54864a == null) {
                    dynamiteModule = DynamiteModule.load(context, DynamiteModule.PREFER_HIGHEST_OR_REMOTE_VERSION, ModuleDescriptor.MODULE_ID);
                    f54864a = dynamiteModule;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dynamiteModule;
    }
}
