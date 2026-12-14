package l;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import p.AbstractC4544b;
import p.InterfaceC4543a;
import y.C5258a;
import y.C5264g;

/* renamed from: l.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4109p {

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorC4108o f51118a = new ExecutorC4108o(new Af.a(7));

    /* renamed from: b, reason: collision with root package name */
    public static final int f51119b = -100;

    /* renamed from: c, reason: collision with root package name */
    public static N1.e f51120c = null;

    /* renamed from: d, reason: collision with root package name */
    public static N1.e f51121d = null;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f51122e = null;

    /* renamed from: f, reason: collision with root package name */
    public static boolean f51123f = false;

    /* renamed from: g, reason: collision with root package name */
    public static final C5264g f51124g = new C5264g(0);

    /* renamed from: h, reason: collision with root package name */
    public static final Object f51125h = new Object();

    /* renamed from: i, reason: collision with root package name */
    public static final Object f51126i = new Object();

    public static boolean d(Context context) {
        if (f51122e == null) {
            try {
                int i10 = AbstractServiceC4088G.f51021a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AbstractServiceC4088G.class), AbstractC4087F.a() | 128).metaData;
                if (bundle != null) {
                    f51122e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                f51122e = Boolean.FALSE;
            }
        }
        return f51122e.booleanValue();
    }

    public static void g(LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A) {
        synchronized (f51125h) {
            try {
                C5264g c5264g = f51124g;
                c5264g.getClass();
                C5258a c5258a = new C5258a(c5264g);
                while (c5258a.hasNext()) {
                    AbstractC4109p abstractC4109p = (AbstractC4109p) ((WeakReference) c5258a.next()).get();
                    if (abstractC4109p == layoutInflaterFactory2C4082A || abstractC4109p == null) {
                        c5258a.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void c();

    public abstract void e();

    public abstract void f();

    public abstract boolean h(int i10);

    public abstract void i(int i10);

    public abstract void j(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void l(CharSequence charSequence);

    public abstract AbstractC4544b m(InterfaceC4543a interfaceC4543a);
}
