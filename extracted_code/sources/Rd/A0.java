package Rd;

import Gl.C0412i;
import Gl.C0418o;
import Gl.C0419p;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.net.http.SslCertificate;
import android.os.Bundle;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.huawei.hms.push.constant.RemoteMessageConst;
import fl.EnumC3320a;
import h3.ExecutorC3544a;
import java.io.IOException;
import java.security.cert.Certificate;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.collections.AbstractC4078h;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;

/* loaded from: classes.dex */
public abstract class A0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f13941a = 0;

    public static boolean A(Context context) {
        Bundle bundle;
        Context applicationContext = context.getApplicationContext();
        try {
            bundle = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128).metaData;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e("ContentSizingFlag", "Could not get metadata");
            bundle = null;
        }
        if (bundle != null) {
            return bundle.getBoolean("io.flutter.embedding.android.EnableContentSizing", false);
        }
        return false;
    }

    public static boolean B(Context context) {
        return ((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked();
    }

    public static String C(String str, Object... objArr) {
        int indexOf;
        String sb2;
        String valueOf = String.valueOf(str);
        int i10 = 0;
        for (int i11 = 0; i11 < objArr.length; i11++) {
            Object obj = objArr[i11];
            if (obj == null) {
                sb2 = "null";
            } else {
                try {
                    sb2 = obj.toString();
                } catch (Exception e10) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for " + str2, (Throwable) e10);
                    StringBuilder v10 = Rh.C.v("<", str2, " threw ");
                    v10.append(e10.getClass().getName());
                    v10.append(">");
                    sb2 = v10.toString();
                }
            }
            objArr[i11] = sb2;
        }
        StringBuilder sb3 = new StringBuilder((objArr.length * 16) + valueOf.length());
        int i12 = 0;
        while (i10 < objArr.length && (indexOf = valueOf.indexOf("%s", i12)) != -1) {
            sb3.append((CharSequence) valueOf, i12, indexOf);
            sb3.append(objArr[i10]);
            i12 = indexOf + 2;
            i10++;
        }
        sb3.append((CharSequence) valueOf, i12, valueOf.length());
        if (i10 < objArr.length) {
            sb3.append(" [");
            sb3.append(objArr[i10]);
            for (int i13 = i10 + 1; i13 < objArr.length; i13++) {
                sb3.append(", ");
                sb3.append(objArr[i13]);
            }
            sb3.append(']');
        }
        return sb3.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0192 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0178 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void D(android.content.Intent r11) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Rd.A0.D(android.content.Intent):void");
    }

    public static void E(Bundle bundle, String str) {
        try {
            FirebaseApp.d();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString(RemoteMessageConst.FROM);
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException e10) {
                    Log.w("FirebaseMessaging", "Error while parsing timestamp in GCM event", e10);
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException e11) {
                    Log.w("FirebaseMessaging", "Error while parsing use_device_time in GCM event", e11);
                }
            }
            String str2 = C2111q.q(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            AnalyticsConnector analyticsConnector = (AnalyticsConnector) FirebaseApp.d().get(AnalyticsConnector.class);
            if (analyticsConnector != null) {
                analyticsConnector.logEvent(AppMeasurement.FCM_ORIGIN, str, bundle2);
            } else {
                Log.w("FirebaseMessaging", "Unable to log event: analytics library is missing");
            }
        } catch (IllegalStateException unused) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static String F(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length());
        for (int i10 = 0; i10 < str.length(); i10++) {
            sb2.append(str.charAt(i10));
            if (str2.length() > i10) {
                sb2.append(str2.charAt(i10));
            }
        }
        return sb2.toString();
    }

    public static Aj.k G(Aj.i iVar, Aj.j key) {
        Intrinsics.d(key, "key");
        return Intrinsics.areEqual(iVar.getKey(), key) ? Aj.l.f841a : iVar;
    }

    public static final void H(String arg, String str) {
        Intrinsics.d(arg, "arg");
        if (arg.length() <= 0) {
            throw new IllegalArgumentException(A.B.m("Argument '", str, "' cannot be empty").toString());
        }
    }

    public static final void I(ya.x container) {
        Intrinsics.d(container, "container");
        Iterator it = container.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("Container 'requests' cannot contain null values");
            }
        }
        if (container.isEmpty()) {
            throw new IllegalArgumentException("Container 'requests' cannot be empty".toString());
        }
    }

    public static final void J(String str, String str2) {
        if (str == null || str.length() <= 0) {
            throw new IllegalArgumentException(A.B.m("Argument '", str2, "' cannot be null or empty").toString());
        }
    }

    public static final boolean K(String method) {
        Intrinsics.d(method, "method");
        return (Intrinsics.areEqual(method, "GET") || Intrinsics.areEqual(method, "HEAD")) ? false : true;
    }

    public static Aj.k L(Aj.i iVar, Aj.k context) {
        Intrinsics.d(context, "context");
        return context == Aj.l.f841a ? iVar : (Aj.k) context.fold(iVar, new Aj.h(0));
    }

    public static Executor O(Executor executor, md.G g8) {
        executor.getClass();
        return executor == md.D.f51784a ? executor : new ExecutorC3544a(executor, g8, 1);
    }

    public static final void P(int i10, int i11, Object[] objArr) {
        Intrinsics.d(objArr, "<this>");
        while (i10 < i11) {
            objArr[i10] = null;
            i10++;
        }
    }

    public static final Object Q(Function2 function2) {
        Thread.interrupted();
        return dl.J.y(Aj.l.f841a, new Mg.r(function2, null));
    }

    public static final void R() {
        if (!ya.o.n.get()) {
            throw new ya.p("The SDK has not been initialized, make sure to call FacebookSdk.sdkInitialize() first.");
        }
    }

    public static void S(Sh.f binaryMessenger, final mi.C0 c0) {
        Sh.n gVar;
        Gl.C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (c0 == null || (c2 = c0.f51982a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        Em.X x10 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedBy", nVar, obj, 3);
        if (c0 != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.Y
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    switch (i10) {
                        case 0:
                            Z z5 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                ((C0) z5).getClass();
                                J10 = kotlin.collections.o.h(sslCertificate.getIssuedBy());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            Z z6 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                ((C0) z6).getClass();
                                J11 = kotlin.collections.o.h(sslCertificate2.getIssuedTo());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Z z10 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                ((C0) z10).getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                J12 = kotlin.collections.o.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            Z z11 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                ((C0) z11).getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                J13 = kotlin.collections.o.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        default:
                            Z z12 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            try {
                                J14 = kotlin.collections.o.h(z12.a((SslCertificate) obj7));
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        Em.X x11 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getIssuedTo", nVar, obj, 3);
        if (c0 != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.Y
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    switch (i11) {
                        case 0:
                            Z z5 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                ((C0) z5).getClass();
                                J10 = kotlin.collections.o.h(sslCertificate.getIssuedBy());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            Z z6 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                ((C0) z6).getClass();
                                J11 = kotlin.collections.o.h(sslCertificate2.getIssuedTo());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Z z10 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                ((C0) z10).getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                J12 = kotlin.collections.o.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            Z z11 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                ((C0) z11).getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                J13 = kotlin.collections.o.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        default:
                            Z z12 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            try {
                                J14 = kotlin.collections.o.h(z12.a((SslCertificate) obj7));
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        Em.X x12 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotAfterMsSinceEpoch", nVar, obj, 3);
        if (c0 != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.Y
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    switch (i12) {
                        case 0:
                            Z z5 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                ((C0) z5).getClass();
                                J10 = kotlin.collections.o.h(sslCertificate.getIssuedBy());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            Z z6 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                ((C0) z6).getClass();
                                J11 = kotlin.collections.o.h(sslCertificate2.getIssuedTo());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Z z10 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                ((C0) z10).getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                J12 = kotlin.collections.o.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            Z z11 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                ((C0) z11).getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                J13 = kotlin.collections.o.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        default:
                            Z z12 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            try {
                                J14 = kotlin.collections.o.h(z12.a((SslCertificate) obj7));
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        Em.X x13 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getValidNotBeforeMsSinceEpoch", nVar, obj, 3);
        if (c0 != null) {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: mi.Y
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    switch (i13) {
                        case 0:
                            Z z5 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                ((C0) z5).getClass();
                                J10 = kotlin.collections.o.h(sslCertificate.getIssuedBy());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            Z z6 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                ((C0) z6).getClass();
                                J11 = kotlin.collections.o.h(sslCertificate2.getIssuedTo());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Z z10 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                ((C0) z10).getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                J12 = kotlin.collections.o.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            Z z11 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                ((C0) z11).getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                J13 = kotlin.collections.o.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        default:
                            Z z12 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            try {
                                J14 = kotlin.collections.o.h(z12.a((SslCertificate) obj7));
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        Em.X x14 = new Em.X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificate.getX509Certificate", nVar, obj, 3);
        if (c0 == null) {
            x14.q(null);
        } else {
            final int i14 = 4;
            x14.q(new Sh.b() { // from class: mi.Y
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    switch (i14) {
                        case 0:
                            Z z5 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate = (SslCertificate) obj3;
                            try {
                                ((C0) z5).getClass();
                                J10 = kotlin.collections.o.h(sslCertificate.getIssuedBy());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            Z z6 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate2 = (SslCertificate) obj4;
                            try {
                                ((C0) z6).getClass();
                                J11 = kotlin.collections.o.h(sslCertificate2.getIssuedTo());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            Z z10 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate3 = (SslCertificate) obj5;
                            try {
                                ((C0) z10).getClass();
                                Date validNotAfterDate = sslCertificate3.getValidNotAfterDate();
                                J12 = kotlin.collections.o.h(validNotAfterDate != null ? Long.valueOf(validNotAfterDate.getTime()) : null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            Z z11 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            SslCertificate sslCertificate4 = (SslCertificate) obj6;
                            try {
                                ((C0) z11).getClass();
                                Date validNotBeforeDate = sslCertificate4.getValidNotBeforeDate();
                                J13 = kotlin.collections.o.h(validNotBeforeDate != null ? Long.valueOf(validNotBeforeDate.getTime()) : null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        default:
                            Z z12 = c0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj7 = ((List) obj2).get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.net.http.SslCertificate");
                            try {
                                J14 = kotlin.collections.o.h(z12.a((SslCertificate) obj7));
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                    }
                }
            });
        }
    }

    public static boolean T(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0031, code lost:
    
        if (r0.charAt(r1.length()) == '.') goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final zk.C5432c U(zk.C5432c r3, zk.C5432c r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r3, r0)
            java.lang.String r0 = "prefix"
            kotlin.jvm.internal.Intrinsics.d(r4, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r0 == 0) goto L11
            goto L33
        L11:
            boolean r0 = r4.d()
            if (r0 == 0) goto L18
            goto L33
        L18:
            java.lang.String r0 = r3.b()
            java.lang.String r1 = r4.b()
            r2 = 0
            boolean r2 = kotlin.text.p.m1(r0, r1, r2)
            if (r2 == 0) goto L65
            int r1 = r1.length()
            char r0 = r0.charAt(r1)
            r1 = 46
            if (r0 != r1) goto L65
        L33:
            boolean r0 = r4.d()
            if (r0 == 0) goto L3a
            goto L65
        L3a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r0 == 0) goto L48
            zk.c r3 = zk.C5432c.f59205c
            java.lang.String r4 = "ROOT"
            kotlin.jvm.internal.Intrinsics.c(r3, r4)
            return r3
        L48:
            zk.c r0 = new zk.c
            java.lang.String r3 = r3.b()
            java.lang.String r4 = r4.b()
            int r4 = r4.length()
            int r4 = r4 + 1
            java.lang.String r3 = r3.substring(r4)
            java.lang.String r4 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.c(r3, r4)
            r0.<init>(r3)
            return r0
        L65:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: Rd.A0.U(zk.c, zk.c):zk.c");
    }

    public static void V(int i10, int i11) {
        String K5;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                K5 = Zl.b.K("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(A.B.j(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
                }
                K5 = Zl.b.K("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(K5);
        }
    }

    public static void W(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(Y(i10, i11, "index"));
        }
    }

    public static void X(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException((i10 < 0 || i10 > i12) ? Y(i10, i12, "start index") : (i11 < 0 || i11 > i12) ? Y(i11, i12, "end index") : Zl.b.K("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public static String Y(int i10, int i11, String str) {
        if (i10 < 0) {
            return Zl.b.K("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return Zl.b.K("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(A.B.j(i11, "negative size: ", new StringBuilder(String.valueOf(i11).length() + 15)));
    }

    public static fl.i a(int i10, EnumC3320a enumC3320a, com.deliveryhero.perseus.hits.a aVar, int i11) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            enumC3320a = EnumC3320a.f44789a;
        }
        if ((i11 & 4) != 0) {
            aVar = null;
        }
        if (i10 == -2) {
            if (enumC3320a != EnumC3320a.f44789a) {
                return new fl.t(1, enumC3320a, aVar);
            }
            fl.m.f44838y0.getClass();
            return new fl.i(fl.l.f44837b, aVar);
        }
        if (i10 != -1) {
            return i10 != 0 ? i10 != Integer.MAX_VALUE ? enumC3320a == EnumC3320a.f44789a ? new fl.i(i10, aVar) : new fl.t(i10, enumC3320a, aVar) : new fl.i(Integer.MAX_VALUE, aVar) : enumC3320a == EnumC3320a.f44789a ? new fl.i(0, aVar) : new fl.t(1, enumC3320a, aVar);
        }
        if (enumC3320a == EnumC3320a.f44789a) {
            return new fl.t(1, EnumC3320a.f44790b, aVar);
        }
        throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
    }

    public static final String b(Object[] objArr, int i10, int i11, AbstractC4078h abstractC4078h) {
        StringBuilder sb2 = new StringBuilder((i11 * 3) + 2);
        sb2.append("[");
        for (int i12 = 0; i12 < i11; i12++) {
            if (i12 > 0) {
                sb2.append(", ");
            }
            Object obj = objArr[i10 + i12];
            if (obj == abstractC4078h) {
                sb2.append("(this Collection)");
            } else {
                sb2.append(obj);
            }
        }
        sb2.append("]");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    public static final void c(AbstractCollection abstractCollection, Object obj) {
        if (obj != null) {
            abstractCollection.add(obj);
        }
    }

    public static void g(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(str);
        }
    }

    public static void h(String str, float f6) {
        if (Float.isNaN(f6)) {
            throw new IllegalArgumentException(str.concat(" must not be NaN"));
        }
        if (Float.isInfinite(f6)) {
            throw new IllegalArgumentException(str.concat(" must not be infinite"));
        }
    }

    public static void i(long j10, String str) {
        if (j10 < 0) {
            Locale locale = Locale.US;
            throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too low)"));
        }
        if (j10 <= Long.MAX_VALUE) {
            return;
        }
        Locale locale2 = Locale.US;
        throw new IllegalArgumentException(str.concat(" is out of range of [0, 9223372036854775807] (too high)"));
    }

    public static void j(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static void k(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void l(String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(str);
        }
    }

    public static final void n(AutoCloseable autoCloseable, Throwable th2) {
        boolean isTerminated;
        if (autoCloseable != null) {
            if (th2 != null) {
                try {
                    Rh.C.x(autoCloseable);
                    return;
                } catch (Throwable th3) {
                    kotlin.jvm.internal.k.i(th2, th3);
                    return;
                }
            }
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
                return;
            }
            if (!(autoCloseable instanceof ExecutorService)) {
                if (autoCloseable instanceof TypedArray) {
                    ((TypedArray) autoCloseable).recycle();
                    return;
                } else if (autoCloseable instanceof MediaMetadataRetriever) {
                    ((MediaMetadataRetriever) autoCloseable).release();
                    return;
                } else {
                    if (!(autoCloseable instanceof MediaDrm)) {
                        throw new IllegalArgumentException();
                    }
                    ((MediaDrm) autoCloseable).release();
                    return;
                }
            }
            ExecutorService executorService = (ExecutorService) autoCloseable;
            if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
                return;
            }
            executorService.shutdown();
            boolean z5 = false;
            while (!isTerminated) {
                try {
                    isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                } catch (InterruptedException unused) {
                    if (!z5) {
                        executorService.shutdownNow();
                        z5 = true;
                    }
                }
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static final List o(ArrayList arrayList) {
        Intrinsics.d(arrayList, "<this>");
        int size = arrayList.size();
        if (size == 0) {
            return CollectionsKt.emptyList();
        }
        if (size == 1) {
            return kotlin.collections.o.h(CollectionsKt.J(arrayList));
        }
        arrayList.trimToSize();
        return arrayList;
    }

    public static void p(String str, String str2, Object obj) {
        if (Log.isLoggable("TRuntime.".concat(str), 3)) {
            String.format(str2, obj);
        }
    }

    public static final androidx.room.A q(Context context, String str, Class cls) {
        Intrinsics.d(context, "context");
        if (StringsKt.G1(str)) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        if (Intrinsics.areEqual(str, ":memory:")) {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
        }
        return new androidx.room.A(context, str, cls);
    }

    public static boolean r() {
        Context context;
        SharedPreferences sharedPreferences;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            FirebaseApp.d();
            FirebaseApp d7 = FirebaseApp.d();
            d7.a();
            context = d7.f32990a;
            sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
        } catch (PackageManager.NameNotFoundException | IllegalStateException unused) {
        }
        if (sharedPreferences.contains("export_to_big_query")) {
            return sharedPreferences.getBoolean("export_to_big_query", false);
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
            return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
        }
        return false;
    }

    public static void s(String str, String str2, Exception exc) {
        String concat = "TRuntime.".concat(str);
        if (Log.isLoggable(concat, 6)) {
            Log.e(concat, str2, exc);
        }
    }

    public static long t(long j10, long j11) {
        int i10;
        long j12 = j10 / j11;
        return (j10 - (j11 * j12) != 0 && (i10 = ((int) ((j10 ^ j11) >> 63)) | 1) < 0) ? j12 + i10 : j12;
    }

    public static Aj.i u(Aj.i iVar, Aj.j key) {
        Intrinsics.d(key, "key");
        if (Intrinsics.areEqual(iVar.getKey(), key)) {
            return iVar;
        }
        return null;
    }

    public static C0419p v(SSLSession sSLSession) {
        List emptyList;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if (Intrinsics.areEqual(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : Intrinsics.areEqual(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
            throw new IOException("cipherSuite == ".concat(cipherSuite));
        }
        C0412i c2 = C0412i.f5916b.c(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if (Intrinsics.areEqual("NONE", protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        Gl.N T7 = P4.y.T(protocol);
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            emptyList = peerCertificates != null ? Hl.b.l(Arrays.copyOf(peerCertificates, peerCertificates.length)) : CollectionsKt.emptyList();
        } catch (SSLPeerUnverifiedException unused) {
            emptyList = CollectionsKt.emptyList();
        }
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new C0419p(T7, c2, localCertificates != null ? Hl.b.l(Arrays.copyOf(localCertificates, localCertificates.length)) : CollectionsKt.emptyList(), new C0418o(0, emptyList));
    }

    public static final long w(InterfaceC4643a interfaceC4643a) {
        if (y(interfaceC4643a) == 0) {
            return -1L;
        }
        InterfaceC4645c p22 = interfaceC4643a.p2("SELECT last_insert_rowid()");
        try {
            p22.l2();
            long j10 = p22.getLong(0);
            n(p22, null);
            return j10;
        } finally {
        }
    }

    public static final int x(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 < i11) {
                int i13 = i11 % i12;
                if (i13 < 0) {
                    i13 += i12;
                }
                int i14 = i10 % i12;
                if (i14 < 0) {
                    i14 += i12;
                }
                int i15 = (i13 - i14) % i12;
                if (i15 < 0) {
                    i15 += i12;
                }
                return i11 - i15;
            }
        } else {
            if (i12 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i10 > i11) {
                int i16 = -i12;
                int i17 = i10 % i16;
                if (i17 < 0) {
                    i17 += i16;
                }
                int i18 = i11 % i16;
                if (i18 < 0) {
                    i18 += i16;
                }
                int i19 = (i17 - i18) % i16;
                if (i19 < 0) {
                    i19 += i16;
                }
                return i19 + i11;
            }
        }
        return i11;
    }

    public static final int y(InterfaceC4643a connection) {
        Intrinsics.d(connection, "connection");
        InterfaceC4645c p22 = connection.p2("SELECT changes()");
        try {
            p22.l2();
            int i10 = (int) p22.getLong(0);
            n(p22, null);
            return i10;
        } finally {
        }
    }

    public static final boolean z(Context context, String redirectURI) {
        List<ResolveInfo> list;
        Intrinsics.d(redirectURI, "redirectURI");
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.addCategory("android.intent.category.BROWSABLE");
            intent.setData(Uri.parse(redirectURI));
            list = packageManager.queryIntentActivities(intent, 64);
        } else {
            list = null;
        }
        if (list != null) {
            Iterator<ResolveInfo> it = list.iterator();
            boolean z5 = false;
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (Intrinsics.areEqual(activityInfo.name, "com.facebook.CustomTabActivity") && Intrinsics.areEqual(activityInfo.packageName, context.getPackageName())) {
                    z5 = true;
                }
            }
            return z5;
        }
        return false;
    }

    public abstract void M(v1.g gVar, v1.g gVar2);

    public abstract void N(v1.g gVar, Thread thread);

    public abstract boolean d(v1.h hVar, v1.d dVar, v1.d dVar2);

    public abstract boolean e(v1.h hVar, Object obj, Object obj2);

    public abstract boolean f(v1.h hVar, v1.g gVar, v1.g gVar2);

    public abstract List m(String str, List list);
}
