package R6;

import L6.E;
import L6.u;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.fragment.app.I;
import androidx.fragment.app.N;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import y.C5263f;

/* loaded from: classes3.dex */
public final class l implements Handler.Callback {

    /* renamed from: e, reason: collision with root package name */
    public static final E f13766e = new E(23);

    /* renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.p f13767a;

    /* renamed from: b, reason: collision with root package name */
    public final C5263f f13768b = new C5263f(0);

    /* renamed from: c, reason: collision with root package name */
    public final f f13769c;

    /* renamed from: d, reason: collision with root package name */
    public final Y.i f13770d;

    public l() {
        Y.i iVar = new Y.i();
        iVar.f18534a = new HashMap();
        iVar.f18535b = f13766e;
        this.f13770d = iVar;
        this.f13769c = (u.f9780f && u.f9779e) ? new e() : new E(20);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void b(List list, C5263f c5263f) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            I i10 = (I) it.next();
            if (i10 != null && i10.getView() != null) {
                c5263f.put(i10.getView(), i10);
                b(i10.getChildFragmentManager().f21534c.f(), c5263f);
            }
        }
    }

    public final com.bumptech.glide.p c(Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        char[] cArr = Y6.m.f18683a;
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof N) {
                return d((N) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return c(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.f13767a == null) {
            synchronized (this) {
                try {
                    if (this.f13767a == null) {
                        this.f13767a = new com.bumptech.glide.p(com.bumptech.glide.b.a(context.getApplicationContext()), new E(18), new E(21), context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return this.f13767a;
    }

    public final com.bumptech.glide.p d(N n) {
        char[] cArr = Y6.m.f18683a;
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return c(n.getApplicationContext());
        }
        if (n.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
        this.f13769c.d(n);
        Activity a2 = a(n);
        return this.f13770d.M0(n, com.bumptech.glide.b.a(n.getApplicationContext()), n.getLifecycle(), n.getSupportFragmentManager(), a2 == null || !a2.isFinishing());
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        return false;
    }
}
