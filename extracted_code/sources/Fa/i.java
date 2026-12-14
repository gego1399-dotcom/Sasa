package Fa;

import Na.C0622s;
import Na.C0626w;
import Na.EnumC0621q;
import Na.z;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import com.huawei.hms.support.api.entity.core.CommonCode;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nc.J0;
import ya.E;
import ya.o;

/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f5094a = new AtomicBoolean(false);

    public static final void a() {
        Class<?> cls;
        Class<?> cls2;
        if (f5094a.get()) {
            try {
                Context a2 = o.a();
                ApplicationInfo applicationInfo = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128);
                Intrinsics.c(applicationInfo, "context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)");
                String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
                if (string != null) {
                    if (Integer.parseInt((String) StringsKt.Q1(string, new String[]{"."}, 3, 2).get(0)) >= 2) {
                        C0622s c0622s = C0622s.f10707a;
                        if (C0622s.b(EnumC0621q.IapLoggingLib2)) {
                            com.bumptech.glide.c.L(o.a());
                            return;
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (d.f5058b == null) {
                try {
                    cls = Class.forName("com.android.vending.billing.IInAppBillingService$Stub");
                } catch (ClassNotFoundException unused2) {
                    cls = null;
                }
                Boolean valueOf = Boolean.valueOf(cls != null);
                d.f5058b = valueOf;
                if (!Intrinsics.areEqual(valueOf, Boolean.FALSE)) {
                    try {
                        cls2 = Class.forName("com.android.billingclient.api.ProxyBillingActivity");
                    } catch (ClassNotFoundException unused3) {
                        cls2 = null;
                    }
                    d.f5059c = Boolean.valueOf(cls2 != null);
                    g.a();
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND").setPackage("com.android.vending");
                    Intrinsics.c(intent, "Intent(\"com.android.vending.billing.InAppBillingService.BIND\")\n            .setPackage(\"com.android.vending\")");
                    d.f5062f = intent;
                    d.f5060d = new a(0);
                    d.f5061e = new c();
                }
            }
            if (Intrinsics.areEqual(d.f5058b, Boolean.FALSE)) {
                return;
            }
            J0 j02 = Ha.g.f6305a;
            C0626w b7 = z.b(o.b());
            if (b7 != null && E.a() && b7.f10725f && d.f5057a.compareAndSet(false, true)) {
                Context a10 = o.a();
                if (a10 instanceof Application) {
                    Application application = (Application) a10;
                    c cVar = d.f5061e;
                    if (cVar == null) {
                        Intrinsics.k("callbacks");
                        throw null;
                    }
                    application.registerActivityLifecycleCallbacks(cVar);
                    Intent intent2 = d.f5062f;
                    if (intent2 == null) {
                        Intrinsics.k(CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
                        throw null;
                    }
                    a aVar = d.f5060d;
                    if (aVar != null) {
                        a10.bindService(intent2, aVar, 1);
                    } else {
                        Intrinsics.k("serviceConnection");
                        throw null;
                    }
                }
            }
        }
    }
}
