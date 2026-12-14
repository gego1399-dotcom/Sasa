package v4;

import A2.k;
import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import com.talabat.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* renamed from: v4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5019a {

    /* renamed from: d, reason: collision with root package name */
    public static volatile C5019a f56622d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f56623e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Context f56626c;

    /* renamed from: b, reason: collision with root package name */
    public final HashSet f56625b = new HashSet();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f56624a = new HashMap();

    public C5019a(Context context) {
        this.f56626c = context.getApplicationContext();
    }

    public static C5019a c(Context context) {
        if (f56622d == null) {
            synchronized (f56623e) {
                try {
                    if (f56622d == null) {
                        f56622d = new C5019a(context);
                    }
                } finally {
                }
            }
        }
        return f56622d;
    }

    public final void a(Bundle bundle) {
        HashSet hashSet;
        String string = this.f56626c.getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                Iterator<String> it = bundle.keySet().iterator();
                while (true) {
                    boolean hasNext = it.hasNext();
                    hashSet = this.f56625b;
                    if (!hasNext) {
                        break;
                    }
                    String next = it.next();
                    if (string.equals(bundle.getString(next, null))) {
                        Class<?> cls = Class.forName(next);
                        if (InterfaceC5020b.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    b((Class) it2.next(), hashSet2);
                }
            } catch (ClassNotFoundException e10) {
                throw new c(e10);
            }
        }
    }

    public final Object b(Class cls, HashSet hashSet) {
        Object obj;
        HashMap hashMap = this.f56624a;
        if (k.H()) {
            try {
                Trace.beginSection(k.c0(cls.getSimpleName()));
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (hashMap.containsKey(cls)) {
            obj = hashMap.get(cls);
        } else {
            hashSet.add(cls);
            try {
                InterfaceC5020b interfaceC5020b = (InterfaceC5020b) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> dependencies = interfaceC5020b.dependencies();
                if (!dependencies.isEmpty()) {
                    for (Class cls2 : dependencies) {
                        if (!hashMap.containsKey(cls2)) {
                            b(cls2, hashSet);
                        }
                    }
                }
                obj = interfaceC5020b.create(this.f56626c);
                hashSet.remove(cls);
                hashMap.put(cls, obj);
            } catch (Throwable th3) {
                throw new c(th3);
            }
        }
        Trace.endSection();
        return obj;
    }
}
