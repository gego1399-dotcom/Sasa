package Ih;

import Bd.o;
import Rh.C0835a;
import Rh.C0836b;
import Rh.C0838d;
import Rh.C0840f;
import Rh.C0842h;
import Rh.C0843i;
import Rh.D;
import Rh.J;
import Rh.x;
import Rh.y;
import Rh.z;
import Sh.m;
import Sh.u;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.q;
import io.flutter.plugin.platform.r;
import java.util.HashMap;
import java.util.HashSet;
import ni.InterfaceC4434a;

/* loaded from: classes.dex */
public final class c implements InterfaceC4434a {

    /* renamed from: x, reason: collision with root package name */
    public static long f8086x = 1;

    /* renamed from: y, reason: collision with root package name */
    public static final HashMap f8087y = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final FlutterJNI f8088a;

    /* renamed from: b, reason: collision with root package name */
    public final io.flutter.embedding.engine.renderer.i f8089b;

    /* renamed from: c, reason: collision with root package name */
    public final Jh.b f8090c;

    /* renamed from: d, reason: collision with root package name */
    public final d f8091d;

    /* renamed from: e, reason: collision with root package name */
    public final Th.a f8092e;

    /* renamed from: f, reason: collision with root package name */
    public final o f8093f;

    /* renamed from: g, reason: collision with root package name */
    public final C0840f f8094g;

    /* renamed from: h, reason: collision with root package name */
    public final C0843i f8095h;

    /* renamed from: i, reason: collision with root package name */
    public final C3.c f8096i;

    /* renamed from: j, reason: collision with root package name */
    public final x f8097j;

    /* renamed from: k, reason: collision with root package name */
    public final Ae.d f8098k;

    /* renamed from: l, reason: collision with root package name */
    public final z f8099l;
    public final C3.c m;
    public final D n;

    /* renamed from: o, reason: collision with root package name */
    public final C3.c f8100o;

    /* renamed from: p, reason: collision with root package name */
    public final C0838d f8101p;

    /* renamed from: q, reason: collision with root package name */
    public final J f8102q;

    /* renamed from: r, reason: collision with root package name */
    public final r f8103r;

    /* renamed from: s, reason: collision with root package name */
    public final q f8104s;

    /* renamed from: t, reason: collision with root package name */
    public final J f8105t;

    /* renamed from: v, reason: collision with root package name */
    public final long f8106v;
    public final HashSet u = new HashSet();

    /* renamed from: w, reason: collision with root package name */
    public final a f8107w = new a(this);

    public c(Context context, FlutterJNI flutterJNI, r rVar, boolean z5, boolean z6) {
        AssetManager assets;
        long j10 = f8086x;
        f8086x = 1 + j10;
        this.f8106v = j10;
        f8087y.put(Long.valueOf(j10), this);
        try {
            assets = context.createPackageContext(context.getPackageName(), 0).getAssets();
        } catch (PackageManager.NameNotFoundException unused) {
            assets = context.getAssets();
        }
        o M8 = o.M();
        if (flutterJNI == null) {
            Object obj = M8.f1974c;
            flutterJNI = new FlutterJNI();
        }
        this.f8088a = flutterJNI;
        Jh.b bVar = new Jh.b(flutterJNI, assets, this.f8106v);
        this.f8090c = bVar;
        flutterJNI.setPlatformMessageHandler(bVar.f8500d);
        o.M().getClass();
        this.f8093f = new o(bVar, flutterJNI);
        new MethodChannel(bVar, "flutter/deferredcomponent", u.f15103b, null).b(new C0836b());
        o.M().getClass();
        new HashMap();
        this.f8094g = new C0840f(bVar);
        Ae.d dVar = new Ae.d(bVar, 25);
        C0843i c0843i = new C0843i();
        new MethodChannel(bVar, "flutter/mousecursor", u.f15103b, null).b(new C0842h(c0843i));
        this.f8095h = c0843i;
        this.f8096i = new C3.c(bVar, 24);
        new MethodChannel(bVar, "flutter/backgesture", u.f15103b, null).b(new C0835a());
        this.f8098k = new Ae.d(bVar, 26);
        PackageManager packageManager = context.getPackageManager();
        Ae.d dVar2 = new Ae.d();
        Rh.u uVar = new Rh.u(dVar2);
        dVar2.f803a = packageManager;
        new MethodChannel(bVar, "flutter/processtext", u.f15103b, null).b(uVar);
        this.f8097j = new x(bVar, z6);
        z zVar = new z();
        new MethodChannel(bVar, "flutter/scribe", m.f15102a, null).b(new y(zVar));
        this.f8099l = zVar;
        this.m = new C3.c(bVar, 25);
        D d7 = new D(bVar);
        this.n = d7;
        this.f8100o = new C3.c(bVar, 26);
        this.f8101p = new C0838d(bVar);
        this.f8102q = new J(bVar);
        Th.a aVar = new Th.a(context, dVar);
        this.f8092e = aVar;
        Mh.d dVar3 = (Mh.d) M8.f1973b;
        if (!flutterJNI.isAttached()) {
            dVar3.e(context.getApplicationContext());
            dVar3.a(context, null);
        }
        q qVar = new q();
        qVar.f47446a = rVar.f47461a;
        qVar.f47450e = flutterJNI;
        rVar.f47465e = flutterJNI;
        flutterJNI.addEngineLifecycleListener(this.f8107w);
        flutterJNI.setPlatformViewsController(rVar);
        flutterJNI.setPlatformViewsController2(qVar);
        flutterJNI.setLocalizationPlugin(aVar);
        M8.getClass();
        flutterJNI.setDeferredComponentManager(null);
        flutterJNI.setSettingsChannel(d7);
        if (!flutterJNI.isAttached()) {
            flutterJNI.attachToNative();
            if (!flutterJNI.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.f8089b = new io.flutter.embedding.engine.renderer.i(flutterJNI);
        this.f8103r = rVar;
        this.f8104s = qVar;
        J j11 = new J(14);
        j11.f14492b = rVar;
        j11.f14493c = qVar;
        this.f8105t = j11;
        d dVar4 = new d(context.getApplicationContext(), this, dVar3);
        this.f8091d = dVar4;
        aVar.b(context.getResources().getConfiguration());
        if (z5 && dVar3.f10317d.f9291a) {
            Vb.c.P(this);
        }
        Vb.c.e(context, this);
        dVar4.a(new Vh.a(dVar2));
    }
}
