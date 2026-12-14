package P4;

import Em.X;
import G0.C0398g;
import Gl.N;
import I2.Y;
import O4.C0635b;
import Rd.A0;
import Vl.AbstractC1010a;
import Vl.C1022m;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.SQLException;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.HttpAuthHandler;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.adjust.sdk.Constants;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.google.common.util.concurrent.ListenableFuture;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.talabat.R;
import i2.C3655b;
import j$.net.URLDecoder;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SimpleTimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import md.AbstractC4242s;
import md.C4231g;
import mi.C4322y;
import mi.f1;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONTokener;
import q4.InterfaceC4643a;
import q4.InterfaceC4645c;
import xe.C5200d;

/* loaded from: classes.dex */
public abstract class y {

    /* renamed from: b, reason: collision with root package name */
    public static int f12341b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static long f12342c = -1;

    /* renamed from: d, reason: collision with root package name */
    public static long f12343d = -1;

    /* renamed from: e, reason: collision with root package name */
    public static long f12344e = -1;

    /* renamed from: f, reason: collision with root package name */
    public static String f12345f = "";

    /* renamed from: g, reason: collision with root package name */
    public static String f12346g = "";

    /* renamed from: h, reason: collision with root package name */
    public static String f12347h = "NoCarrier";

    /* renamed from: i, reason: collision with root package name */
    public static String f12348i = "";

    /* renamed from: j, reason: collision with root package name */
    public static Locale f12349j;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12350a;

    public /* synthetic */ y(int i10) {
        this.f12350a = i10;
    }

    public static final void A(Closeable closeable, Throwable th2) {
        if (closeable != null) {
            if (th2 == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th3) {
                kotlin.jvm.internal.k.i(th2, th3);
            }
        }
    }

    public static C3655b A0(MappedByteBuffer mappedByteBuffer) {
        long j10;
        ByteBuffer duplicate = mappedByteBuffer.duplicate();
        duplicate.order(ByteOrder.BIG_ENDIAN);
        duplicate.position(duplicate.position() + 4);
        int i10 = duplicate.getShort() & 65535;
        if (i10 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        duplicate.position(duplicate.position() + 6);
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                j10 = -1;
                break;
            }
            int i12 = duplicate.getInt();
            duplicate.position(duplicate.position() + 4);
            j10 = duplicate.getInt() & 4294967295L;
            duplicate.position(duplicate.position() + 4);
            if (1835365473 == i12) {
                break;
            }
            i11++;
        }
        if (j10 != -1) {
            duplicate.position(duplicate.position() + ((int) (j10 - duplicate.position())));
            duplicate.position(duplicate.position() + 12);
            long j11 = duplicate.getInt() & 4294967295L;
            for (int i13 = 0; i13 < j11; i13++) {
                int i14 = duplicate.getInt();
                long j12 = duplicate.getInt() & 4294967295L;
                duplicate.getInt();
                if (1164798569 == i14 || 1701669481 == i14) {
                    duplicate.position((int) (j12 + j10));
                    C3655b c3655b = new C3655b();
                    duplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int position = duplicate.position() + duplicate.getInt(duplicate.position());
                    c3655b.f46662d = duplicate;
                    c3655b.f46659a = position;
                    int i15 = position - duplicate.getInt(position);
                    c3655b.f46660b = i15;
                    c3655b.f46661c = ((ByteBuffer) c3655b.f46662d).getShort(i15);
                    return c3655b;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    public static final void B(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    public static final HashMap B0(Parcel parcel) {
        int readInt = parcel.readInt();
        if (readInt < 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        if (readInt > 0) {
            int i10 = 0;
            do {
                i10++;
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                if (readString != null && readString2 != null) {
                    hashMap.put(readString, readString2);
                }
            } while (i10 < readInt);
        }
        return hashMap;
    }

    public static final String C(String str) {
        return l0(str) ? "" : str;
    }

    public static final String C0(InputStream inputStream) {
        BufferedInputStream bufferedInputStream;
        Throwable th2;
        InputStreamReader inputStreamReader;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                inputStreamReader = new InputStreamReader(bufferedInputStream);
                try {
                    StringBuilder sb2 = new StringBuilder();
                    char[] cArr = new char[2048];
                    while (true) {
                        int read = inputStreamReader.read(cArr);
                        if (read == -1) {
                            String sb3 = sb2.toString();
                            Intrinsics.c(sb3, "{\n      bufferedInputStream = BufferedInputStream(inputStream)\n      reader = InputStreamReader(bufferedInputStream)\n      val stringBuilder = StringBuilder()\n      val bufferSize = 1024 * 2\n      val buffer = CharArray(bufferSize)\n      var n = 0\n      while (reader.read(buffer).also { n = it } != -1) {\n        stringBuilder.append(buffer, 0, n)\n      }\n      stringBuilder.toString()\n    }");
                            B(bufferedInputStream);
                            B(inputStreamReader);
                            return sb3;
                        }
                        sb2.append(cArr, 0, read);
                    }
                } catch (Throwable th3) {
                    th2 = th3;
                    B(bufferedInputStream);
                    B(inputStreamReader);
                    throw th2;
                }
            } catch (Throwable th4) {
                th2 = th4;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            bufferedInputStream = null;
            th2 = th5;
            inputStreamReader = null;
        }
    }

    public static int D(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static fh.k D0(SharedPreferences sharedPreferences, String str, fh.j jVar) {
        return sharedPreferences.edit().putString("client_id", str).commit() ? new fh.k(jVar) : new fh.k(fh.j.f44750f, new IllegalStateException("Restoring the client ID backup failed"));
    }

    public static void E(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            JSONObject optJSONObject = jSONObject.optJSONObject(key);
            if (optJSONObject != null) {
                String k10 = optJSONObject.optString("k");
                String v10 = optJSONObject.optString("v");
                Intrinsics.c(k10, "k");
                if (k10.length() != 0) {
                    CopyOnWriteArraySet copyOnWriteArraySet = Aa.b.f705d;
                    Intrinsics.c(key, "key");
                    List Q12 = StringsKt.Q1(k10, new String[]{","}, 0, 6);
                    Intrinsics.c(v10, "v");
                    copyOnWriteArraySet.add(new Aa.b(key, v10, Q12));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void E0(org.json.JSONObject r11, android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P4.y.E0(org.json.JSONObject, android.content.Context):void");
    }

    public static final ArrayList F(JSONArray jSONArray) {
        try {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            if (length > 0) {
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    String string = jSONArray.getString(i10);
                    Intrinsics.c(string, "jsonArray.getString(i)");
                    arrayList.add(string);
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    public static void F0(Sh.f binaryMessenger, final C4322y c4322y) {
        Sh.n gVar;
        Gl.C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (c4322y == null || (c2 = c4322y.f51966a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.useHttpAuthUsernamePassword", nVar, obj, 3);
        if (c4322y != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.T
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i10) {
                        case 0:
                            U u = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj3;
                            try {
                                ((C4322y) u).getClass();
                                J10 = kotlin.collections.o.h(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            U u6 = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj4;
                            try {
                                ((C4322y) u6).getClass();
                                httpAuthHandler2.cancel();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        default:
                            U u10 = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj5;
                            Object obj6 = list.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj6;
                            Object obj7 = list.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                ((C4322y) u10).getClass();
                                httpAuthHandler3.proceed(str, str2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.cancel", nVar, obj, 3);
        if (c4322y != null) {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: mi.T
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i11) {
                        case 0:
                            U u = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj3;
                            try {
                                ((C4322y) u).getClass();
                                J10 = kotlin.collections.o.h(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            U u6 = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj4;
                            try {
                                ((C4322y) u6).getClass();
                                httpAuthHandler2.cancel();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        default:
                            U u10 = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj5;
                            Object obj6 = list.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj6;
                            Object obj7 = list.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                ((C4322y) u10).getClass();
                                httpAuthHandler3.proceed(str, str2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.HttpAuthHandler.proceed", nVar, obj, 3);
        if (c4322y == null) {
            x12.q(null);
        } else {
            final int i12 = 2;
            x12.q(new Sh.b() { // from class: mi.T
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    switch (i12) {
                        case 0:
                            U u = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler = (HttpAuthHandler) obj3;
                            try {
                                ((C4322y) u).getClass();
                                J10 = kotlin.collections.o.h(Boolean.valueOf(httpAuthHandler.useHttpAuthUsernamePassword()));
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            U u6 = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj4 = ((List) obj2).get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler2 = (HttpAuthHandler) obj4;
                            try {
                                ((C4322y) u6).getClass();
                                httpAuthHandler2.cancel();
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        default:
                            U u10 = c4322y;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj5 = list.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.HttpAuthHandler");
                            HttpAuthHandler httpAuthHandler3 = (HttpAuthHandler) obj5;
                            Object obj6 = list.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj6;
                            Object obj7 = list.get(2);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) obj7;
                            try {
                                ((C4322y) u10).getClass();
                                httpAuthHandler3.proceed(str, str2);
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                    }
                }
            });
        }
    }

    public static final HashMap G(JSONObject jsonObject) {
        int length;
        Intrinsics.d(jsonObject, "jsonObject");
        HashMap hashMap = new HashMap();
        JSONArray names = jsonObject.names();
        if (names != null && (length = names.length()) > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                try {
                    String string = names.getString(i10);
                    Intrinsics.c(string, "keys.getString(i)");
                    Object value = jsonObject.get(string);
                    if (value instanceof JSONObject) {
                        value = G((JSONObject) value);
                    }
                    Intrinsics.c(value, "value");
                    hashMap.put(string, value);
                } catch (JSONException unused) {
                }
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        return hashMap;
    }

    public static void G0(Sh.f binaryMessenger, final f1 f1Var) {
        Sh.n gVar;
        Gl.C c2;
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        if (f1Var == null || (c2 = f1Var.f52067a) == null || (gVar = c2.e()) == null) {
            gVar = new defpackage.g(9);
        }
        Sh.n nVar = gVar;
        Object obj = null;
        X x10 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.pigeon_defaultConstructor", nVar, obj, 3);
        if (f1Var != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i10) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x10.q(null);
        }
        X x11 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.settings", nVar, obj, 3);
        if (f1Var != null) {
            final int i11 = 2;
            x11.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i11) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x11.q(null);
        }
        X x12 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadData", nVar, obj, 3);
        if (f1Var != null) {
            final int i12 = 6;
            x12.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i12) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x12.q(null);
        }
        X x13 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadDataWithBaseUrl", nVar, obj, 3);
        if (f1Var != null) {
            final int i13 = 7;
            x13.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i13) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x13.q(null);
        }
        X x14 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.loadUrl", nVar, obj, 3);
        if (f1Var != null) {
            final int i14 = 8;
            x14.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i14) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x14.q(null);
        }
        X x15 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.postUrl", nVar, obj, 3);
        if (f1Var != null) {
            final int i15 = 9;
            x15.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i15) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x15.q(null);
        }
        X x16 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getUrl", nVar, obj, 3);
        if (f1Var != null) {
            final int i16 = 10;
            x16.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i16) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x16.q(null);
        }
        X x17 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoBack", nVar, obj, 3);
        if (f1Var != null) {
            final int i17 = 12;
            x17.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i17) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x17.q(null);
        }
        X x18 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.canGoForward", nVar, obj, 3);
        if (f1Var != null) {
            final int i18 = 13;
            x18.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i18) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x18.q(null);
        }
        X x19 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goBack", nVar, obj, 3);
        if (f1Var != null) {
            final int i19 = 14;
            x19.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i19) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x19.q(null);
        }
        X x20 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.goForward", nVar, obj, 3);
        if (f1Var != null) {
            final int i20 = 11;
            x20.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i20) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x20.q(null);
        }
        X x21 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.reload", nVar, obj, 3);
        if (f1Var != null) {
            final int i21 = 15;
            x21.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i21) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x21.q(null);
        }
        X x22 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.clearCache", nVar, obj, 3);
        if (f1Var != null) {
            final int i22 = 16;
            x22.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i22) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x22.q(null);
        }
        X x23 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.evaluateJavascript", nVar, obj, 3);
        if (f1Var != null) {
            final int i23 = 17;
            x23.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i23) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x23.q(null);
        }
        X x24 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.getTitle", nVar, obj, 3);
        if (f1Var != null) {
            final int i24 = 18;
            x24.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i24) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x24.q(null);
        }
        X x25 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebContentsDebuggingEnabled", nVar, obj, 3);
        if (f1Var != null) {
            final int i25 = 19;
            x25.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i25) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x25.q(null);
        }
        X x26 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebViewClient", nVar, obj, 3);
        if (f1Var != null) {
            final int i26 = 20;
            x26.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i26) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x26.q(null);
        }
        X x27 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.addJavaScriptChannel", nVar, obj, 3);
        if (f1Var != null) {
            final int i27 = 21;
            x27.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i27) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x27.q(null);
        }
        X x28 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.removeJavaScriptChannel", nVar, obj, 3);
        if (f1Var != null) {
            final int i28 = 22;
            x28.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i28) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x28.q(null);
        }
        X x29 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setDownloadListener", nVar, obj, 3);
        if (f1Var != null) {
            final int i29 = 1;
            x29.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i29) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x29.q(null);
        }
        X x30 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setWebChromeClient", nVar, obj, 3);
        if (f1Var != null) {
            final int i30 = 3;
            x30.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i30) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x30.q(null);
        }
        X x31 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.setBackgroundColor", nVar, obj, 3);
        if (f1Var != null) {
            final int i31 = 4;
            x31.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i31) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        } else {
            x31.q(null);
        }
        X x32 = new X(binaryMessenger, "dev.flutter.pigeon.webview_flutter_android.WebView.destroy", nVar, obj, 3);
        if (f1Var == null) {
            x32.q(null);
        } else {
            final int i32 = 5;
            x32.q(new Sh.b() { // from class: mi.s0
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List J10;
                    List J11;
                    List J12;
                    List J13;
                    List J14;
                    List J15;
                    List J16;
                    List J17;
                    List J18;
                    List J19;
                    List J20;
                    List J21;
                    List J22;
                    List J23;
                    List J24;
                    List J25;
                    List J26;
                    List J27;
                    List J28;
                    List J29;
                    List J30;
                    List J31;
                    switch (i32) {
                        case 0:
                            AbstractC4313t0 abstractC4313t0 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj3 = ((List) obj2).get(0);
                            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Long");
                            long longValue = ((Long) obj3).longValue();
                            try {
                                C4279c c4279c = (C4279c) ((f1) abstractC4313t0).f52067a.f5825c;
                                f1 f1Var2 = (f1) abstractC4313t0;
                                C0398g c0398g = new C0398g(11, (byte) 0);
                                DisplayManager displayManager = (DisplayManager) ((Context) f1Var2.f52067a.f5827e).getSystemService("display");
                                c0398g.p(displayManager);
                                e1 e1Var = new e1(f1Var2);
                                c0398g.o(displayManager);
                                c4279c.a(longValue, e1Var);
                                J10 = kotlin.collections.o.h(null);
                            } catch (Throwable th2) {
                                J10 = Zl.b.J(th2);
                            }
                            j10.k(J10);
                            break;
                        case 1:
                            AbstractC4313t0 abstractC4313t02 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list = (List) obj2;
                            Object obj4 = list.get(0);
                            Intrinsics.b(obj4, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView = (WebView) obj4;
                            DownloadListener downloadListener = (DownloadListener) list.get(1);
                            try {
                                ((f1) abstractC4313t02).getClass();
                                webView.setDownloadListener(downloadListener);
                                J11 = kotlin.collections.o.h(null);
                            } catch (Throwable th3) {
                                J11 = Zl.b.J(th3);
                            }
                            j10.k(J11);
                            break;
                        case 2:
                            AbstractC4313t0 abstractC4313t03 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list2 = (List) obj2;
                            Object obj5 = list2.get(0);
                            Intrinsics.b(obj5, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView2 = (WebView) obj5;
                            Object obj6 = list2.get(1);
                            Intrinsics.b(obj6, "null cannot be cast to non-null type kotlin.Long");
                            try {
                                ((C4279c) ((f1) abstractC4313t03).f52067a.f5825c).a(((Long) obj6).longValue(), webView2.getSettings());
                                J12 = kotlin.collections.o.h(null);
                            } catch (Throwable th4) {
                                J12 = Zl.b.J(th4);
                            }
                            j10.k(J12);
                            break;
                        case 3:
                            AbstractC4313t0 abstractC4313t04 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list3 = (List) obj2;
                            Object obj7 = list3.get(0);
                            Intrinsics.b(obj7, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView3 = (WebView) obj7;
                            M0 m02 = (M0) list3.get(1);
                            try {
                                ((f1) abstractC4313t04).getClass();
                                webView3.setWebChromeClient(m02);
                                J13 = kotlin.collections.o.h(null);
                            } catch (Throwable th5) {
                                J13 = Zl.b.J(th5);
                            }
                            j10.k(J13);
                            break;
                        case 4:
                            AbstractC4313t0 abstractC4313t05 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list4 = (List) obj2;
                            Object obj8 = list4.get(0);
                            Intrinsics.b(obj8, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView4 = (WebView) obj8;
                            Object obj9 = list4.get(1);
                            Intrinsics.b(obj9, "null cannot be cast to non-null type kotlin.Long");
                            long longValue2 = ((Long) obj9).longValue();
                            try {
                                ((f1) abstractC4313t05).getClass();
                                webView4.setBackgroundColor((int) longValue2);
                                J14 = kotlin.collections.o.h(null);
                            } catch (Throwable th6) {
                                J14 = Zl.b.J(th6);
                            }
                            j10.k(J14);
                            break;
                        case 5:
                            AbstractC4313t0 abstractC4313t06 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj10 = ((List) obj2).get(0);
                            Intrinsics.b(obj10, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView5 = (WebView) obj10;
                            try {
                                ((f1) abstractC4313t06).getClass();
                                webView5.destroy();
                                J15 = kotlin.collections.o.h(null);
                            } catch (Throwable th7) {
                                J15 = Zl.b.J(th7);
                            }
                            j10.k(J15);
                            break;
                        case 6:
                            AbstractC4313t0 abstractC4313t07 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list5 = (List) obj2;
                            Object obj11 = list5.get(0);
                            Intrinsics.b(obj11, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView6 = (WebView) obj11;
                            Object obj12 = list5.get(1);
                            Intrinsics.b(obj12, "null cannot be cast to non-null type kotlin.String");
                            String str = (String) obj12;
                            String str2 = (String) list5.get(2);
                            String str3 = (String) list5.get(3);
                            try {
                                ((f1) abstractC4313t07).getClass();
                                webView6.loadData(str, str2, str3);
                                J16 = kotlin.collections.o.h(null);
                            } catch (Throwable th8) {
                                J16 = Zl.b.J(th8);
                            }
                            j10.k(J16);
                            break;
                        case 7:
                            AbstractC4313t0 abstractC4313t08 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list6 = (List) obj2;
                            Object obj13 = list6.get(0);
                            Intrinsics.b(obj13, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView7 = (WebView) obj13;
                            String str4 = (String) list6.get(1);
                            Object obj14 = list6.get(2);
                            Intrinsics.b(obj14, "null cannot be cast to non-null type kotlin.String");
                            String str5 = (String) obj14;
                            String str6 = (String) list6.get(3);
                            String str7 = (String) list6.get(4);
                            String str8 = (String) list6.get(5);
                            try {
                                ((f1) abstractC4313t08).getClass();
                                webView7.loadDataWithBaseURL(str4, str5, str6, str7, str8);
                                J17 = kotlin.collections.o.h(null);
                            } catch (Throwable th9) {
                                J17 = Zl.b.J(th9);
                            }
                            j10.k(J17);
                            break;
                        case 8:
                            AbstractC4313t0 abstractC4313t09 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list7 = (List) obj2;
                            Object obj15 = list7.get(0);
                            Intrinsics.b(obj15, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView8 = (WebView) obj15;
                            Object obj16 = list7.get(1);
                            Intrinsics.b(obj16, "null cannot be cast to non-null type kotlin.String");
                            String str9 = (String) obj16;
                            Object obj17 = list7.get(2);
                            Intrinsics.b(obj17, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                            Map<String, String> map = (Map) obj17;
                            try {
                                ((f1) abstractC4313t09).getClass();
                                webView8.loadUrl(str9, map);
                                J18 = kotlin.collections.o.h(null);
                            } catch (Throwable th10) {
                                J18 = Zl.b.J(th10);
                            }
                            j10.k(J18);
                            break;
                        case 9:
                            AbstractC4313t0 abstractC4313t010 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list8 = (List) obj2;
                            Object obj18 = list8.get(0);
                            Intrinsics.b(obj18, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView9 = (WebView) obj18;
                            Object obj19 = list8.get(1);
                            Intrinsics.b(obj19, "null cannot be cast to non-null type kotlin.String");
                            String str10 = (String) obj19;
                            Object obj20 = list8.get(2);
                            Intrinsics.b(obj20, "null cannot be cast to non-null type kotlin.ByteArray");
                            byte[] bArr = (byte[]) obj20;
                            try {
                                ((f1) abstractC4313t010).getClass();
                                webView9.postUrl(str10, bArr);
                                J19 = kotlin.collections.o.h(null);
                            } catch (Throwable th11) {
                                J19 = Zl.b.J(th11);
                            }
                            j10.k(J19);
                            break;
                        case 10:
                            AbstractC4313t0 abstractC4313t011 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj21 = ((List) obj2).get(0);
                            Intrinsics.b(obj21, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView10 = (WebView) obj21;
                            try {
                                ((f1) abstractC4313t011).getClass();
                                J20 = kotlin.collections.o.h(webView10.getUrl());
                            } catch (Throwable th12) {
                                J20 = Zl.b.J(th12);
                            }
                            j10.k(J20);
                            break;
                        case 11:
                            AbstractC4313t0 abstractC4313t012 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj22 = ((List) obj2).get(0);
                            Intrinsics.b(obj22, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView11 = (WebView) obj22;
                            try {
                                ((f1) abstractC4313t012).getClass();
                                webView11.goForward();
                                J21 = kotlin.collections.o.h(null);
                            } catch (Throwable th13) {
                                J21 = Zl.b.J(th13);
                            }
                            j10.k(J21);
                            break;
                        case 12:
                            AbstractC4313t0 abstractC4313t013 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj23 = ((List) obj2).get(0);
                            Intrinsics.b(obj23, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView12 = (WebView) obj23;
                            try {
                                ((f1) abstractC4313t013).getClass();
                                J22 = kotlin.collections.o.h(Boolean.valueOf(webView12.canGoBack()));
                            } catch (Throwable th14) {
                                J22 = Zl.b.J(th14);
                            }
                            j10.k(J22);
                            break;
                        case 13:
                            AbstractC4313t0 abstractC4313t014 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj24 = ((List) obj2).get(0);
                            Intrinsics.b(obj24, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView13 = (WebView) obj24;
                            try {
                                ((f1) abstractC4313t014).getClass();
                                J23 = kotlin.collections.o.h(Boolean.valueOf(webView13.canGoForward()));
                            } catch (Throwable th15) {
                                J23 = Zl.b.J(th15);
                            }
                            j10.k(J23);
                            break;
                        case 14:
                            AbstractC4313t0 abstractC4313t015 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj25 = ((List) obj2).get(0);
                            Intrinsics.b(obj25, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView14 = (WebView) obj25;
                            try {
                                ((f1) abstractC4313t015).getClass();
                                webView14.goBack();
                                J24 = kotlin.collections.o.h(null);
                            } catch (Throwable th16) {
                                J24 = Zl.b.J(th16);
                            }
                            j10.k(J24);
                            break;
                        case 15:
                            AbstractC4313t0 abstractC4313t016 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj26 = ((List) obj2).get(0);
                            Intrinsics.b(obj26, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView15 = (WebView) obj26;
                            try {
                                ((f1) abstractC4313t016).getClass();
                                webView15.reload();
                                J25 = kotlin.collections.o.h(null);
                            } catch (Throwable th17) {
                                J25 = Zl.b.J(th17);
                            }
                            j10.k(J25);
                            break;
                        case 16:
                            AbstractC4313t0 abstractC4313t017 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list9 = (List) obj2;
                            Object obj27 = list9.get(0);
                            Intrinsics.b(obj27, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView16 = (WebView) obj27;
                            Object obj28 = list9.get(1);
                            Intrinsics.b(obj28, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue = ((Boolean) obj28).booleanValue();
                            try {
                                ((f1) abstractC4313t017).getClass();
                                webView16.clearCache(booleanValue);
                                J26 = kotlin.collections.o.h(null);
                            } catch (Throwable th18) {
                                J26 = Zl.b.J(th18);
                            }
                            j10.k(J26);
                            break;
                        case 17:
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list10 = (List) obj2;
                            Object obj29 = list10.get(0);
                            Intrinsics.b(obj29, "null cannot be cast to non-null type android.webkit.WebView");
                            Object obj30 = list10.get(1);
                            Intrinsics.b(obj30, "null cannot be cast to non-null type kotlin.String");
                            ai.i iVar = new ai.i(j10, 9);
                            ((f1) f1Var).getClass();
                            ((WebView) obj29).evaluateJavascript((String) obj30, new C4299m(1, iVar));
                            break;
                        case 18:
                            AbstractC4313t0 abstractC4313t018 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj31 = ((List) obj2).get(0);
                            Intrinsics.b(obj31, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView17 = (WebView) obj31;
                            try {
                                ((f1) abstractC4313t018).getClass();
                                J27 = kotlin.collections.o.h(webView17.getTitle());
                            } catch (Throwable th19) {
                                J27 = Zl.b.J(th19);
                            }
                            j10.k(J27);
                            break;
                        case 19:
                            AbstractC4313t0 abstractC4313t019 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            Object obj32 = ((List) obj2).get(0);
                            Intrinsics.b(obj32, "null cannot be cast to non-null type kotlin.Boolean");
                            boolean booleanValue2 = ((Boolean) obj32).booleanValue();
                            try {
                                ((f1) abstractC4313t019).getClass();
                                WebView.setWebContentsDebuggingEnabled(booleanValue2);
                                J28 = kotlin.collections.o.h(null);
                            } catch (Throwable th20) {
                                J28 = Zl.b.J(th20);
                            }
                            j10.k(J28);
                            break;
                        case 20:
                            AbstractC4313t0 abstractC4313t020 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list11 = (List) obj2;
                            Object obj33 = list11.get(0);
                            Intrinsics.b(obj33, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView18 = (WebView) obj33;
                            WebViewClient webViewClient = (WebViewClient) list11.get(1);
                            try {
                                ((f1) abstractC4313t020).getClass();
                                webView18.setWebViewClient(webViewClient);
                                J29 = kotlin.collections.o.h(null);
                            } catch (Throwable th21) {
                                J29 = Zl.b.J(th21);
                            }
                            j10.k(J29);
                            break;
                        case 21:
                            AbstractC4313t0 abstractC4313t021 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list12 = (List) obj2;
                            Object obj34 = list12.get(0);
                            Intrinsics.b(obj34, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView19 = (WebView) obj34;
                            Object obj35 = list12.get(1);
                            Intrinsics.b(obj35, "null cannot be cast to non-null type io.flutter.plugins.webviewflutter.JavaScriptChannel");
                            C4324z c4324z = (C4324z) obj35;
                            try {
                                ((f1) abstractC4313t021).getClass();
                                webView19.addJavascriptInterface(c4324z, c4324z.f52075a);
                                J30 = kotlin.collections.o.h(null);
                            } catch (Throwable th22) {
                                J30 = Zl.b.J(th22);
                            }
                            j10.k(J30);
                            break;
                        default:
                            AbstractC4313t0 abstractC4313t022 = f1Var;
                            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                            List list13 = (List) obj2;
                            Object obj36 = list13.get(0);
                            Intrinsics.b(obj36, "null cannot be cast to non-null type android.webkit.WebView");
                            WebView webView20 = (WebView) obj36;
                            Object obj37 = list13.get(1);
                            Intrinsics.b(obj37, "null cannot be cast to non-null type kotlin.String");
                            String str11 = (String) obj37;
                            try {
                                ((f1) abstractC4313t022).getClass();
                                webView20.removeJavascriptInterface(str11);
                                J31 = kotlin.collections.o.h(null);
                            } catch (Throwable th23) {
                                J31 = Zl.b.J(th23);
                            }
                            j10.k(J31);
                            break;
                    }
                }
            });
        }
    }

    public static final HashMap H(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String key = keys.next();
            String optString = jSONObject.optString(key);
            if (optString != null) {
                Intrinsics.c(key, "key");
                hashMap.put(key, optString);
            }
        }
        return hashMap;
    }

    public static final String H0(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes(kotlin.text.a.f50919a);
        Intrinsics.c(bytes, "(this as java.lang.String).getBytes(charset)");
        try {
            MessageDigest hash = MessageDigest.getInstance("SHA-256");
            Intrinsics.c(hash, "hash");
            hash.update(bytes);
            byte[] digest = hash.digest();
            StringBuilder sb2 = new StringBuilder();
            Intrinsics.c(digest, "digest");
            int length = digest.length;
            int i10 = 0;
            while (i10 < length) {
                byte b7 = digest[i10];
                i10++;
                sb2.append(Integer.toHexString((b7 >> 4) & 15));
                sb2.append(Integer.toHexString(b7 & 15));
            }
            String sb3 = sb2.toString();
            Intrinsics.c(sb3, "builder.toString()");
            return sb3;
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    public static final int I(InputStream inputStream, FilterOutputStream filterOutputStream) {
        BufferedInputStream bufferedInputStream;
        BufferedInputStream bufferedInputStream2 = null;
        try {
            bufferedInputStream = new BufferedInputStream(inputStream);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
            int i10 = 0;
            while (true) {
                int read = bufferedInputStream.read(bArr);
                if (read == -1) {
                    break;
                }
                filterOutputStream.write(bArr, 0, read);
                i10 += read;
            }
            bufferedInputStream.close();
            if (inputStream == null) {
                return i10;
            }
            inputStream.close();
            return i10;
        } catch (Throwable th3) {
            th = th3;
            bufferedInputStream2 = bufferedInputStream;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }

    public static void I0(Activity activity) {
        View d7;
        int hashCode = activity.hashCode();
        HashMap hashMap = La.d.f9808d;
        Integer valueOf = Integer.valueOf(hashCode);
        Object obj = hashMap.get(valueOf);
        if (obj == null) {
            obj = new La.d(activity);
            hashMap.put(valueOf, obj);
        }
        La.d dVar = (La.d) obj;
        if (dVar.f9811c.getAndSet(true) || (d7 = Ha.k.d((Activity) dVar.f9809a.get())) == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = d7.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnGlobalLayoutListener(dVar);
            A2.b bVar = new A2.b(11, dVar);
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                bVar.run();
            } else {
                dVar.f9810b.post(bVar);
            }
        }
    }

    public static Handler J(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return F1.a.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException e10) {
            e = e10;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InstantiationException e11) {
            e = e11;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (NoSuchMethodException e12) {
            e = e12;
            Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
            return new Handler(looper);
        } catch (InvocationTargetException e13) {
            Throwable cause = e13.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException(cause);
        }
    }

    public static final void J0(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Error code: " + i10);
        if (str != null) {
            sb2.append(", message: ".concat(str));
        }
        throw new SQLException(sb2.toString());
    }

    public static final w K(Context p02, C0635b p1) {
        androidx.room.A q5;
        Intrinsics.d(p02, "context");
        Y4.b bVar = new Y4.b(p1.f11101c);
        Context applicationContext = p02.getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        X4.k kVar = bVar.f18632a;
        Intrinsics.c(kVar, "getSerialTaskExecutor(...)");
        O4.A clock = p1.f11102d;
        boolean z5 = p02.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Intrinsics.d(clock, "clock");
        if (z5) {
            q5 = new androidx.room.A(applicationContext, null, WorkDatabase.class);
            q5.f22357i = true;
        } else {
            q5 = A0.q(applicationContext, "androidx.work.workdb", WorkDatabase.class);
            q5.f22356h = new q(applicationContext);
        }
        q5.f22354f = kVar;
        q5.f22352d.add(new C0682a(clock));
        q5.a(C0684c.f12266f);
        q5.a(new C0687f(applicationContext, 2, 3));
        q5.a(C0684c.f12267g);
        q5.a(C0684c.f12268h);
        q5.a(new C0687f(applicationContext, 5, 6));
        q5.a(C0684c.f12269i);
        q5.a(C0684c.f12270j);
        q5.a(C0684c.f12271k);
        q5.a(new C0687f(applicationContext));
        q5.a(new C0687f(applicationContext, 10, 11));
        q5.a(C0684c.f12262b);
        q5.a(C0684c.f12263c);
        q5.a(C0684c.f12264d);
        q5.a(C0684c.f12265e);
        q5.a(new C0687f(applicationContext, 21, 22));
        q5.f22362p = false;
        q5.f22363q = true;
        q5.f22364r = true;
        WorkDatabase p32 = (WorkDatabase) q5.b();
        Context applicationContext2 = p02.getApplicationContext();
        Intrinsics.c(applicationContext2, "getApplicationContext(...)");
        U4.j p42 = new U4.j(applicationContext2, bVar);
        C0686e c0686e = new C0686e(p02.getApplicationContext(), p1, bVar, p32);
        x.f12340a.getClass();
        Y4.b p22 = bVar;
        Intrinsics.d(p02, "p0");
        Intrinsics.d(p1, "p1");
        Intrinsics.d(p22, "p2");
        Intrinsics.d(p32, "p3");
        Intrinsics.d(p42, "p4");
        int i10 = AbstractC0691j.f12299a;
        R4.d dVar = new R4.d(p02, p32, p1);
        X4.i.a(p02, SystemJobService.class, true);
        O4.y.c().getClass();
        return new w(p02.getApplicationContext(), p1, bVar, p32, CollectionsKt.listOf(dVar, new Q4.c(p02, p1, p42, c0686e, new Ae.d(c0686e, (Y4.a) p22), p22)), c0686e, p42);
    }

    public static void K0(int i10, int i11, int i12) {
        if (i10 >= 1 && i11 >= 1 && i11 <= 12 && i12 >= 1) {
            if (i12 <= (i11 != 2 ? (i11 == 4 || i11 == 6 || i11 == 9 || i11 == 11) ? 30 : 31 : (i10 % 4 != 0 || (i10 % 100 == 0 && i10 % Constants.MINIMAL_ERROR_STATUS_CODE != 0)) ? 28 : 29)) {
                return;
            }
        }
        throw new IllegalArgumentException("Invalid date");
    }

    public static byte[] L(byte[] bArr) {
        if (bArr.length != 16) {
            throw new IllegalArgumentException("value must be a block.");
        }
        byte[] bArr2 = new byte[16];
        for (int i10 = 0; i10 < 16; i10++) {
            byte b7 = (byte) ((bArr[i10] << 1) & 254);
            bArr2[i10] = b7;
            if (i10 < 15) {
                bArr2[i10] = (byte) (((byte) ((bArr[i10 + 1] >> 7) & 1)) | b7);
            }
        }
        bArr2[15] = (byte) (((byte) ((bArr[0] >> 7) & 135)) ^ bArr2[15]);
        return bArr2;
    }

    public static Object L0(Object obj) {
        if (obj == null) {
            return JSONObject.NULL;
        }
        if ((obj instanceof JSONArray) || (obj instanceof JSONObject) || obj.equals(JSONObject.NULL)) {
            return obj;
        }
        if (obj instanceof Collection) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                jSONArray.put(L0(it.next()));
            }
            return jSONArray;
        }
        if (obj.getClass().isArray()) {
            JSONArray jSONArray2 = new JSONArray();
            int length = Array.getLength(obj);
            for (int i10 = 0; i10 < length; i10++) {
                jSONArray2.put(L0(Array.get(obj, i10)));
            }
            return jSONArray2;
        }
        if (obj instanceof Map) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                jSONObject.put((String) entry.getKey(), L0(entry.getValue()));
            }
            return jSONObject;
        }
        if ((obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Character) || (obj instanceof Double) || (obj instanceof Float) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Short) || (obj instanceof String)) {
            return obj;
        }
        if (obj.getClass().getPackage().getName().startsWith("java.")) {
            return obj.toString();
        }
        return null;
    }

    public static final void M0(Parcel parcel, Map map) {
        if (map == null) {
            parcel.writeInt(-1);
            return;
        }
        parcel.writeInt(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            parcel.writeString(str);
            parcel.writeString(str2);
        }
    }

    public static final void N(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    public static void N0(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(A.B.j(i11, "at index ", new StringBuilder(String.valueOf(i11).length() + 9)));
            }
        }
    }

    public static final Dj.b P(Enum[] entries) {
        Intrinsics.d(entries, "entries");
        return new Dj.b(entries);
    }

    public static long Q(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        long j10 = i10 - (i11 <= 2 ? 1 : 0);
        long t9 = A0.t(j10, 400L);
        int i18 = (int) (j10 - (400 * t9));
        return (((i15 * 1000) + ((i14 * 60000) + ((i13 * 3600000) + ((((t9 * 146097) + ((((i18 / 4) + (i18 * 365)) - (i18 / 100)) + ((((((i11 + (i11 > 2 ? -3 : 9)) * 153) + 2) / 5) + i12) - 1))) - 719468) * 86400000)))) + i16) - i17;
    }

    public static long R(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(new SimpleTimeZone(i17, "GMT"));
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i10);
        gregorianCalendar.set(2, i11 - 1);
        gregorianCalendar.set(5, i12);
        gregorianCalendar.set(11, i13);
        gregorianCalendar.set(12, i14);
        gregorianCalendar.set(13, i15);
        gregorianCalendar.set(14, i16);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final void S(String sql, InterfaceC4643a interfaceC4643a) {
        Intrinsics.d(interfaceC4643a, "<this>");
        Intrinsics.d(sql, "sql");
        InterfaceC4645c p22 = interfaceC4643a.p2(sql);
        try {
            p22.l2();
            A0.n(p22, null);
        } finally {
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static N T(String javaName) {
        Intrinsics.d(javaName, "javaName");
        int hashCode = javaName.hashCode();
        if (hashCode != 79201641) {
            if (hashCode != 79923350) {
                switch (hashCode) {
                    case -503070503:
                        if (javaName.equals("TLSv1.1")) {
                            return N.TLS_1_1;
                        }
                        break;
                    case -503070502:
                        if (javaName.equals("TLSv1.2")) {
                            return N.TLS_1_2;
                        }
                        break;
                    case -503070501:
                        if (javaName.equals("TLSv1.3")) {
                            return N.TLS_1_3;
                        }
                        break;
                }
            } else if (javaName.equals("TLSv1")) {
                return N.TLS_1_0;
            }
        } else if (javaName.equals("SSLv3")) {
            return N.SSL_3_0;
        }
        throw new IllegalArgumentException("Unexpected TLS version: ".concat(javaName));
    }

    public static final String X(Context context) {
        return context == null ? "null" : context == context.getApplicationContext() ? SystemUtils.UNKNOWN : context.getClass().getSimpleName();
    }

    public static final Date Y(Bundle bundle, String str, Date date) {
        long parseLong;
        if (bundle == null) {
            return null;
        }
        Object obj = bundle.get(str);
        if (obj instanceof Long) {
            parseLong = ((Number) obj).longValue();
        } else {
            if (!(obj instanceof String)) {
                return null;
            }
            try {
                parseLong = Long.parseLong((String) obj);
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        if (parseLong == 0) {
            return new Date(Long.MAX_VALUE);
        }
        return new Date((parseLong * 1000) + date.getTime());
    }

    public static String a(int i10, int i11, String str) {
        if (i10 < 0) {
            return A0.C("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return A0.C("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException(j0.f.f(i11, "negative size: "));
    }

    public static final JSONObject a0() {
        String string = ya.o.a().getSharedPreferences("com.facebook.sdk.DataProcessingOptions", 0).getString("data_processing_options", null);
        if (string != null) {
            try {
                return new JSONObject(string);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public static final Uri b(String str, String str2, Bundle bundle) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(Constants.SCHEME);
        builder.authority(str);
        builder.path(str2);
        if (bundle != null) {
            for (String str3 : bundle.keySet()) {
                Object obj = bundle.get(str3);
                if (obj instanceof String) {
                    builder.appendQueryParameter(str3, (String) obj);
                }
            }
        }
        Uri build = builder.build();
        Intrinsics.c(build, "builder.build()");
        return build;
    }

    public static final void b0(final Na.N n, final String accessToken) {
        String str;
        Intrinsics.d(accessToken, "accessToken");
        JSONObject a2 = Na.J.a(accessToken);
        if (a2 != null) {
            n.k(a2);
            return;
        }
        ya.s sVar = new ya.s() { // from class: Na.L
            @Override // ya.s
            public final void a(ya.y yVar) {
                String accessToken2 = accessToken;
                Intrinsics.d(accessToken2, "$accessToken");
                JSONObject jSONObject = yVar.f58473d;
                FacebookRequestError facebookRequestError = yVar.f58472c;
                N n3 = N.this;
                if (facebookRequestError != null) {
                    n3.d(facebookRequestError.f26770i);
                    return;
                }
                ConcurrentHashMap concurrentHashMap = J.f10612a;
                if (jSONObject == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                J.f10612a.put(accessToken2, jSONObject);
                n3.k(jSONObject);
            }
        };
        Bundle bundle = new Bundle();
        Date date = AccessToken.f26711l;
        AccessToken y6 = Vb.c.y();
        if (y6 == null || (str = y6.f26722k) == null) {
            str = "facebook";
        }
        bundle.putString("fields", Intrinsics.areEqual(str, "instagram") ? "id,name,profile_picture" : "id,name,first_name,middle_name,last_name");
        bundle.putString("access_token", accessToken);
        ya.v vVar = new ya.v(null, "me", null, null, new Ta.b(2, null));
        vVar.f58456d = bundle;
        vVar.f58460h = ya.z.f58474a;
        vVar.j(sVar);
        vVar.d();
    }

    public static final Method c0(Class cls, String str, Class... parameterTypes) {
        Intrinsics.d(parameterTypes, "parameterTypes");
        try {
            return cls.getMethod(str, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    public static final Method d0(String str, String str2, Class... clsArr) {
        try {
            return c0(Class.forName(str), str2, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    public static void f(int i10, String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(A0.C(str, Integer.valueOf(i10)));
        }
    }

    public static final Object f0(JSONObject jSONObject, String str, String str2) {
        Object opt = jSONObject.opt(str);
        if (opt != null && (opt instanceof String)) {
            opt = new JSONTokener((String) opt).nextValue();
        }
        if (opt == null || (opt instanceof JSONObject) || (opt instanceof JSONArray)) {
            return opt;
        }
        if (str2 == null) {
            throw new ya.i("Got an unexpected non-JSON object.");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt(str2, opt);
        return jSONObject2;
    }

    public static void g(String str, int i10, int i11, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(A0.C(str, Integer.valueOf(i10), Integer.valueOf(i11)));
        }
    }

    public static final Object g0(Object obj, Method method, Object... objArr) {
        try {
            return method.invoke(obj, Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public static void h(String str, long j10, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(A0.C(str, Long.valueOf(j10)));
        }
    }

    public static final boolean h0() {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(String.format("fb%s://applinks", Arrays.copyOf(new Object[]{ya.o.b()}, 1))));
            Context a2 = ya.o.a();
            PackageManager packageManager = a2.getPackageManager();
            String packageName = a2.getPackageName();
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            Intrinsics.c(queryIntentActivities, "packageManager.queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
            Iterator<ResolveInfo> it = queryIntentActivities.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(packageName, it.next().activityInfo.packageName)) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void i(String str, Object obj, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(A0.C(str, obj));
        }
    }

    public static final boolean i0(Context context) {
        Intrinsics.d(context, "context");
        if (Build.VERSION.SDK_INT >= 27) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.pc");
        }
        String DEVICE = Build.DEVICE;
        if (DEVICE == null) {
            return false;
        }
        Intrinsics.c(DEVICE, "DEVICE");
        return new Regex(".+_cheets|cheets_.+").c(DEVICE);
    }

    public static void j(String str, boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException(String.valueOf(str));
        }
    }

    public static final boolean j0() {
        JSONObject a02 = a0();
        if (a02 != null) {
            try {
                JSONArray jSONArray = a02.getJSONArray("data_processing_options");
                int length = jSONArray.length();
                if (length > 0) {
                    int i10 = 0;
                    while (true) {
                        int i11 = i10 + 1;
                        String string = jSONArray.getString(i10);
                        Intrinsics.c(string, "options.getString(i)");
                        String lowerCase = string.toLowerCase();
                        Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase()");
                        if (Intrinsics.areEqual(lowerCase, "ldu")) {
                            return true;
                        }
                        if (i11 >= length) {
                            break;
                        }
                        i10 = i11;
                    }
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }

    public static void k(boolean z5) {
        if (!z5) {
            throw new IllegalArgumentException();
        }
    }

    public static boolean k0(Context context) {
        Method d02 = d0("com.google.android.gms.common.GooglePlayServicesUtil", "isGooglePlayServicesAvailable", Context.class);
        if (d02 != null) {
            Object g02 = g0(null, d02, context);
            if ((g02 instanceof Integer) && Intrinsics.areEqual(g02, 0)) {
                return true;
            }
        }
        return false;
    }

    public static void l(boolean z5, String str, long j10, long j11) {
        if (!z5) {
            throw new IllegalArgumentException(A0.C(str, Long.valueOf(j10), Long.valueOf(j11)));
        }
    }

    public static final boolean l0(String str) {
        return str == null || str.length() == 0;
    }

    public static void m(boolean z5, String str, Object obj, Comparable comparable) {
        if (!z5) {
            throw new IllegalArgumentException(A0.C(str, obj, comparable));
        }
    }

    public static void n(int i10, int i11) {
        String C9;
        if (i10 < 0 || i10 >= i11) {
            if (i10 < 0) {
                C9 = A0.C("%s (%s) must not be negative", "index", Integer.valueOf(i10));
            } else {
                if (i11 < 0) {
                    throw new IllegalArgumentException(j0.f.f(i11, "negative size: "));
                }
                C9 = A0.C("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i10), Integer.valueOf(i11));
            }
            throw new IndexOutOfBoundsException(C9);
        }
    }

    public static void o(int i10, Object[] objArr) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(j0.f.f(i11, "at index "));
            }
        }
    }

    public static final ArrayList o0(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        if (length > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                arrayList.add(jSONArray.getString(i10));
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        return arrayList;
    }

    public static void p(Y y6) {
        y6.getClass();
    }

    public static final HashMap p0(String str) {
        if (str.length() == 0) {
            return new HashMap();
        }
        try {
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String key = keys.next();
                Intrinsics.c(key, "key");
                String string = jSONObject.getString(key);
                Intrinsics.c(string, "jsonObject.getString(key)");
                hashMap.put(key, string);
            }
            return hashMap;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    public static void q(ListenableFuture listenableFuture, String str, Object obj) {
        if (listenableFuture == null) {
            throw new NullPointerException(A0.C(str, obj));
        }
    }

    public static final O4.A q0(final O4.A tracer, final String label, final X4.k executor, final Function0 function0) {
        Intrinsics.d(tracer, "tracer");
        Intrinsics.d(label, "label");
        Intrinsics.d(executor, "executor");
        final androidx.lifecycle.J j10 = new androidx.lifecycle.J(O4.A.f11062c);
        Vb.c.B(new v1.k() { // from class: O4.F
            @Override // v1.k
            public final Object f(final v1.i iVar) {
                final A a2 = tracer;
                final String str = label;
                final Function0 function02 = function0;
                final androidx.lifecycle.J j11 = j10;
                executor.execute(new Runnable() { // from class: O4.G
                    @Override // java.lang.Runnable
                    public final void run() {
                        String label2 = str;
                        Function0 function03 = function02;
                        androidx.lifecycle.J j12 = j11;
                        v1.i iVar2 = iVar;
                        A a10 = A.this;
                        a10.getClass();
                        boolean H4 = A2.k.H();
                        if (H4) {
                            try {
                                a10.getClass();
                                Intrinsics.d(label2, "label");
                                Trace.beginSection(A2.k.c0(label2));
                            } finally {
                                if (H4) {
                                    Trace.endSection();
                                }
                            }
                        }
                        try {
                            function03.invoke();
                            E e10 = A.f11061b;
                            j12.postValue(e10);
                            iVar2.a(e10);
                        } catch (Throwable th2) {
                            j12.postValue(new D(th2));
                            iVar2.b(th2);
                        }
                        Unit unit = Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
        return new O4.A();
    }

    public static void r(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final String r0(Map map) {
        Intrinsics.d(map, "map");
        String str = "";
        if (map.isEmpty()) {
            return "";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), (String) entry.getValue());
            }
            str = jSONObject.toString();
        } catch (JSONException unused) {
        }
        Intrinsics.c(str, "{\n      try {\n        val jsonObject = JSONObject()\n        for ((key, value) in map) {\n          jsonObject.put(key, value)\n        }\n        jsonObject.toString()\n      } catch (_e: JSONException) {\n        \"\"\n      }\n    }");
        return str;
    }

    public static void s(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void s0(int i10, int i11, StringBuilder sb2) {
        if (i10 < 0) {
            sb2.append('-');
            s0(-i10, i11, sb2);
            return;
        }
        String num = Integer.toString(i10);
        for (int length = i11 - num.length(); length > 0; length--) {
            sb2.append('0');
        }
        sb2.append(num);
    }

    public static boolean t(String str, int i10, char c2) {
        return i10 < str.length() && str.charAt(i10) == c2;
    }

    public static int t0(int i10, int i11, String str) {
        if (i10 < 0 || i11 > str.length() || i10 >= i11) {
            throw new NumberFormatException(str);
        }
        int i12 = 0;
        for (int i13 = i10; i13 < i11; i13++) {
            char charAt = str.charAt(i13);
            if (charAt < '0' || charAt > '9') {
                throw new NumberFormatException("Invalid number: " + str.substring(i10, i11));
            }
            i12 = ((i12 * 10) + charAt) - 48;
        }
        return i12;
    }

    public static void u(int i10, int i11) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(a(i10, i11, "index"));
        }
    }

    public static long u0(String str) {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z5;
        int i18;
        int i19;
        int i20;
        int i21;
        char charAt;
        int i22;
        int i23;
        int i24;
        int length = str.length();
        int t02 = t0(0, 4, str);
        int i25 = t(str, 4, '-') ? 5 : 4;
        int i26 = i25 + 2;
        int t03 = t0(i25, i26, str);
        if (t(str, i26, '-')) {
            i26 = i25 + 3;
        }
        int i27 = i26 + 2;
        int t04 = t0(i26, i27, str);
        boolean z6 = true;
        if (!t(str, i27, 'T')) {
            if (i27 == length) {
                return new GregorianCalendar(t02, t03 - 1, t04).getTimeInMillis();
            }
            char charAt2 = str.charAt(i27);
            if (charAt2 != 'Z' && charAt2 != '+' && charAt2 != '-') {
                throw new IllegalArgumentException("Invalid date separator");
            }
            char charAt3 = str.charAt(i27);
            if (charAt3 == 'Z') {
                i22 = i26 + 3;
                i24 = 0;
            } else {
                if (charAt3 != '+' && charAt3 != '-') {
                    throw new IllegalArgumentException("Invalid time zone indicator");
                }
                i12 = charAt3 == '+' ? 1 : -1;
                int i28 = i26 + 5;
                int t05 = t0(i26 + 3, i28, str);
                if (t(str, i28, ':')) {
                    i28 = i26 + 6;
                }
                int i29 = i28 + 2;
                if (length >= i29) {
                    i23 = t0(i28, i29, str);
                    i22 = i29;
                } else {
                    i22 = i28;
                    i23 = 0;
                }
                if (t05 < 0 || t05 > 23 || i23 < 0 || i23 > 59) {
                    throw new IllegalArgumentException("Invalid time zone");
                }
                i24 = i12 * ((int) ((i23 * 60000) + (t05 * 3600000)));
                z6 = false;
            }
            if (!z6 && i22 != length) {
                throw new IllegalArgumentException("Invalid trailing characters");
            }
            if (t02 < 1582 || (t02 == 1582 && (t03 < 10 || (t03 == 10 && t04 < 15)))) {
                return R(t02, t03, t04, 0, 0, 0, 0, i24);
            }
            K0(t02, t03, t04);
            return Q(t02, t03, t04, 0, 0, 0, 0, i24);
        }
        K0(t02, t03, t04);
        int i30 = i26 + 5;
        int t06 = t0(i26 + 3, i30, str);
        if (t(str, i30, ':')) {
            i30 = i26 + 6;
        }
        int i31 = i30 + 2;
        int t07 = t0(i30, i31, str);
        if (t(str, i31, ':')) {
            i31 = i30 + 3;
        }
        if (length <= i31 || (charAt = str.charAt(i31)) == 'Z' || charAt == '+' || charAt == '-') {
            i10 = 0;
            i11 = 0;
        } else {
            int i32 = i31 + 2;
            i11 = t0(i31, i32, str);
            if (i11 > 59 && i11 < 63) {
                i11 = 59;
            }
            if (t(str, i32, '.')) {
                int i33 = i31 + 3;
                int i34 = i33;
                while (true) {
                    if (i34 >= str.length()) {
                        i34 = str.length();
                        break;
                    }
                    char charAt4 = str.charAt(i34);
                    if (charAt4 < '0' || charAt4 > '9') {
                        break;
                    }
                    i34++;
                }
                if (i34 == i33) {
                    throw new IllegalArgumentException("Missing millisecond digits");
                }
                int min = Math.min(i34, i31 + 6);
                int t08 = t0(i33, min, str);
                int i35 = min - i33;
                if (i35 == 1) {
                    t08 *= 100;
                } else if (i35 == 2) {
                    t08 *= 10;
                }
                i31 = i34;
                i10 = t08;
            } else {
                i31 = i32;
                i10 = 0;
            }
        }
        if (t06 < 0 || t06 > 23 || t07 < 0 || t07 > 59 || i11 < 0 || i11 > 59 || i10 < 0 || i10 > 999) {
            throw new IllegalArgumentException("Invalid time");
        }
        if (length <= i31) {
            throw new IllegalArgumentException("No time zone indicator");
        }
        char charAt5 = str.charAt(i31);
        if (charAt5 == 'Z') {
            i13 = i31 + 1;
            i15 = t06;
            i16 = i10;
            z5 = true;
            i17 = 0;
        } else {
            if (charAt5 != '+' && charAt5 != '-') {
                throw new IllegalArgumentException("Invalid time zone indicator");
            }
            i12 = charAt5 == '+' ? 1 : -1;
            int i36 = i31 + 3;
            int t09 = t0(i31 + 1, i36, str);
            if (t(str, i36, ':')) {
                i36 = i31 + 4;
            }
            i13 = i36 + 2;
            if (length >= i13) {
                i14 = t0(i36, i13, str);
            } else {
                i13 = i36;
                i14 = 0;
            }
            if (t09 < 0 || t09 > 23 || i14 < 0 || i14 > 59) {
                throw new IllegalArgumentException("Invalid time zone");
            }
            long j10 = t09 * 3600000;
            i15 = t06;
            i16 = i10;
            i17 = i12 * ((int) ((i14 * 60000) + j10));
            z5 = false;
        }
        if (!z5 && i13 != length) {
            throw new IllegalArgumentException("Invalid trailing characters");
        }
        if (t02 < 1582) {
            i18 = i16;
            i19 = t03;
            i20 = t04;
            i21 = i15;
        } else {
            if (t02 != 1582 || (t03 >= 10 && (t03 != 10 || t04 >= 15))) {
                return Q(t02, t03, t04, i15, t07, i11, i16, i17);
            }
            i21 = i15;
            i18 = i16;
            i19 = t03;
            i20 = t04;
        }
        return R(t02, i19, i20, i21, t07, i11, i18, i17);
    }

    public static void v(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException((i10 < 0 || i10 > i12) ? a(i10, i12, "start index") : (i11 < 0 || i11 > i12) ? a(i11, i12, "end index") : A0.C("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public static final Bundle v0(String str) {
        Bundle bundle = new Bundle();
        if (!l0(str)) {
            if (str == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Object[] array = StringsKt.Q1(str, new String[]{ContainerUtils.FIELD_DELIMITER}, 0, 6).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr = (String[]) array;
            int length = strArr.length;
            int i10 = 0;
            while (i10 < length) {
                String str2 = strArr[i10];
                i10++;
                Object[] array2 = StringsKt.Q1(str2, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, 0, 6).toArray(new String[0]);
                if (array2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr2 = (String[]) array2;
                try {
                    if (strArr2.length == 2) {
                        bundle.putString(URLDecoder.decode(strArr2[0], Constants.ENCODING), URLDecoder.decode(strArr2[1], Constants.ENCODING));
                    } else if (strArr2.length == 1) {
                        bundle.putString(URLDecoder.decode(strArr2[0], Constants.ENCODING), "");
                    }
                } catch (UnsupportedEncodingException unused) {
                    HashSet hashSet = ya.o.f58431a;
                }
            }
        }
        return bundle;
    }

    public static void w(String str, boolean z5) {
        if (!z5) {
            throw new IllegalStateException(String.valueOf(str));
        }
    }

    public static void x(boolean z5) {
        if (!z5) {
            throw new IllegalStateException();
        }
    }

    public static String x0(X509Certificate certificate) {
        Intrinsics.d(certificate, "certificate");
        C1022m c1022m = C1022m.f17163d;
        byte[] encoded = certificate.getPublicKey().getEncoded();
        Intrinsics.c(encoded, "publicKey.encoded");
        return "sha256/".concat(AbstractC1010a.a(C5200d.m(-1234567890, encoded).b("SHA-256").f17164a));
    }

    public static void y(Context context, String str) {
        CookieSyncManager.createInstance(context).sync();
        CookieManager cookieManager = CookieManager.getInstance();
        String cookie = cookieManager.getCookie(str);
        if (cookie == null) {
            return;
        }
        Object[] array = StringsKt.Q1(cookie, new String[]{";"}, 0, 6).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
        }
        String[] strArr = (String[]) array;
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str2 = strArr[i10];
            i10++;
            Object[] array2 = StringsKt.Q1(str2, new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, 0, 6).toArray(new String[0]);
            if (array2 == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
            String[] strArr2 = (String[]) array2;
            if (strArr2.length > 0) {
                String str3 = strArr2[0];
                int length2 = str3.length() - 1;
                int i11 = 0;
                boolean z5 = false;
                while (i11 <= length2) {
                    boolean z6 = Intrinsics.e(str3.charAt(!z5 ? i11 : length2), 32) <= 0;
                    if (z5) {
                        if (!z6) {
                            break;
                        } else {
                            length2--;
                        }
                    } else if (z6) {
                        i11++;
                    } else {
                        z5 = true;
                    }
                }
                cookieManager.setCookie(str, Intrinsics.j("=;expires=Sat, 1 Jan 2000 00:00:01 UTC;", str3.subSequence(i11, length2 + 1).toString()));
            }
        }
        cookieManager.removeExpiredCookie();
    }

    public static final void z(Context context) {
        try {
            y(context, "facebook.com");
            y(context, ".facebook.com");
            y(context, "https://facebook.com");
            y(context, "https://.facebook.com");
        } catch (Exception unused) {
        }
    }

    public abstract String M(int i10, int i11, byte[] bArr);

    public abstract int O(String str, byte[] bArr, int i10, int i11);

    public abstract C4231g U(AbstractC4242s abstractC4242s);

    public abstract md.r V(AbstractC4242s abstractC4242s);

    public abstract Method W(Class cls, Field field);

    public abstract Constructor Z(Class cls);

    public abstract boolean c(AbstractC4242s abstractC4242s, C4231g c4231g, C4231g c4231g2);

    public abstract boolean d(AbstractC4242s abstractC4242s, Object obj, Object obj2);

    public abstract boolean e(AbstractC4242s abstractC4242s, md.r rVar, md.r rVar2);

    public abstract String[] e0(Class cls);

    public int hashCode() {
        switch (this.f12350a) {
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return toString().hashCode();
            default:
                return super.hashCode();
        }
    }

    public abstract boolean m0(Class cls);

    public boolean n0(int i10, int i11, byte[] bArr) {
        return w0(i10, i11, bArr) == 0;
    }

    public String toString() {
        switch (this.f12350a) {
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                String v10 = kotlin.jvm.internal.w.f50902a.b(getClass()).v();
                Intrinsics.checkNotNull(v10);
                return v10;
            default:
                return super.toString();
        }
    }

    public abstract int w0(int i10, int i11, byte[] bArr);

    public abstract void y0(md.r rVar, md.r rVar2);

    public abstract void z0(md.r rVar, Thread thread);
}
