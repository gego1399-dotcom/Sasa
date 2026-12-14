package Na;

import O4.C0641h;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.util.Log;
import com.google.firebase.messaging.ServiceStarter;
import io.sentry.ISerializer;
import io.sentry.Session;
import io.sentry.V0;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.OutputStreamWriter;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class C implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10599b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10600c;

    public /* synthetic */ C(int i10, Object obj, Object obj2) {
        this.f10598a = i10;
        this.f10599b = obj;
        this.f10600c = obj2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ServiceInfo serviceInfo;
        String str;
        int i10;
        boolean z5 = false;
        String str2 = null;
        switch (this.f10598a) {
            case 0:
                Ae.d dVar = (Ae.d) this.f10599b;
                ya.m mVar = (ya.m) this.f10600c;
                CountDownLatch countDownLatch = (CountDownLatch) dVar.f804b;
                try {
                    dVar.f803a = mVar.call();
                    return null;
                } finally {
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            case 1:
                P4.H h6 = (P4.H) this.f10599b;
                P4.K k10 = (P4.K) this.f10600c;
                String str3 = k10.f12248c;
                W4.u uVar = k10.f12255j;
                W4.o oVar = k10.f12246a;
                if (!(h6 instanceof P4.F)) {
                    if (h6 instanceof P4.E) {
                        O4.w wVar = ((P4.E) h6).f12237a;
                        String str4 = P4.M.f12260a;
                        O4.y.c().getClass();
                        if (oVar.c()) {
                            k10.c();
                        } else {
                            k10.d(wVar);
                        }
                    } else {
                        if (!(h6 instanceof P4.G)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        int i11 = ((P4.G) h6).f12239a;
                        if (Intrinsics.areEqual(oVar.f17604y, Boolean.TRUE)) {
                            String str5 = P4.M.f12260a;
                            O4.y.c().getClass();
                            k10.b(i11);
                        } else {
                            O4.J b7 = uVar.b(str3);
                            if (b7 == null || b7.a()) {
                                String str6 = P4.M.f12260a;
                                O4.y c2 = O4.y.c();
                                Objects.toString(b7);
                                c2.getClass();
                            } else {
                                String str7 = P4.M.f12260a;
                                O4.y c4 = O4.y.c();
                                b7.toString();
                                c4.getClass();
                                uVar.h(O4.J.f11079a, str3);
                                uVar.i(i11, str3);
                                uVar.e(-1L, str3);
                            }
                        }
                        z5 = true;
                    }
                    return Boolean.valueOf(z5);
                }
                O4.w wVar2 = ((P4.F) h6).f12238a;
                O4.J b8 = uVar.b(str3);
                W4.m f6 = k10.f12254i.f();
                f6.getClass();
                A2.k.O(f6.f17578a, false, true, new C5.g(str3, 15));
                if (b8 != null) {
                    if (b8 == O4.J.f11080b) {
                        if (wVar2 instanceof O4.v) {
                            String str8 = P4.M.f12260a;
                            O4.y.c().getClass();
                            if (oVar.c()) {
                                k10.c();
                            } else {
                                uVar.h(O4.J.f11081c, str3);
                                C0641h c0641h = ((O4.v) wVar2).f11158a;
                                Intrinsics.c(c0641h, "getOutputData(...)");
                                A2.k.O(uVar.f17614a, false, true, new C5.q(8, str3, (Object) c0641h));
                                k10.f12252g.getClass();
                                long currentTimeMillis = System.currentTimeMillis();
                                W4.c cVar = k10.f12256k;
                                for (String str9 : cVar.a(str3)) {
                                    if (uVar.b(str9) == O4.J.f11083e && ((Boolean) A2.k.O(cVar.f17545a, true, false, new C5.g(str9, 12))).booleanValue()) {
                                        String str10 = P4.M.f12260a;
                                        O4.y.c().getClass();
                                        uVar.h(O4.J.f11079a, str9);
                                        uVar.g(currentTimeMillis, str9);
                                    }
                                }
                            }
                        } else if (wVar2 instanceof O4.u) {
                            String str11 = P4.M.f12260a;
                            O4.y.c().getClass();
                            k10.b(-256);
                            z5 = true;
                        } else {
                            String str12 = P4.M.f12260a;
                            O4.y.c().getClass();
                            if (oVar.c()) {
                                k10.c();
                            } else {
                                if (wVar2 == null) {
                                    wVar2 = new O4.t();
                                }
                                k10.d(wVar2);
                            }
                        }
                    } else if (!b8.a()) {
                        k10.b(-512);
                        z5 = true;
                    }
                }
                return Boolean.valueOf(z5);
            case 2:
                Context context = (Context) this.f10599b;
                Intent intent = (Intent) this.f10600c;
                ServiceStarter a2 = ServiceStarter.a();
                a2.getClass();
                Log.isLoggable("FirebaseMessaging", 3);
                a2.f33094d.offer(intent);
                Intent intent2 = new Intent("com.google.firebase.MESSAGING_EVENT");
                intent2.setPackage(context.getPackageName());
                synchronized (a2) {
                    try {
                        String str13 = a2.f33091a;
                        if (str13 != null) {
                            str2 = str13;
                        } else {
                            ResolveInfo resolveService = context.getPackageManager().resolveService(intent2, 0);
                            if (resolveService != null && (serviceInfo = resolveService.serviceInfo) != null) {
                                if (context.getPackageName().equals(serviceInfo.packageName) && (str = serviceInfo.name) != null) {
                                    if (str.startsWith(".")) {
                                        a2.f33091a = context.getPackageName() + serviceInfo.name;
                                    } else {
                                        a2.f33091a = serviceInfo.name;
                                    }
                                    str2 = a2.f33091a;
                                }
                                Log.e("FirebaseMessaging", "Error resolving target intent service, skipping classname enforcement. Resolved service was: " + serviceInfo.packageName + "/" + serviceInfo.name);
                            }
                            Log.e("FirebaseMessaging", "Failed to resolve target intent service, skipping classname enforcement");
                        }
                    } finally {
                    }
                }
                if (str2 != null) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    intent2.setClassName(context.getPackageName(), str2);
                }
                try {
                    if ((a2.c(context) ? com.google.firebase.messaging.H.c(context, intent2) : context.startService(intent2)) == null) {
                        Log.e("FirebaseMessaging", "Error while delivering the message: ServiceIntent not found.");
                        i10 = 404;
                    } else {
                        i10 = -1;
                    }
                } catch (IllegalStateException e10) {
                    Log.e("FirebaseMessaging", "Failed to start service while in background: " + e10);
                    i10 = 402;
                } catch (SecurityException e11) {
                    Log.e("FirebaseMessaging", "Error while delivering the message to the serviceIntent", e11);
                    i10 = 401;
                }
                return Integer.valueOf(i10);
            case 3:
                ISerializer iSerializer = (ISerializer) this.f10599b;
                Session session = (Session) this.f10600c;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, V0.f48046d), 512);
                    try {
                        iSerializer.b(session, bufferedWriter);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray;
                    } finally {
                    }
                } catch (Throwable th2) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            default:
                return io.sentry.android.core.S.c(((io.sentry.android.core.P) this.f10599b).f48199a, (SentryAndroidOptions) this.f10600c);
        }
    }
}
