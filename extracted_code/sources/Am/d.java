package Am;

import Cm.e;
import Cm.g;
import Cm.h;
import Cm.i;
import Cm.j;
import Cm.k;
import Cm.l;
import g0.AbstractC3328c;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes4.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static volatile int f955a;

    /* renamed from: b, reason: collision with root package name */
    public static final j f956b = new j();

    /* renamed from: c, reason: collision with root package name */
    public static final e f957c = new e();

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f958d;

    /* renamed from: e, reason: collision with root package name */
    public static volatile Dm.b f959e;

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f960f;

    static {
        String str;
        try {
            str = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            str = null;
        }
        f958d = str == null ? false : str.equalsIgnoreCase("true");
        f960f = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = d.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        Dm.b bVar = null;
        if (property != null && !property.isEmpty()) {
            try {
                g.d("Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property");
                bVar = (Dm.b) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e10) {
                g.b("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e10);
            } catch (ClassNotFoundException e11) {
                e = e11;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e12) {
                e = e12;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e13) {
                e = e13;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e14) {
                e = e14;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e15) {
                e = e15;
                g.b("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (bVar != null) {
            arrayList.add(bVar);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(Dm.b.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: Am.c
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(Dm.b.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((Dm.b) it.next());
            } catch (ServiceConfigurationError e16) {
                g.a("A service provider failed to instantiate:\n" + e16.getMessage());
            }
        }
        return arrayList;
    }

    public static b b(Class cls) {
        int i10;
        b c2 = c(cls.getName());
        if (f958d) {
            k kVar = l.f2802a;
            Class cls2 = null;
            if (kVar == null) {
                if (l.f2803b) {
                    kVar = null;
                } else {
                    try {
                        kVar = new k();
                    } catch (SecurityException unused) {
                        kVar = null;
                    }
                    l.f2802a = kVar;
                    l.f2803b = true;
                }
            }
            if (kVar != null) {
                Class[] classContext = kVar.getClassContext();
                String name = l.class.getName();
                int i11 = 0;
                while (i11 < classContext.length && !name.equals(classContext[i11].getName())) {
                    i11++;
                }
                if (i11 >= classContext.length || (i10 = i11 + 2) >= classContext.length) {
                    throw new IllegalStateException("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
                }
                cls2 = classContext[i10];
            }
            if (cls2 != null && !cls2.isAssignableFrom(cls)) {
                g.e("Detected logger name mismatch. Given name: \"" + c2.getName() + "\"; computed name: \"" + cls2.getName() + "\".");
                g.e("See https://www.slf4j.org/codes.html#loggerNameMismatch for an explanation");
            }
        }
        return c2;
    }

    public static b c(String str) {
        return d().a().a(str);
    }

    public static Dm.b d() {
        if (f955a == 0) {
            synchronized (d.class) {
                try {
                    if (f955a == 0) {
                        f955a = 1;
                        e();
                    }
                } finally {
                }
            }
        }
        int i10 = f955a;
        if (i10 == 1) {
            return f956b;
        }
        if (i10 == 2) {
            throw new IllegalStateException("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
        }
        if (i10 == 3) {
            return f959e;
        }
        if (i10 == 4) {
            return f957c;
        }
        throw new IllegalStateException("Unreachable code");
    }

    public static final void e() {
        try {
            ArrayList a2 = a();
            i(a2);
            if (a2.isEmpty()) {
                f955a = 4;
                g.e("No SLF4J providers were found.");
                g.e("Defaulting to no-operation (NOP) logger implementation");
                g.e("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = d.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e10) {
                    g.b("Error getting resources from path", e10);
                }
                h(linkedHashSet);
            } else {
                f959e = (Dm.b) a2.get(0);
                Dm.a c2 = f959e.c();
                if (c2 != null) {
                    Ol.d.f11572a = c2;
                }
                f959e.getClass();
                f955a = 3;
                g(a2);
            }
            f();
            if (f955a == 3) {
                try {
                    String b7 = f959e.b();
                    boolean z5 = false;
                    for (String str : f960f) {
                        if (b7.startsWith(str)) {
                            z5 = true;
                        }
                    }
                    if (z5) {
                        return;
                    }
                    g.e("The requested version " + b7 + " by your slf4j provider is not compatible with " + Arrays.asList(f960f).toString());
                    g.e("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                } catch (Throwable th2) {
                    g.b("Unexpected problem occurred during version sanity check", th2);
                }
            }
        } catch (Exception e11) {
            f955a = 2;
            g.b("Failed to instantiate SLF4J LoggerFactory", e11);
            throw new IllegalStateException("Unexpected initialization failure", e11);
        }
    }

    public static void f() {
        j jVar = f956b;
        synchronized (jVar) {
            try {
                jVar.f2800a.f2797a = true;
                i iVar = jVar.f2800a;
                iVar.getClass();
                Iterator it = new ArrayList(iVar.f2798b.values()).iterator();
                while (it.hasNext()) {
                    h hVar = (h) it.next();
                    hVar.f2791b = c(hVar.f2790a);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = f956b.f2800a.f2799c;
        int size = linkedBlockingQueue.size();
        ArrayList arrayList = new ArrayList(128);
        int i10 = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Bm.b bVar = (Bm.b) it2.next();
                if (bVar != null) {
                    h hVar2 = bVar.f2193b;
                    String str = hVar2.f2790a;
                    if (hVar2.f2791b == null) {
                        throw new IllegalStateException("Delegate logger cannot be null at this state.");
                    }
                    if (!(hVar2.f2791b instanceof Cm.c)) {
                        if (!hVar2.u()) {
                            g.e(str);
                        } else if (hVar2.s(bVar.f2192a) && hVar2.u()) {
                            try {
                                hVar2.f2793d.invoke(hVar2.f2791b, bVar);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i11 = i10 + 1;
                if (i10 == 0) {
                    if (bVar.f2193b.u()) {
                        g.e("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        g.e("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        g.e("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(bVar.f2193b.f2791b instanceof Cm.c)) {
                        g.e("The following set of substitute loggers may have been accessed");
                        g.e("during the initialization phase. Logging calls during this");
                        g.e("phase were not honored. However, subsequent logging calls to these");
                        g.e("loggers will work as normally expected.");
                        g.e("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i10 = i11;
            }
            arrayList.clear();
        }
        i iVar2 = f956b.f2800a;
        iVar2.f2798b.clear();
        iVar2.f2799c.clear();
    }

    public static void g(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No providers were found which is impossible after successful initialization.");
        }
        if (arrayList.size() > 1) {
            g.d("Actual provider is of type [" + arrayList.get(0) + "]");
            return;
        }
        String str = "Connected with provider of type [" + ((Dm.b) arrayList.get(0)).getClass().getName() + "]";
        int i10 = g.f2788a;
        if (AbstractC3328c.d(1) >= AbstractC3328c.d(g.f2789b)) {
            g.c().println("SLF4J(D): " + str);
        }
    }

    public static void h(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        g.e("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            g.e("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        g.e("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void i(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            g.e("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                g.e("Found provider [" + ((Dm.b) it.next()) + "]");
            }
            g.e("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
