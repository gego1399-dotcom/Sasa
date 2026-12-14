package Vb;

import Bj.h;
import D.C0229b;
import Eb.l;
import Eb.n;
import Em.X;
import Gl.B;
import Gl.C;
import Gl.r;
import Na.AbstractC0618n;
import O4.ThreadFactoryC0636c;
import P4.y;
import R1.H0;
import R1.n0;
import R1.p0;
import R1.q0;
import R1.r0;
import R1.s0;
import R1.t0;
import R1.u0;
import Rd.A0;
import Rj.InterfaceC0848d;
import V2.w;
import Vl.C1019j;
import al.C1208a;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.room.H;
import androidx.room.I;
import androidx.room.J;
import androidx.room.O;
import com.adjust.sdk.Constants;
import com.facebook.AccessToken;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.messaging.q;
import com.shakebugs.shake.chat.ChatNotification;
import dl.C3056n;
import gd.s;
import gd.t;
import gd.u;
import io.flutter.plugins.GeneratedPluginRegistrant;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringWriter;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.IDN;
import java.net.InetAddress;
import java.net.ProtocolException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SimpleTimeZone;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;
import mi.B0;
import mi.C4279c;
import mi.C4283e;
import nc.J0;
import ni.InterfaceC4434a;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONObject;
import q4.InterfaceC4645c;
import s4.C4774b;
import tc.C4881q;
import v1.i;
import v1.k;
import v1.m;
import v1.o;
import ya.C5329c;
import ya.EnumC5330d;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static ClassLoader f16989a = null;

    /* renamed from: b, reason: collision with root package name */
    public static Thread f16990b = null;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f16991c = null;

    /* renamed from: d, reason: collision with root package name */
    public static long f16992d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static long f16993e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static String f16994f = "AppStartupInitializer was not called";

    /* renamed from: g, reason: collision with root package name */
    public static String f16995g = "AppStartupInitializer was not called";

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f16996h = 0;

    public static final Method A(Class cls, String str, Class... args) {
        Intrinsics.d(args, "args");
        try {
            return cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(args, args.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static m B(k kVar) {
        i iVar = new i();
        iVar.f56601c = new o();
        m mVar = new m(iVar);
        iVar.f56600b = mVar;
        iVar.f56599a = kVar.getClass();
        try {
            Object f6 = kVar.f(iVar);
            if (f6 == null) {
                return mVar;
            }
            iVar.f56599a = f6;
            return mVar;
        } catch (Exception e10) {
            mVar.f56605b.j(e10);
            return mVar;
        }
    }

    public static final Method C(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static SharedPreferences D(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    public static String E(Date date) {
        return F(date.getTime());
    }

    public static String F(long j10) {
        if (j10 < -12219292800000L) {
            GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(0, "UTC"));
            gregorianCalendar.setTimeInMillis(j10);
            StringBuilder sb2 = new StringBuilder(24);
            y.s0(gregorianCalendar.get(1), 4, sb2);
            sb2.append('-');
            y.s0(gregorianCalendar.get(2) + 1, 2, sb2);
            sb2.append('-');
            y.s0(gregorianCalendar.get(5), 2, sb2);
            sb2.append('T');
            y.s0(gregorianCalendar.get(11), 2, sb2);
            sb2.append(':');
            y.s0(gregorianCalendar.get(12), 2, sb2);
            sb2.append(':');
            y.s0(gregorianCalendar.get(13), 2, sb2);
            sb2.append('.');
            y.s0(gregorianCalendar.get(14), 3, sb2);
            sb2.append('Z');
            return sb2.toString();
        }
        long t9 = A0.t(j10, 86400000L);
        int t10 = (int) (j10 - (A0.t(j10, 86400000L) * 86400000));
        long j11 = t9 + 719468;
        long t11 = A0.t(j11, 146097L);
        int i10 = (int) (j11 - (146097 * t11));
        int i11 = (((i10 / 36524) + (i10 - (i10 / 1460))) - (i10 / 146096)) / 365;
        int i12 = (int) ((t11 * 400) + i11);
        int i13 = i10 - (((i11 / 4) + (i11 * 365)) - (i11 / 100));
        int i14 = ((i13 * 5) + 2) / 153;
        int i15 = (i13 - (((i14 * 153) + 2) / 5)) + 1;
        int i16 = i14 < 10 ? i14 + 3 : i14 - 9;
        int[] iArr = {i12 + (i16 <= 2 ? 1 : 0), i16, i15};
        int i17 = t10 / Constants.ONE_HOUR;
        int i18 = t10 - (Constants.ONE_HOUR * i17);
        int i19 = i18 / 60000;
        int i20 = i18 - (60000 * i19);
        int i21 = i20 / 1000;
        StringBuilder sb3 = new StringBuilder(24);
        y.s0(iArr[0], 4, sb3);
        sb3.append('-');
        y.s0(iArr[1], 2, sb3);
        sb3.append('-');
        y.s0(iArr[2], 2, sb3);
        sb3.append('T');
        y.s0(i17, 2, sb3);
        sb3.append(':');
        y.s0(i19, 2, sb3);
        sb3.append(':');
        y.s0(i21, 2, sb3);
        sb3.append('.');
        y.s0(i20 - (i21 * 1000), 3, sb3);
        sb3.append('Z');
        return sb3.toString();
    }

    public static Intent G(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        Intent intent = new Intent("ReceiverService");
        intent.setPackage("com.facebook.katana");
        if (packageManager.resolveService(intent, 0) != null && AbstractC0618n.a(context, "com.facebook.katana")) {
            return intent;
        }
        Intent intent2 = new Intent("ReceiverService");
        intent2.setPackage("com.facebook.wakizashi");
        if (packageManager.resolveService(intent2, 0) == null || !AbstractC0618n.a(context, "com.facebook.wakizashi")) {
            return null;
        }
        return intent2;
    }

    public static C4774b H(J0 refHolder, SQLiteDatabase sqLiteDatabase) {
        Intrinsics.d(refHolder, "refHolder");
        Intrinsics.d(sqLiteDatabase, "sqLiteDatabase");
        C4774b c4774b = (C4774b) refHolder.f52359b;
        if (c4774b != null && Intrinsics.areEqual(c4774b.f54747a, sqLiteDatabase)) {
            return c4774b;
        }
        C4774b c4774b2 = new C4774b(sqLiteDatabase);
        refHolder.f52359b = c4774b2;
        return c4774b2;
    }

    public static final Object I(Class clazz, Object obj, Method method, Object... args) {
        Intrinsics.d(clazz, "clazz");
        Intrinsics.d(method, "method");
        Intrinsics.d(args, "args");
        if (obj != null) {
            obj = clazz.cast(obj);
        }
        try {
            return method.invoke(obj, Arrays.copyOf(args, args.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static boolean J() {
        AccessToken accessToken = C5329c.f58398f.a().f58402c;
        return (accessToken == null || new Date().after(accessToken.f26712a)) ? false : true;
    }

    public static s K(s sVar) {
        return ((sVar instanceof u) || (sVar instanceof t)) ? sVar : sVar instanceof Serializable ? new t(sVar) : new u(sVar);
    }

    public static final int L(Qj.g gVar) {
        Oj.d dVar = Oj.e.f11472a;
        int i10 = gVar.f12957a;
        if (gVar.isEmpty()) {
            throw new IllegalArgumentException("Cannot get random in empty range: " + gVar);
        }
        int i11 = gVar.f12958b;
        if (i11 < Integer.MAX_VALUE) {
            return Oj.e.f11473b.d(i10, i11 + 1);
        }
        if (i10 <= Integer.MIN_VALUE) {
            return Oj.e.f11473b.b();
        }
        return Oj.e.f11473b.d(i10 - 1, i11) + 1;
    }

    public static r M(String... strArr) {
        if (strArr.length % 2 != 0) {
            throw new IllegalArgumentException("Expected alternating header names and values");
        }
        String[] strArr2 = (String[]) strArr.clone();
        int length = strArr2.length;
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            String str = strArr2[i11];
            if (str == null) {
                throw new IllegalArgumentException("Headers cannot be null");
            }
            strArr2[i11] = StringsKt.g2(str).toString();
        }
        int x10 = A0.x(0, strArr2.length - 1, 2);
        if (x10 >= 0) {
            while (true) {
                String str2 = strArr2[i10];
                String str3 = strArr2[i10 + 1];
                h(str2);
                j(str3, str2);
                if (i10 == x10) {
                    break;
                }
                i10 += 2;
            }
        }
        return new r(strArr2);
    }

    public static Ll.g N(String statusLine) {
        int i10;
        String str;
        Intrinsics.d(statusLine, "statusLine");
        boolean m12 = p.m1(statusLine, "HTTP/1.", false);
        B b7 = B.HTTP_1_0;
        if (m12) {
            i10 = 9;
            if (statusLine.length() < 9 || statusLine.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            int charAt = statusLine.charAt(7) - '0';
            if (charAt != 0) {
                if (charAt != 1) {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                b7 = B.HTTP_1_1;
            }
        } else {
            if (!p.m1(statusLine, "ICY ", false)) {
                throw new ProtocolException("Unexpected status line: ".concat(statusLine));
            }
            i10 = 4;
        }
        int i11 = i10 + 3;
        if (statusLine.length() < i11) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
        try {
            String substring = statusLine.substring(i10, i11);
            Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            int parseInt = Integer.parseInt(substring);
            if (statusLine.length() <= i11) {
                str = "";
            } else {
                if (statusLine.charAt(i11) != ' ') {
                    throw new ProtocolException("Unexpected status line: ".concat(statusLine));
                }
                str = statusLine.substring(i10 + 4);
                Intrinsics.c(str, "this as java.lang.String).substring(startIndex)");
            }
            return new Ll.g(b7, parseInt, str);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: ".concat(statusLine));
        }
    }

    public static final String O(Reader reader) {
        StringWriter stringWriter = new StringWriter();
        char[] cArr = new char[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        int read = reader.read(cArr);
        while (read >= 0) {
            stringWriter.write(cArr, 0, read);
            read = reader.read(cArr);
        }
        String stringWriter2 = stringWriter.toString();
        Intrinsics.c(stringWriter2, "toString(...)");
        return stringWriter2;
    }

    public static void P(Ih.c cVar) {
        try {
            GeneratedPluginRegistrant.class.getDeclaredMethod("registerWith", Ih.c.class).invoke(null, cVar);
        } catch (Exception e10) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + cVar + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", e10);
        }
    }

    public static Ja.d Q(Ja.b bVar, String str, List list) {
        Context a2 = ya.o.a();
        Intent G5 = G(a2);
        Ja.d dVar = Ja.d.f8440b;
        if (G5 == null) {
            return dVar;
        }
        Ja.c cVar = new Ja.c();
        try {
            if (a2.bindService(G5, cVar, 1)) {
                try {
                    try {
                        IBinder a10 = cVar.a();
                        if (a10 != null) {
                            Wa.c E02 = Wa.b.E0(a10);
                            Bundle n = kotlin.jvm.internal.k.n(bVar, str, list);
                            if (n != null) {
                                ((Wa.a) E02).E0(n);
                                Intrinsics.j(n, "Successfully sent events to the remote service: ");
                            }
                            dVar = Ja.d.f8439a;
                        }
                        a2.unbindService(cVar);
                        return dVar;
                    } catch (InterruptedException unused) {
                        HashSet hashSet = ya.o.f58431a;
                        a2.unbindService(cVar);
                        return Ja.d.f8441c;
                    }
                } catch (RemoteException unused2) {
                    HashSet hashSet2 = ya.o.f58431a;
                    a2.unbindService(cVar);
                    return Ja.d.f8441c;
                }
            }
            return Ja.d.f8441c;
        } catch (Throwable th2) {
            a2.unbindService(cVar);
            HashSet hashSet3 = ya.o.f58431a;
            throw th2;
        }
    }

    public static void R(final Context context, q qVar, final boolean z5) {
        C4881q X02;
        int i10;
        if (PlatformVersion.isAtLeastQ()) {
            SharedPreferences D10 = D(context);
            if (D10.contains("proxy_retention") && D10.getBoolean("proxy_retention", false) == z5) {
                return;
            }
            Eb.a aVar = qVar.f33142c;
            if (aVar.f4164c.d() >= 241100000) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("proxy_retention", z5);
                n b7 = n.b(aVar.f4163b);
                synchronized (b7) {
                    i10 = b7.f4199a;
                    b7.f4199a = i10 + 1;
                }
                X02 = b7.c(new l(i10, 4, bundle, 0));
            } else {
                X02 = I.X0(new IOException("SERVICE_NOT_AVAILABLE"));
            }
            X02.f(new w(0), new OnSuccessListener() { // from class: com.google.firebase.messaging.u
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    SharedPreferences.Editor edit = Vb.c.D(context).edit();
                    edit.putBoolean("proxy_retention", z5);
                    edit.apply();
                }
            });
        }
    }

    public static void S(Sh.f binaryMessenger, final C4279c c4279c) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Lazy lazy = C4283e.f52015b;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.removeStrongReference", (Sh.n) lazy.getValue(), obj, 3);
        if (c4279c != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.d
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    switch (i10) {
                        case 0:
                            C4279c c4279c2 = c4279c;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            Long l10 = (Long) obj3;
                            long longValue = l10.longValue();
                            try {
                                c4279c2.f();
                                Object e10 = c4279c2.e(longValue);
                                if (e10 instanceof e1) {
                                    ((e1) e10).destroy();
                                }
                                c4279c2.f51997d.remove(l10);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        default:
                            C4279c c4279c3 = c4279c;
                            try {
                                c4279c3.f51995b.clear();
                                c4279c3.f51996c.clear();
                                c4279c3.f51997d.clear();
                                c4279c3.f51999f.clear();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.PigeonInternalInstanceManager.clear", (Sh.n) lazy.getValue(), obj, 3);
        if (c4279c == null) {
            x11.q(null);
        } else {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.d
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    switch (i11) {
                        case 0:
                            C4279c c4279c2 = c4279c;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            Long l10 = (Long) obj3;
                            long longValue = l10.longValue();
                            try {
                                c4279c2.f();
                                Object e10 = c4279c2.e(longValue);
                                if (e10 instanceof e1) {
                                    ((e1) e10).destroy();
                                }
                                c4279c2.f51997d.remove(l10);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        default:
                            C4279c c4279c3 = c4279c;
                            try {
                                c4279c3.f51995b.clear();
                                c4279c3.f51996c.clear();
                                c4279c3.f51997d.clear();
                                c4279c3.f51999f.clear();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                    }
                }
            });
        }
    }

    public static void T(Sh.f binaryMessenger, final B0 b0) {
        Sh.n gVar;
        C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (b0 == null || (c2 = b0.f51991a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getCName", nVar, obj, 3);
        if (b0 != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.a0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i10) {
                        case 0:
                            AbstractC4278b0 abstractC4278b0 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                ((B0) abstractC4278b0).getClass();
                                J10 = kotlin.collections.o.h(dName.getCName());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4278b0 abstractC4278b02 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                ((B0) abstractC4278b02).getClass();
                                J11 = kotlin.collections.o.h(dName2.getDName());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4278b0 abstractC4278b03 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                ((B0) abstractC4278b03).getClass();
                                J12 = kotlin.collections.o.h(dName3.getOName());
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4278b0 abstractC4278b04 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                ((B0) abstractC4278b04).getClass();
                                J13 = kotlin.collections.o.h(dName4.getUName());
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getDName", nVar, obj, 3);
        if (b0 != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.a0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i11) {
                        case 0:
                            AbstractC4278b0 abstractC4278b0 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                ((B0) abstractC4278b0).getClass();
                                J10 = kotlin.collections.o.h(dName.getCName());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4278b0 abstractC4278b02 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                ((B0) abstractC4278b02).getClass();
                                J11 = kotlin.collections.o.h(dName2.getDName());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4278b0 abstractC4278b03 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                ((B0) abstractC4278b03).getClass();
                                J12 = kotlin.collections.o.h(dName3.getOName());
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4278b0 abstractC4278b04 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                ((B0) abstractC4278b04).getClass();
                                J13 = kotlin.collections.o.h(dName4.getUName());
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getOName", nVar, obj, 3);
        if (b0 != null) {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.a0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i12) {
                        case 0:
                            AbstractC4278b0 abstractC4278b0 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                ((B0) abstractC4278b0).getClass();
                                J10 = kotlin.collections.o.h(dName.getCName());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4278b0 abstractC4278b02 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                ((B0) abstractC4278b02).getClass();
                                J11 = kotlin.collections.o.h(dName2.getDName());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4278b0 abstractC4278b03 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                ((B0) abstractC4278b03).getClass();
                                J12 = kotlin.collections.o.h(dName3.getOName());
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4278b0 abstractC4278b04 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                ((B0) abstractC4278b04).getClass();
                                J13 = kotlin.collections.o.h(dName4.getUName());
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.SslCertificateDName.getUName", nVar, obj, 3);
        if (b0 == null) {
            x13.q(null);
        } else {
            final int i13 = 3;
            x13.q(new Sh.b() { // from class: mi.a0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    switch (i13) {
                        case 0:
                            AbstractC4278b0 abstractC4278b0 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName = (SslCertificate.DName) obj3;
                            try {
                                ((B0) abstractC4278b0).getClass();
                                J10 = kotlin.collections.o.h(dName.getCName());
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4278b0 abstractC4278b02 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName2 = (SslCertificate.DName) obj4;
                            try {
                                ((B0) abstractC4278b02).getClass();
                                J11 = kotlin.collections.o.h(dName2.getDName());
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4278b0 abstractC4278b03 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj5 = ((List) obj2).get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName3 = (SslCertificate.DName) obj5;
                            try {
                                ((B0) abstractC4278b03).getClass();
                                J12 = kotlin.collections.o.h(dName3.getOName());
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        default:
                            AbstractC4278b0 abstractC4278b04 = b0;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj6 = ((List) obj2).get(0);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type android.net.http.SslCertificate.DName");
                            SslCertificate.DName dName4 = (SslCertificate.DName) obj6;
                            try {
                                ((B0) abstractC4278b04).getClass();
                                J13 = kotlin.collections.o.h(dName4.getUName());
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                    }
                }
            });
        }
    }

    public static final String U(String str) {
        Intrinsics.d(str, "<this>");
        int i10 = 0;
        int i11 = -1;
        if (!StringsKt.w1(str, ":", false)) {
            try {
                String ascii = IDN.toASCII(str);
                Intrinsics.c(ascii, "toASCII(host)");
                Locale US = Locale.US;
                Intrinsics.c(US, "US");
                String lowerCase = ascii.toLowerCase(US);
                Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                if (lowerCase.length() == 0) {
                    return null;
                }
                int length = lowerCase.length();
                for (int i12 = 0; i12 < length; i12++) {
                    char charAt = lowerCase.charAt(i12);
                    if (Intrinsics.e(charAt, 31) <= 0 || Intrinsics.e(charAt, 127) >= 0 || StringsKt.D1(" #%/:?@[\\]", charAt, 0, 6) != -1) {
                        return null;
                    }
                }
                return lowerCase;
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        InetAddress q5 = (p.m1(str, "[", false) && p.d1(str, "]", false)) ? q(1, str.length() - 1, str) : q(0, str.length(), str);
        if (q5 == null) {
            return null;
        }
        byte[] address = q5.getAddress();
        if (address.length != 16) {
            if (address.length == 4) {
                return q5.getHostAddress();
            }
            throw new AssertionError(Rh.C.i('\'', "Invalid IPv6 address: '", str));
        }
        int i13 = 0;
        int i14 = 0;
        while (i13 < address.length) {
            int i15 = i13;
            while (i15 < 16 && address[i15] == 0 && address[i15 + 1] == 0) {
                i15 += 2;
            }
            int i16 = i15 - i13;
            if (i16 > i14 && i16 >= 4) {
                i11 = i13;
                i14 = i16;
            }
            i13 = i15 + 2;
        }
        C1019j c1019j = new C1019j();
        while (i10 < address.length) {
            if (i10 == i11) {
                c1019j.v(58);
                i10 += i14;
                if (i10 == 16) {
                    c1019j.v(58);
                }
            } else {
                if (i10 > 0) {
                    c1019j.v(58);
                }
                byte b7 = address[i10];
                byte[] bArr = Hl.b.f6703a;
                c1019j.T(((b7 & 255) << 8) | (address[i10 + 1] & 255));
                i10 += 2;
            }
        }
        return c1019j.m();
    }

    public static boolean V(View view, ni.b bVar) {
        if (view != null) {
            if (bVar.a(view)) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    if (V(viewGroup.getChildAt(i10), bVar)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final boolean W(String str, Function0 function0) {
        try {
            boolean booleanValue = ((Boolean) function0.invoke()).booleanValue();
            if (!booleanValue && str != null) {
                Log.e("ReflectionGuard", str);
            }
            return booleanValue;
        } catch (ClassNotFoundException unused) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: ".concat(str));
            return false;
        } catch (NoSuchMethodException unused2) {
            if (str == null) {
                str = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: ".concat(str));
            return false;
        }
    }

    public static final void X(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i10) {
        if (i10 < 0 || byteBuffer2.remaining() < i10 || byteBuffer3.remaining() < i10 || byteBuffer.remaining() < i10) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static final byte[] Y(int i10, int i11, int i12, byte[] bArr, byte[] bArr2) {
        if (i12 < 0 || bArr.length - i12 < i10 || bArr2.length - i12 < i11) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        byte[] bArr3 = new byte[i12];
        for (int i13 = 0; i13 < i12; i13++) {
            bArr3[i13] = (byte) (bArr[i13 + i10] ^ bArr2[i13 + i11]);
        }
        return bArr3;
    }

    public static final byte[] Z(byte[] bArr, byte[] bArr2) {
        if (bArr.length == bArr2.length) {
            return Y(0, 0, bArr.length, bArr, bArr2);
        }
        throw new IllegalArgumentException("The lengths of x and y should match.");
    }

    public static final Oj.f a(long j10) {
        int i10 = (int) j10;
        int i11 = (int) (j10 >> 32);
        int i12 = ~i10;
        int i13 = (i10 << 10) ^ (i11 >>> 4);
        Oj.f fVar = new Oj.f();
        fVar.f11474c = i10;
        fVar.f11475d = i11;
        fVar.f11476e = 0;
        fVar.f11477f = 0;
        fVar.f11478g = i12;
        fVar.f11479h = i13;
        fVar.g();
        for (int i14 = 0; i14 < 64; i14++) {
            fVar.b();
        }
        return fVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00b0, code lost:
    
        if (r2 == null) goto L61;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized java.lang.ClassLoader a0() {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vb.c.a0():java.lang.ClassLoader");
    }

    public static final ExecutorService b(boolean z5) {
        ExecutorService newFixedThreadPool = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new ThreadFactoryC0636c(z5));
        Intrinsics.c(newFixedThreadPool, "newFixedThreadPool(...)");
        return newFixedThreadPool;
    }

    public static void c(Context context, String str) {
        try {
            jc.l lVar = new jc.l(context, str);
            if (kc.e.f50647b != null) {
                kc.e.f50647b.N0(ObjectWrapper.wrap(context), str);
            } else {
                kc.e.f50648c.add(lVar);
            }
        } catch (RemoteException e10) {
            Log.e("c", "Failed to add internal usage attribution id.", e10);
        }
    }

    public static final String d(Comparable comparable, Comparable comparable2) {
        return "Random range is empty: [" + comparable + ", " + comparable2 + ").";
    }

    public static void e(Context context, InterfaceC4434a interfaceC4434a) {
        Rect rect;
        H0 _windowInsetsCompat;
        Activity w6 = w(context);
        if (w6 != null) {
            I4.o.f7505a.getClass();
            I4.m mVar = I4.n.f7504b;
            int i10 = I4.p.f7506b;
            mVar.getClass();
            int i11 = I4.p.f7506b;
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 30) {
                rect = M4.a.d(w6);
            } else {
                Object systemService = w6.getSystemService("window");
                Intrinsics.b(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                Display display = ((WindowManager) systemService).getDefaultDisplay();
                Intrinsics.c(display, "display");
                Point point = new Point();
                Zl.b.z(display, point);
                rect = new Rect(0, 0, point.x, point.y);
            }
            if (i12 < 30) {
                _windowInsetsCompat = (i12 >= 36 ? new u0() : i12 >= 35 ? new t0() : i12 >= 34 ? new s0() : i12 >= 31 ? new r0() : i12 >= 30 ? new q0() : i12 >= 29 ? new p0() : new n0()).b();
                Intrinsics.c(_windowInsetsCompat, "{\n            WindowInse…ilder().build()\n        }");
            } else {
                if (i12 < 30) {
                    throw new Exception("Incompatible SDK version");
                }
                _windowInsetsCompat = M4.a.f10145a.b(w6);
            }
            int i13 = rect.left;
            int i14 = rect.top;
            int i15 = rect.right;
            int i16 = rect.bottom;
            if (i13 > i15) {
                throw new IllegalArgumentException(j0.f.g(i13, "Left must be less than or equal to right, left: ", i15, ", right: ").toString());
            }
            if (i14 > i16) {
                throw new IllegalArgumentException(j0.f.g(i14, "top must be less than or equal to bottom, top: ", i16, ", bottom: ").toString());
            }
            Intrinsics.d(_windowInsetsCompat, "_windowInsetsCompat");
            ((Ih.c) interfaceC4434a).f8088a.updateDisplayMetrics(0, new Rect(i13, i14, i15, i16).width(), new Rect(i13, i14, i15, i16).height(), context.getResources().getDisplayMetrics().density);
        }
    }

    public static final void f(fl.y yVar, Throwable th2) {
        CancellationException cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
        if (cancellationException == null) {
            cancellationException = kotlin.jvm.internal.k.a("Channel was consumed, consumer had failed", th2);
        }
        yVar.b(cancellationException);
    }

    public static void g(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException(Rh.C.m(obj2, "null key in entry: null="));
        }
        if (obj2 == null) {
            throw new NullPointerException(Rh.C.q("null value in entry: ", "=null", obj));
        }
    }

    public static void h(String str) {
        if (str.length() <= 0) {
            throw new IllegalArgumentException("name is empty");
        }
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if ('!' > charAt || charAt >= 127) {
                throw new IllegalArgumentException(Hl.b.i("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i10), str).toString());
            }
        }
    }

    public static void i(int i10, String str) {
        if (i10 >= 0) {
            return;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + i10);
    }

    public static void j(String str, String str2) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            char charAt = str.charAt(i10);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(Hl.b.i("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i10), str2));
                sb2.append(Hl.b.q(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb2.toString().toString());
            }
        }
    }

    public static final int k(InterfaceC4645c interfaceC4645c, String str) {
        Intrinsics.d(interfaceC4645c, "<this>");
        int l10 = l(interfaceC4645c, str);
        if (l10 >= 0) {
            return l10;
        }
        int l11 = l(interfaceC4645c, "`" + str + '`');
        if (l11 >= 0) {
            return l11;
        }
        return -1;
    }

    public static final int l(InterfaceC4645c interfaceC4645c, String name) {
        Intrinsics.d(interfaceC4645c, "<this>");
        Intrinsics.d(name, "name");
        int columnCount = interfaceC4645c.getColumnCount();
        for (int i10 = 0; i10 < columnCount; i10++) {
            if (Intrinsics.areEqual(name, interfaceC4645c.getColumnName(i10))) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object m(H h6, Function1 function1, Continuation continuation) {
        if ((!h6.inCompatibilityMode() || !h6.isOpenInternal$room_runtime() || !h6.inTransaction()) && continuation.getContext().get(J.f22379a) != null) {
            C0229b c0229b = new C0229b((Object) function1, (Continuation) (0 == true ? 1 : 0), 27);
            O o3 = (O) continuation.getContext().get(O.f22386b);
            Aj.g gVar = o3 != null ? o3.f22387a : null;
            if (gVar != null) {
                return dl.J.C(gVar, c0229b, continuation);
            }
            C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
            c3056n.s();
            try {
                h6.getTransactionExecutor().execute(new Ac.d(5, c3056n, h6, c0229b, false));
            } catch (RejectedExecutionException e10) {
                c3056n.a(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
            }
            Object r5 = c3056n.r();
            h.getCOROUTINE_SUSPENDED();
            return r5;
        }
        return function1.invoke(continuation);
    }

    public static byte[] n(byte[]... bArr) {
        int i10 = 0;
        for (byte[] bArr2 : bArr) {
            if (i10 > Integer.MAX_VALUE - bArr2.length) {
                throw new GeneralSecurityException("exceeded size limit");
            }
            i10 += bArr2.length;
        }
        byte[] bArr3 = new byte[i10];
        int i11 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, i11, bArr4.length);
            i11 += bArr4.length;
        }
        return bArr3;
    }

    public static AccessToken o(JSONObject jSONObject) {
        if (jSONObject.getInt("version") > 1) {
            throw new ya.i("Unknown AccessToken serialization format.");
        }
        String token = jSONObject.getString("token");
        Date date = new Date(jSONObject.getLong("expires_at"));
        JSONArray permissionsArray = jSONObject.getJSONArray("permissions");
        JSONArray declinedPermissionsArray = jSONObject.getJSONArray("declined_permissions");
        JSONArray optJSONArray = jSONObject.optJSONArray("expired_permissions");
        Date date2 = new Date(jSONObject.getLong("last_refresh"));
        String string = jSONObject.getString("source");
        Intrinsics.c(string, "jsonObject.getString(SOURCE_KEY)");
        EnumC5330d valueOf = EnumC5330d.valueOf(string);
        String applicationId = jSONObject.getString("application_id");
        String userId = jSONObject.getString(ChatNotification.USER);
        Date date3 = new Date(jSONObject.optLong("data_access_expiration_time", 0L));
        String optString = jSONObject.optString("graph_domain", null);
        Intrinsics.c(token, "token");
        Intrinsics.c(applicationId, "applicationId");
        Intrinsics.c(userId, "userId");
        Intrinsics.c(permissionsArray, "permissionsArray");
        ArrayList o02 = y.o0(permissionsArray);
        Intrinsics.c(declinedPermissionsArray, "declinedPermissionsArray");
        return new AccessToken(token, applicationId, userId, o02, y.o0(declinedPermissionsArray), optJSONArray == null ? new ArrayList() : y.o0(optJSONArray), valueOf, date, date2, date3, optString);
    }

    public static final File p(Context context, String fileName) {
        Intrinsics.d(fileName, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), "datastore/".concat(fileName));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.net.InetAddress q(int r17, int r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Vb.c.q(int, int, java.lang.String):java.net.InetAddress");
    }

    public static boolean r(Method method, InterfaceC0848d clazz) {
        Intrinsics.d(clazz, "clazz");
        return method.getReturnType().equals(A2.k.A(clazz));
    }

    public static BigDecimal s(double d7) {
        return BigDecimal.valueOf(d7).setScale(6, RoundingMode.DOWN);
    }

    public static final boolean t(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr2 == null || bArr.length != bArr2.length) {
            return false;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            i10 |= bArr[i11] ^ bArr2[i11];
        }
        return i10 == 0;
    }

    public static final void u(BufferedReader bufferedReader, Function1 function1) {
        try {
            Iterator it = ((C1208a) al.m.b2(new al.r(3, bufferedReader))).iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            Unit unit = Unit.INSTANCE;
            bufferedReader.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                y.A(bufferedReader, th2);
                throw th3;
            }
        }
    }

    public static final W4.i v(W4.o oVar) {
        Intrinsics.d(oVar, "<this>");
        return new W4.i(oVar.f17583a, oVar.f17600t);
    }

    public static Activity w(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return w(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static final int x(InterfaceC4645c stmt, String str) {
        Intrinsics.d(stmt, "stmt");
        int k10 = k(stmt, str);
        if (k10 >= 0) {
            return k10;
        }
        int columnCount = stmt.getColumnCount();
        ArrayList arrayList = new ArrayList(columnCount);
        for (int i10 = 0; i10 < columnCount; i10++) {
            arrayList.add(stmt.getColumnName(i10));
        }
        throw new IllegalArgumentException("Column '" + str + "' does not exist. Available columns: [" + CollectionsKt.T(arrayList, null, null, null, null, 63) + ']');
    }

    public static AccessToken y() {
        return C5329c.f58398f.a().f58402c;
    }

    public static Date z(String str) {
        try {
            return new Date(y.u0(str));
        } catch (IllegalArgumentException unused) {
            throw new IllegalArgumentException(Rh.C.p("timestamp is not ISO format ", str));
        }
    }
}
