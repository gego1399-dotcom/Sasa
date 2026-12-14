package com.bumptech.glide;

import L6.E;
import android.R;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.I;
import androidx.fragment.app.N;
import androidx.fragment.app.k0;
import ci.y0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import y.C5263f;

/* loaded from: classes3.dex */
public final class b implements ComponentCallbacks2 {

    /* renamed from: h, reason: collision with root package name */
    public static volatile b f25476h;

    /* renamed from: i, reason: collision with root package name */
    public static volatile boolean f25477i;

    /* renamed from: a, reason: collision with root package name */
    public final F6.a f25478a;

    /* renamed from: b, reason: collision with root package name */
    public final G6.f f25479b;

    /* renamed from: c, reason: collision with root package name */
    public final e f25480c;

    /* renamed from: d, reason: collision with root package name */
    public final F6.f f25481d;

    /* renamed from: e, reason: collision with root package name */
    public final R6.l f25482e;

    /* renamed from: f, reason: collision with root package name */
    public final E f25483f;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f25484g = new ArrayList();

    public b(Context context, E6.o oVar, G6.f fVar, F6.a aVar, F6.f fVar2, R6.l lVar, E e10, y0 y0Var, C5263f c5263f, List list, ArrayList arrayList, io.sentry.config.a aVar2, Mf.a aVar3) {
        this.f25478a = aVar;
        this.f25481d = fVar2;
        this.f25479b = fVar;
        this.f25482e = lVar;
        this.f25483f = e10;
        this.f25480c = new e(context, fVar2, new R6.p(this, arrayList, aVar2), new V2.f(2), y0Var, c5263f, list, oVar, aVar3);
    }

    public static b a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f25476h == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (NoSuchMethodException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            } catch (InvocationTargetException e13) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e13);
            }
            synchronized (b.class) {
                if (f25476h == null) {
                    if (f25477i) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f25477i = true;
                    try {
                        b(context, generatedAppGlideModule);
                        f25477i = false;
                    } catch (Throwable th2) {
                        f25477i = false;
                        throw th2;
                    }
                }
            }
        }
        return f25476h;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(android.content.Context r27, com.bumptech.glide.GeneratedAppGlideModule r28) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.b.b(android.content.Context, com.bumptech.glide.GeneratedAppGlideModule):void");
    }

    public static p c(Context context) {
        Y6.g.c(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).f25482e.c(context);
    }

    public static p d(View view) {
        Context context = view.getContext();
        Y6.g.c(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        R6.l lVar = a(context).f25482e;
        lVar.getClass();
        char[] cArr = Y6.m.f18683a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return lVar.c(view.getContext().getApplicationContext());
        }
        Y6.g.c(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity a2 = R6.l.a(view.getContext());
        if (a2 != null && (a2 instanceof N)) {
            N n = (N) a2;
            C5263f c5263f = lVar.f13768b;
            c5263f.clear();
            R6.l.b(n.getSupportFragmentManager().f21534c.f(), c5263f);
            View findViewById = n.findViewById(R.id.content);
            I i10 = null;
            while (!view.equals(findViewById) && (i10 = (I) c5263f.get(view)) == null && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
            }
            c5263f.clear();
            if (i10 == null) {
                return lVar.d(n);
            }
            Y6.g.c(i10.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
            if (!(Looper.myLooper() == Looper.getMainLooper())) {
                return lVar.c(i10.getContext().getApplicationContext());
            }
            if (i10.getActivity() != null) {
                lVar.f13769c.d(i10.getActivity());
            }
            k0 childFragmentManager = i10.getChildFragmentManager();
            Context context2 = i10.getContext();
            return lVar.f13770d.M0(context2, a(context2.getApplicationContext()), i10.getLifecycle(), childFragmentManager, i10.isVisible());
        }
        return lVar.c(view.getContext().getApplicationContext());
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        Y6.m.a();
        this.f25479b.k(0L);
        this.f25478a.i();
        F6.f fVar = this.f25481d;
        synchronized (fVar) {
            fVar.n(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i10) {
        long j10;
        Y6.m.a();
        synchronized (this.f25484g) {
            try {
                Iterator it = this.f25484g.iterator();
                while (it.hasNext()) {
                    ((p) it.next()).getClass();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        G6.f fVar = this.f25479b;
        fVar.getClass();
        if (i10 >= 40) {
            fVar.k(0L);
        } else if (i10 >= 20 || i10 == 15) {
            synchronized (fVar) {
                j10 = fVar.f1083a;
            }
            fVar.k(j10 / 2);
        }
        this.f25478a.b(i10);
        F6.f fVar2 = this.f25481d;
        synchronized (fVar2) {
            if (i10 >= 40) {
                synchronized (fVar2) {
                    fVar2.n(0);
                }
            } else if (i10 >= 20 || i10 == 15) {
                fVar2.n(fVar2.f4974a / 2);
            }
        }
    }
}
