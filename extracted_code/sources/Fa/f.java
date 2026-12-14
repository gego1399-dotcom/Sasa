package Fa;

import E6.v;
import android.content.Context;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class f {
    public static f u;

    /* renamed from: a, reason: collision with root package name */
    public final Context f5070a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f5071b;

    /* renamed from: c, reason: collision with root package name */
    public final Class f5072c;

    /* renamed from: d, reason: collision with root package name */
    public final Class f5073d;

    /* renamed from: e, reason: collision with root package name */
    public final Class f5074e;

    /* renamed from: f, reason: collision with root package name */
    public final Class f5075f;

    /* renamed from: g, reason: collision with root package name */
    public final Class f5076g;

    /* renamed from: h, reason: collision with root package name */
    public final Class f5077h;

    /* renamed from: i, reason: collision with root package name */
    public final Class f5078i;

    /* renamed from: j, reason: collision with root package name */
    public final Method f5079j;

    /* renamed from: k, reason: collision with root package name */
    public final Method f5080k;

    /* renamed from: l, reason: collision with root package name */
    public final Method f5081l;
    public final Method m;
    public final Method n;

    /* renamed from: o, reason: collision with root package name */
    public final Method f5082o;

    /* renamed from: p, reason: collision with root package name */
    public final Method f5083p;

    /* renamed from: q, reason: collision with root package name */
    public final j f5084q;

    /* renamed from: r, reason: collision with root package name */
    public final CopyOnWriteArraySet f5085r = new CopyOnWriteArraySet();

    /* renamed from: s, reason: collision with root package name */
    public static final v f5065s = new v(7);

    /* renamed from: t, reason: collision with root package name */
    public static final AtomicBoolean f5066t = new AtomicBoolean(false);

    /* renamed from: v, reason: collision with root package name */
    public static final AtomicBoolean f5067v = new AtomicBoolean(false);

    /* renamed from: w, reason: collision with root package name */
    public static final ConcurrentHashMap f5068w = new ConcurrentHashMap();

    /* renamed from: x, reason: collision with root package name */
    public static final ConcurrentHashMap f5069x = new ConcurrentHashMap();

    public f(Context context, Object obj, Class cls, Class cls2, Class cls3, Class cls4, Class cls5, Class cls6, Class cls7, Method method, Method method2, Method method3, Method method4, Method method5, Method method6, Method method7, j jVar) {
        this.f5070a = context;
        this.f5071b = obj;
        this.f5072c = cls;
        this.f5073d = cls2;
        this.f5074e = cls3;
        this.f5075f = cls4;
        this.f5076g = cls5;
        this.f5077h = cls6;
        this.f5078i = cls7;
        this.f5079j = method;
        this.f5080k = method2;
        this.f5081l = method3;
        this.m = method4;
        this.n = method5;
        this.f5082o = method6;
        this.f5083p = method7;
        this.f5084q = jVar;
    }

    public final void a(ArrayList arrayList, Runnable runnable) {
        Object I10;
        Object I11;
        Class cls = this.f5077h;
        Object newProxyInstance = Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new F4.c(this, runnable, 2));
        j jVar = this.f5084q;
        Class cls2 = jVar.f5098b;
        Object obj = null;
        Object I12 = Vb.c.I(jVar.f5097a, null, jVar.f5099c, new Object[0]);
        if (I12 != null && (I10 = Vb.c.I(cls2, I12, jVar.f5100d, "inapp")) != null && (I11 = Vb.c.I(cls2, I10, jVar.f5101e, arrayList)) != null) {
            obj = Vb.c.I(cls2, I11, jVar.f5102f, new Object[0]);
        }
        Vb.c.I(this.f5072c, this.f5071b, this.f5082o, obj, newProxyInstance);
    }
}
