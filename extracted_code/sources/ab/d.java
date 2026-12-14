package ab;

import O4.C0640g;
import W2.o;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import db.C2881a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import q1.s;
import xe.C5200d;

/* loaded from: classes.dex */
public final class d implements c {

    /* renamed from: b, reason: collision with root package name */
    public final Zg.a f19895b;

    /* renamed from: c, reason: collision with root package name */
    public final C0640g f19896c;

    /* renamed from: d, reason: collision with root package name */
    public final A5.f f19897d;

    /* renamed from: e, reason: collision with root package name */
    public final C5200d f19898e;

    /* renamed from: f, reason: collision with root package name */
    public final W4.f f19899f;

    /* renamed from: g, reason: collision with root package name */
    public Activity f19900g;

    public d() {
        Zg.a aVar = new Zg.a(2);
        C0640g c0640g = new C0640g(3);
        A5.f fVar = new A5.f();
        C5200d c5200d = new C5200d(9);
        W4.f fVar2 = new W4.f(10);
        this.f19895b = aVar;
        this.f19896c = c0640g;
        this.f19897d = fVar;
        this.f19898e = c5200d;
        this.f19899f = fVar2;
    }

    public final void a() {
        ComponentName componentName;
        ComponentName componentName2;
        ComponentName componentName3;
        Activity activity = this.f19900g;
        if (activity == null) {
            return;
        }
        ActivityManager activityManager = (ActivityManager) activity.getSystemService(ActivityManager.class);
        ComponentName componentName4 = new ComponentName(activity, activity.getClass());
        if (activityManager == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Iterator<ActivityManager.AppTask> it = activityManager.getAppTasks().iterator();
        while (it.hasNext()) {
            ActivityManager.RecentTaskInfo taskInfo = it.next().getTaskInfo();
            componentName = taskInfo.baseActivity;
            if (Intrinsics.areEqual(componentName4, componentName)) {
                componentName2 = taskInfo.topActivity;
                if (componentName2 == null) {
                    continue;
                } else {
                    Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
                    componentName3 = taskInfo.topActivity;
                    Intent intent2 = intent.setPackage(componentName3 != null ? componentName3.getPackageName() : null);
                    Intrinsics.c(intent2, "setPackage(...)");
                    PackageManager packageManager = activity.getPackageManager();
                    Intrinsics.c(packageManager, "getPackageManager(...)");
                    if ((Build.VERSION.SDK_INT >= 33 ? packageManager.resolveService(intent2, PackageManager.ResolveInfoFlags.of(0)) : packageManager.resolveService(intent2, 0)) != null) {
                        try {
                            Intent flags = new Intent(activity, activity.getClass()).setFlags(603979776);
                            Intrinsics.c(flags, "setFlags(...)");
                            activity.startActivity(flags);
                            return;
                        } catch (ActivityNotFoundException unused) {
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f1 A[Catch: ActivityNotFoundException -> 0x00f5, TryCatch #0 {ActivityNotFoundException -> 0x00f5, blocks: (B:19:0x00a0, B:22:0x00b2, B:27:0x00c0, B:29:0x00da, B:36:0x00f1, B:38:0x00e5, B:39:0x00f7, B:40:0x00fe, B:41:0x00a6), top: B:18:0x00a0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(java.lang.String r9, java.util.Map r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.d.b(java.lang.String, java.util.Map, boolean):void");
    }

    public final void c(Activity activity) {
        for (C2881a c2881a : this.f19896c.f11127a.values()) {
            if (activity == null) {
                c2881a.e();
            } else {
                c2881a.a(activity);
            }
        }
        this.f19900g = activity;
    }

    public final String d(Map map) {
        C2881a c2881a;
        Activity activity = this.f19900g;
        if (activity != null) {
            C0640g c0640g = this.f19896c;
            c0640g.getClass();
            Ve.a aVar = new Ve.a(15, false);
            aVar.m(map);
            o e10 = aVar.e();
            LinkedHashMap linkedHashMap = c0640g.f11127a;
            String f6 = s.f(activity, !Intrinsics.areEqual(e10.r(), Boolean.TRUE), e10.q(activity));
            if (f6 == null) {
                c2881a = null;
            } else {
                c2881a = (C2881a) linkedHashMap.get(f6);
                if (c2881a == null) {
                    c2881a = new C2881a(f6);
                    linkedHashMap.put(f6, c2881a);
                }
            }
            if (c2881a != null && c2881a.a(activity)) {
                return c2881a.b();
            }
        }
        return null;
    }
}
