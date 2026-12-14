package ii;

import Bd.o;
import Em.X;
import P4.q;
import Rh.C;
import Rh.J;
import Sh.n;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import x8.AbstractC5192a;

/* renamed from: ii.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3769d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ C3769d f47186a = new C3769d();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f47187b = LazyKt.lazy(new com.deliveryhero.perseus.di.a(20));

    public static void a(Sh.f binaryMessenger, final o oVar) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String p10 = C.p("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", "");
        Lazy lazy = f47187b;
        Object obj = null;
        X x10 = new X(binaryMessenger, p10, (n) lazy.getValue(), obj, 3);
        if (oVar != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: ii.c
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List Q7;
                    List Q10;
                    o oVar2;
                    List Q11;
                    List Q12;
                    List Q13;
                    switch (i10) {
                        case 0:
                            InterfaceC3770e interfaceC3770e = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            boolean z5 = false;
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            try {
                                o oVar3 = (o) interfaceC3770e;
                                oVar3.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setData(Uri.parse(str));
                                ComponentName resolveActivity = intent.resolveActivity(((q) oVar3.f1974c).f12319a.getPackageManager());
                                String shortString = resolveActivity == null ? null : resolveActivity.toShortString();
                                if (shortString != null) {
                                    z5 = !"{com.android.fallback/com.android.fallback.Fallback}".equals(shortString);
                                }
                                Q7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            } catch (Throwable th2) {
                                Q7 = AbstractC5192a.Q(th2);
                            }
                            j10.k(Q7);
                            return;
                        case 1:
                            InterfaceC3770e interfaceC3770e2 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            boolean z6 = false;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map map = (Map) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj6).booleanValue();
                            try {
                                oVar2 = (o) interfaceC3770e2;
                            } catch (Throwable th3) {
                                Q10 = AbstractC5192a.Q(th3);
                            }
                            if (((Activity) oVar2.f1975d) == null) {
                                throw new C3767b();
                            }
                            Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str2)).putExtra("com.android.browser.headers", o.F(map));
                            if (booleanValue && Build.VERSION.SDK_INT >= 30) {
                                putExtra.addFlags(1024);
                            }
                            try {
                                ((Activity) oVar2.f1975d).startActivity(putExtra);
                                z6 = true;
                            } catch (ActivityNotFoundException unused) {
                            }
                            Q10 = kotlin.collections.o.h(Boolean.valueOf(z6));
                            j10.k(Q10);
                            return;
                        case 2:
                            InterfaceC3770e interfaceC3770e3 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj7 = list2.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            Object obj8 = list2.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                            Object obj9 = list2.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.WebViewOptions");
                            j jVar = (j) obj9;
                            Object obj10 = list2.get(3);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.BrowserOptions");
                            try {
                                Q11 = kotlin.collections.o.h(Boolean.valueOf(((o) interfaceC3770e3).O(str3, booleanValue2, jVar, (C3766a) obj10)));
                            } catch (Throwable th4) {
                                Q11 = AbstractC5192a.Q(th4);
                            }
                            j10.k(Q11);
                            return;
                        case 3:
                            try {
                                Context context = (Context) ((o) oVar).f1973b;
                                List list3 = Collections.EMPTY_LIST;
                                Q12 = kotlin.collections.o.h(Boolean.valueOf(v.h.c(context) != null));
                            } catch (Throwable th5) {
                                Q12 = AbstractC5192a.Q(th5);
                            }
                            j10.k(Q12);
                            return;
                        default:
                            try {
                                ((Context) ((o) oVar).f1973b).sendBroadcast(new Intent("close action"));
                                Q13 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                Q13 = AbstractC5192a.Q(th6);
                            }
                            j10.k(Q13);
                            return;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, C.p("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", ""), (n) lazy.getValue(), obj, 3);
        if (oVar != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: ii.c
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List Q7;
                    List Q10;
                    o oVar2;
                    List Q11;
                    List Q12;
                    List Q13;
                    switch (i11) {
                        case 0:
                            InterfaceC3770e interfaceC3770e = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            boolean z5 = false;
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            try {
                                o oVar3 = (o) interfaceC3770e;
                                oVar3.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setData(Uri.parse(str));
                                ComponentName resolveActivity = intent.resolveActivity(((q) oVar3.f1974c).f12319a.getPackageManager());
                                String shortString = resolveActivity == null ? null : resolveActivity.toShortString();
                                if (shortString != null) {
                                    z5 = !"{com.android.fallback/com.android.fallback.Fallback}".equals(shortString);
                                }
                                Q7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            } catch (Throwable th2) {
                                Q7 = AbstractC5192a.Q(th2);
                            }
                            j10.k(Q7);
                            return;
                        case 1:
                            InterfaceC3770e interfaceC3770e2 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            boolean z6 = false;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map map = (Map) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj6).booleanValue();
                            try {
                                oVar2 = (o) interfaceC3770e2;
                            } catch (Throwable th3) {
                                Q10 = AbstractC5192a.Q(th3);
                            }
                            if (((Activity) oVar2.f1975d) == null) {
                                throw new C3767b();
                            }
                            Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str2)).putExtra("com.android.browser.headers", o.F(map));
                            if (booleanValue && Build.VERSION.SDK_INT >= 30) {
                                putExtra.addFlags(1024);
                            }
                            try {
                                ((Activity) oVar2.f1975d).startActivity(putExtra);
                                z6 = true;
                            } catch (ActivityNotFoundException unused) {
                            }
                            Q10 = kotlin.collections.o.h(Boolean.valueOf(z6));
                            j10.k(Q10);
                            return;
                        case 2:
                            InterfaceC3770e interfaceC3770e3 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj7 = list2.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            Object obj8 = list2.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                            Object obj9 = list2.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.WebViewOptions");
                            j jVar = (j) obj9;
                            Object obj10 = list2.get(3);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.BrowserOptions");
                            try {
                                Q11 = kotlin.collections.o.h(Boolean.valueOf(((o) interfaceC3770e3).O(str3, booleanValue2, jVar, (C3766a) obj10)));
                            } catch (Throwable th4) {
                                Q11 = AbstractC5192a.Q(th4);
                            }
                            j10.k(Q11);
                            return;
                        case 3:
                            try {
                                Context context = (Context) ((o) oVar).f1973b;
                                List list3 = Collections.EMPTY_LIST;
                                Q12 = kotlin.collections.o.h(Boolean.valueOf(v.h.c(context) != null));
                            } catch (Throwable th5) {
                                Q12 = AbstractC5192a.Q(th5);
                            }
                            j10.k(Q12);
                            return;
                        default:
                            try {
                                ((Context) ((o) oVar).f1973b).sendBroadcast(new Intent("close action"));
                                Q13 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                Q13 = AbstractC5192a.Q(th6);
                            }
                            j10.k(Q13);
                            return;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, C.p("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", ""), (n) lazy.getValue(), obj, 3);
        if (oVar != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: ii.c
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List Q7;
                    List Q10;
                    o oVar2;
                    List Q11;
                    List Q12;
                    List Q13;
                    switch (i12) {
                        case 0:
                            InterfaceC3770e interfaceC3770e = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            boolean z5 = false;
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            try {
                                o oVar3 = (o) interfaceC3770e;
                                oVar3.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setData(Uri.parse(str));
                                ComponentName resolveActivity = intent.resolveActivity(((q) oVar3.f1974c).f12319a.getPackageManager());
                                String shortString = resolveActivity == null ? null : resolveActivity.toShortString();
                                if (shortString != null) {
                                    z5 = !"{com.android.fallback/com.android.fallback.Fallback}".equals(shortString);
                                }
                                Q7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            } catch (Throwable th2) {
                                Q7 = AbstractC5192a.Q(th2);
                            }
                            j10.k(Q7);
                            return;
                        case 1:
                            InterfaceC3770e interfaceC3770e2 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            boolean z6 = false;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map map = (Map) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj6).booleanValue();
                            try {
                                oVar2 = (o) interfaceC3770e2;
                            } catch (Throwable th3) {
                                Q10 = AbstractC5192a.Q(th3);
                            }
                            if (((Activity) oVar2.f1975d) == null) {
                                throw new C3767b();
                            }
                            Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str2)).putExtra("com.android.browser.headers", o.F(map));
                            if (booleanValue && Build.VERSION.SDK_INT >= 30) {
                                putExtra.addFlags(1024);
                            }
                            try {
                                ((Activity) oVar2.f1975d).startActivity(putExtra);
                                z6 = true;
                            } catch (ActivityNotFoundException unused) {
                            }
                            Q10 = kotlin.collections.o.h(Boolean.valueOf(z6));
                            j10.k(Q10);
                            return;
                        case 2:
                            InterfaceC3770e interfaceC3770e3 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj7 = list2.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            Object obj8 = list2.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                            Object obj9 = list2.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.WebViewOptions");
                            j jVar = (j) obj9;
                            Object obj10 = list2.get(3);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.BrowserOptions");
                            try {
                                Q11 = kotlin.collections.o.h(Boolean.valueOf(((o) interfaceC3770e3).O(str3, booleanValue2, jVar, (C3766a) obj10)));
                            } catch (Throwable th4) {
                                Q11 = AbstractC5192a.Q(th4);
                            }
                            j10.k(Q11);
                            return;
                        case 3:
                            try {
                                Context context = (Context) ((o) oVar).f1973b;
                                List list3 = Collections.EMPTY_LIST;
                                Q12 = kotlin.collections.o.h(Boolean.valueOf(v.h.c(context) != null));
                            } catch (Throwable th5) {
                                Q12 = AbstractC5192a.Q(th5);
                            }
                            j10.k(Q12);
                            return;
                        default:
                            try {
                                ((Context) ((o) oVar).f1973b).sendBroadcast(new Intent("close action"));
                                Q13 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                Q13 = AbstractC5192a.Q(th6);
                            }
                            j10.k(Q13);
                            return;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, C.p("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", ""), (n) lazy.getValue(), obj, 3);
        if (oVar != null) {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: ii.c
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List Q7;
                    List Q10;
                    o oVar2;
                    List Q11;
                    List Q12;
                    List Q13;
                    switch (i13) {
                        case 0:
                            InterfaceC3770e interfaceC3770e = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            boolean z5 = false;
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            try {
                                o oVar3 = (o) interfaceC3770e;
                                oVar3.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setData(Uri.parse(str));
                                ComponentName resolveActivity = intent.resolveActivity(((q) oVar3.f1974c).f12319a.getPackageManager());
                                String shortString = resolveActivity == null ? null : resolveActivity.toShortString();
                                if (shortString != null) {
                                    z5 = !"{com.android.fallback/com.android.fallback.Fallback}".equals(shortString);
                                }
                                Q7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            } catch (Throwable th2) {
                                Q7 = AbstractC5192a.Q(th2);
                            }
                            j10.k(Q7);
                            return;
                        case 1:
                            InterfaceC3770e interfaceC3770e2 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            boolean z6 = false;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map map = (Map) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj6).booleanValue();
                            try {
                                oVar2 = (o) interfaceC3770e2;
                            } catch (Throwable th3) {
                                Q10 = AbstractC5192a.Q(th3);
                            }
                            if (((Activity) oVar2.f1975d) == null) {
                                throw new C3767b();
                            }
                            Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str2)).putExtra("com.android.browser.headers", o.F(map));
                            if (booleanValue && Build.VERSION.SDK_INT >= 30) {
                                putExtra.addFlags(1024);
                            }
                            try {
                                ((Activity) oVar2.f1975d).startActivity(putExtra);
                                z6 = true;
                            } catch (ActivityNotFoundException unused) {
                            }
                            Q10 = kotlin.collections.o.h(Boolean.valueOf(z6));
                            j10.k(Q10);
                            return;
                        case 2:
                            InterfaceC3770e interfaceC3770e3 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj7 = list2.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            Object obj8 = list2.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                            Object obj9 = list2.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.WebViewOptions");
                            j jVar = (j) obj9;
                            Object obj10 = list2.get(3);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.BrowserOptions");
                            try {
                                Q11 = kotlin.collections.o.h(Boolean.valueOf(((o) interfaceC3770e3).O(str3, booleanValue2, jVar, (C3766a) obj10)));
                            } catch (Throwable th4) {
                                Q11 = AbstractC5192a.Q(th4);
                            }
                            j10.k(Q11);
                            return;
                        case 3:
                            try {
                                Context context = (Context) ((o) oVar).f1973b;
                                List list3 = Collections.EMPTY_LIST;
                                Q12 = kotlin.collections.o.h(Boolean.valueOf(v.h.c(context) != null));
                            } catch (Throwable th5) {
                                Q12 = AbstractC5192a.Q(th5);
                            }
                            j10.k(Q12);
                            return;
                        default:
                            try {
                                ((Context) ((o) oVar).f1973b).sendBroadcast(new Intent("close action"));
                                Q13 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                Q13 = AbstractC5192a.Q(th6);
                            }
                            j10.k(Q13);
                            return;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, C.p("dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", ""), (n) lazy.getValue(), obj, 3);
        if (oVar == null) {
            x14.q(null);
        } else {
            final int i14 = 4;
            x14.q(new Sh.b() { // from class: ii.c
                @Override // Sh.b
                public final void d(Object obj2, J j10) {
                    List Q7;
                    List Q10;
                    o oVar2;
                    List Q11;
                    List Q12;
                    List Q13;
                    switch (i14) {
                        case 0:
                            InterfaceC3770e interfaceC3770e = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            boolean z5 = false;
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj3;
                            try {
                                o oVar3 = (o) interfaceC3770e;
                                oVar3.getClass();
                                Intent intent = new Intent("android.intent.action.VIEW");
                                intent.setData(Uri.parse(str));
                                ComponentName resolveActivity = intent.resolveActivity(((q) oVar3.f1974c).f12319a.getPackageManager());
                                String shortString = resolveActivity == null ? null : resolveActivity.toShortString();
                                if (shortString != null) {
                                    z5 = !"{com.android.fallback/com.android.fallback.Fallback}".equals(shortString);
                                }
                                Q7 = kotlin.collections.o.h(Boolean.valueOf(z5));
                            } catch (Throwable th2) {
                                Q7 = AbstractC5192a.Q(th2);
                            }
                            j10.k(Q7);
                            return;
                        case 1:
                            InterfaceC3770e interfaceC3770e2 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            boolean z6 = false;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj4;
                            Object obj5 = list.get(1);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map map = (Map) obj5;
                            Object obj6 = list.get(2);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj6).booleanValue();
                            try {
                                oVar2 = (o) interfaceC3770e2;
                            } catch (Throwable th3) {
                                Q10 = AbstractC5192a.Q(th3);
                            }
                            if (((Activity) oVar2.f1975d) == null) {
                                throw new C3767b();
                            }
                            Intent putExtra = new Intent("android.intent.action.VIEW").setData(Uri.parse(str2)).putExtra("com.android.browser.headers", o.F(map));
                            if (booleanValue && Build.VERSION.SDK_INT >= 30) {
                                putExtra.addFlags(1024);
                            }
                            try {
                                ((Activity) oVar2.f1975d).startActivity(putExtra);
                                z6 = true;
                            } catch (ActivityNotFoundException unused) {
                            }
                            Q10 = kotlin.collections.o.h(Boolean.valueOf(z6));
                            j10.k(Q10);
                            return;
                        case 2:
                            InterfaceC3770e interfaceC3770e3 = oVar;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj7 = list2.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) obj7;
                            Object obj8 = list2.get(1);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj8).booleanValue();
                            Object obj9 = list2.get(2);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.WebViewOptions");
                            j jVar = (j) obj9;
                            Object obj10 = list2.get(3);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type io.flutter.plugins.urllauncher.BrowserOptions");
                            try {
                                Q11 = kotlin.collections.o.h(Boolean.valueOf(((o) interfaceC3770e3).O(str3, booleanValue2, jVar, (C3766a) obj10)));
                            } catch (Throwable th4) {
                                Q11 = AbstractC5192a.Q(th4);
                            }
                            j10.k(Q11);
                            return;
                        case 3:
                            try {
                                Context context = (Context) ((o) oVar).f1973b;
                                List list3 = Collections.EMPTY_LIST;
                                Q12 = kotlin.collections.o.h(Boolean.valueOf(v.h.c(context) != null));
                            } catch (Throwable th5) {
                                Q12 = AbstractC5192a.Q(th5);
                            }
                            j10.k(Q12);
                            return;
                        default:
                            try {
                                ((Context) ((o) oVar).f1973b).sendBroadcast(new Intent("close action"));
                                Q13 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                Q13 = AbstractC5192a.Q(th6);
                            }
                            j10.k(Q13);
                            return;
                    }
                }
            });
        }
    }
}
