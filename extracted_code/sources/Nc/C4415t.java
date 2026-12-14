package nc;

import G0.C0398g;
import Gl.C0413j;
import I2.C0484b;
import Na.C0622s;
import Na.EnumC0621q;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.facebook.AccessToken;
import com.facebook.GraphRequest$ParcelableResourceWithMimeType;
import com.google.android.gms.internal.measurement.C2117a2;
import com.google.android.gms.internal.measurement.C2137c2;
import com.google.android.gms.internal.measurement.C2147d2;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2286r2;
import com.huawei.hms.framework.common.ContainerUtils;
import io.sentry.protocol.User;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r4.InterfaceC4696b;
import r4.InterfaceC4697c;
import s4.C4779g;
import ya.C5329c;
import za.C5410b;

/* renamed from: nc.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C4415t implements InterfaceC4410q, InterfaceC4696b {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52823b = new C4415t(0);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52824c = new C4415t(1);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52825d = new C4415t(2);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52826e = new C4415t(3);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52827f = new C4415t(4);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52828g = new C4415t(5);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52829h = new C4415t(6);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52830i = new C4415t(7);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ C4415t f52831j = new C4415t(8);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52832a;

    public /* synthetic */ C4415t(int i10) {
        this.f52832a = i10;
    }

    public static final void c(za.e eVar, C5410b accessTokenAppId) {
        C0484b c0484b = za.h.f59099a;
        Intrinsics.d(accessTokenAppId, "accessTokenAppId");
        String str = eVar.f59092d;
        boolean z5 = eVar.f59090b;
        za.h.f59100b.execute(new io.sentry.android.core.internal.util.n(8, accessTokenAppId, eVar));
        C0622s c0622s = C0622s.f10707a;
        if (C0622s.b(EnumC0621q.OnDevicePostInstallEventProcessing) && Ja.a.a()) {
            String str2 = accessTokenAppId.f59079a;
            boolean z6 = z5 && Ja.a.f8432a.contains(str);
            if (!z5 || z6) {
                ya.o.c().execute(new Aa.c(13, str2, eVar));
            }
        }
        if (z5 || za.j.f59116f) {
            return;
        }
        if (Intrinsics.areEqual(str, "fb_mobile_activate_app")) {
            za.j.f59116f = true;
        } else {
            io.sentry.util.g gVar = Na.D.f10601c;
            io.sentry.util.g.n(ya.A.f58366c, "AppEvents", "Warning: Please call AppEventsLogger.activateApp(...)from the long-lived activity's onResume() methodbefore logging other app events.");
        }
    }

    public static final String d(Object obj) {
        String str = ya.v.f58450j;
        if (obj instanceof String) {
            return (String) obj;
        }
        if ((obj instanceof Boolean) || (obj instanceof Number)) {
            return obj.toString();
        }
        if (!(obj instanceof Date)) {
            throw new IllegalArgumentException("Unsupported parameter type.");
        }
        String format = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
        Intrinsics.c(format, "iso8601DateFormat.format(value)");
        return format;
    }

    public static HttpURLConnection e(URL url) {
        URLConnection openConnection = url.openConnection();
        if (openConnection == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.HttpURLConnection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        if (ya.v.f58452l == null) {
            ya.v.f58452l = String.format("%s.%s", Arrays.copyOf(new Object[]{"FBAndroidSDK", "16.2.0"}, 2));
        }
        httpURLConnection.setRequestProperty("User-Agent", ya.v.f58452l);
        httpURLConnection.setRequestProperty("Accept-Language", Locale.getDefault().toString());
        httpURLConnection.setChunkedStreamingMode(0);
        return httpURLConnection;
    }

    public static ArrayList f(ya.x requests) {
        Exception exc;
        HttpURLConnection httpURLConnection;
        ArrayList arrayList;
        Intrinsics.d(requests, "requests");
        Rd.A0.I(requests);
        HttpURLConnection httpURLConnection2 = null;
        try {
            httpURLConnection = s(requests);
            exc = null;
        } catch (Exception e10) {
            exc = e10;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            P4.y.N(httpURLConnection2);
            throw th;
        }
        try {
            if (httpURLConnection != null) {
                arrayList = g(httpURLConnection, requests);
            } else {
                ArrayList Y10 = androidx.room.I.Y(requests.f58467c, null, new ya.i(exc));
                p(requests, Y10);
                arrayList = Y10;
            }
            P4.y.N(httpURLConnection);
            return arrayList;
        } catch (Throwable th3) {
            th = th3;
            httpURLConnection2 = httpURLConnection;
            P4.y.N(httpURLConnection2);
            throw th;
        }
    }

    public static ArrayList g(HttpURLConnection httpURLConnection, ya.x requests) {
        ArrayList Y10;
        Intrinsics.d(requests, "requests");
        ya.A a2 = ya.A.f58364a;
        InputStream inputStream = null;
        try {
            try {
            } catch (ya.i e10) {
                io.sentry.util.g gVar = Na.D.f10601c;
                io.sentry.util.g.m(a2, "Response", "Response <Error>: %s", e10);
                Y10 = androidx.room.I.Y(requests, httpURLConnection, e10);
            } catch (Exception e11) {
                io.sentry.util.g gVar2 = Na.D.f10601c;
                io.sentry.util.g.m(a2, "Response", "Response <Error>: %s", e11);
                Y10 = androidx.room.I.Y(requests, httpURLConnection, new ya.i(e11));
            }
            if (!ya.o.g()) {
                Log.e("ya.y", "GraphRequest can't be used when Facebook SDK isn't fully initialized");
                throw new ya.i("GraphRequest can't be used when Facebook SDK isn't fully initialized");
            }
            inputStream = httpURLConnection.getResponseCode() >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            Y10 = androidx.room.I.s0(inputStream, httpURLConnection, requests);
            P4.y.B(inputStream);
            httpURLConnection.disconnect();
            int size = requests.f58467c.size();
            if (size != Y10.size()) {
                throw new ya.i(String.format(Locale.US, "Received %d responses while expecting %d", Arrays.copyOf(new Object[]{Integer.valueOf(Y10.size()), Integer.valueOf(size)}, 2)));
            }
            p(requests, Y10);
            C5329c a10 = C5329c.f58398f.a();
            AccessToken accessToken = a10.f58402c;
            if (accessToken != null) {
                long time = new Date().getTime();
                if (accessToken.f26717f.f58414a && time - a10.f58404e.getTime() > 3600000 && time - accessToken.f26718g.getTime() > 86400000) {
                    if (Intrinsics.areEqual(Looper.getMainLooper(), Looper.myLooper())) {
                        a10.a();
                    } else {
                        new Handler(Looper.getMainLooper()).post(new io.sentry.android.core.D0(15, a10));
                    }
                }
            }
            return Y10;
        } catch (Throwable th2) {
            P4.y.B(null);
            throw th2;
        }
    }

    public static void h() {
        synchronized (za.j.f59114d) {
            if (za.j.f59113c != null) {
                return;
            }
            za.j.f59113c = new ScheduledThreadPoolExecutor(1);
            Unit unit = Unit.INSTANCE;
            Aa.a aVar = new Aa.a(12);
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = za.j.f59113c;
            if (scheduledThreadPoolExecutor == null) {
                throw new IllegalStateException("Required value was null.");
            }
            scheduledThreadPoolExecutor.scheduleAtFixedRate(aVar, 0L, 86400L, TimeUnit.SECONDS);
        }
    }

    public static boolean i(Object obj) {
        return (obj instanceof Bitmap) || (obj instanceof byte[]) || (obj instanceof Uri) || (obj instanceof ParcelFileDescriptor) || (obj instanceof GraphRequest$ParcelableResourceWithMimeType);
    }

    public static boolean j(Object obj) {
        return (obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Number) || (obj instanceof Date);
    }

    public static ya.v k(AccessToken accessToken, String str, ya.s sVar) {
        return new ya.v(accessToken, str, null, null, sVar);
    }

    public static ya.v l(AccessToken accessToken, String str, JSONObject jSONObject, ya.s sVar) {
        ya.v vVar = new ya.v(accessToken, str, null, ya.z.f58475b, sVar);
        vVar.f58455c = jSONObject;
        return vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m(org.json.JSONObject r7, java.lang.String r8, ya.u r9) {
        /*
            java.util.regex.Pattern r0 = ya.v.f58451k
            java.util.regex.Matcher r0 = r0.matcher(r8)
            boolean r1 = r0.matches()
            r2 = 1
            if (r1 == 0) goto L17
            java.lang.String r0 = r0.group(r2)
            java.lang.String r1 = "matcher.group(1)"
            kotlin.jvm.internal.Intrinsics.c(r0, r1)
            goto L18
        L17:
            r0 = r8
        L18:
            java.lang.String r1 = "me/"
            r3 = 0
            boolean r1 = kotlin.text.p.m1(r0, r1, r3)
            if (r1 != 0) goto L2c
            java.lang.String r1 = "/me/"
            boolean r0 = kotlin.text.p.m1(r0, r1, r3)
            if (r0 == 0) goto L2a
            goto L2c
        L2a:
            r8 = r3
            goto L42
        L2c:
            java.lang.String r0 = ":"
            r1 = 6
            int r0 = kotlin.text.StringsKt.E1(r8, r0, r3, r3, r1)
            java.lang.String r4 = "?"
            int r8 = kotlin.text.StringsKt.E1(r8, r4, r3, r3, r1)
            r1 = 3
            if (r0 <= r1) goto L2a
            r1 = -1
            if (r8 == r1) goto L41
            if (r0 >= r8) goto L2a
        L41:
            r8 = r2
        L42:
            java.util.Iterator r0 = r7.keys()
        L46:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L71
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r4 = r7.opt(r1)
            if (r8 == 0) goto L62
            java.lang.String r5 = "image"
            boolean r5 = kotlin.text.p.e1(r1, r5, r2)
            if (r5 == 0) goto L62
            r5 = r2
            goto L63
        L62:
            r5 = r3
        L63:
            java.lang.String r6 = "key"
            kotlin.jvm.internal.Intrinsics.c(r1, r6)
            java.lang.String r6 = "value"
            kotlin.jvm.internal.Intrinsics.c(r4, r6)
            n(r1, r4, r9, r5)
            goto L46
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4415t.m(org.json.JSONObject, java.lang.String, ya.u):void");
    }

    public static void n(String str, Object obj, ya.u uVar, boolean z5) {
        Class<?> cls = obj.getClass();
        if (JSONObject.class.isAssignableFrom(cls)) {
            JSONObject jSONObject = (JSONObject) obj;
            if (z5) {
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String format = String.format("%s[%s]", Arrays.copyOf(new Object[]{str, next}, 2));
                    Object opt = jSONObject.opt(next);
                    Intrinsics.c(opt, "jsonObject.opt(propertyName)");
                    n(format, opt, uVar, z5);
                }
                return;
            }
            if (jSONObject.has(User.JsonKeys.ID)) {
                String optString = jSONObject.optString(User.JsonKeys.ID);
                Intrinsics.c(optString, "jsonObject.optString(\"id\")");
                n(str, optString, uVar, z5);
                return;
            } else if (jSONObject.has("url")) {
                String optString2 = jSONObject.optString("url");
                Intrinsics.c(optString2, "jsonObject.optString(\"url\")");
                n(str, optString2, uVar, z5);
                return;
            } else {
                if (jSONObject.has("fbsdk:create_object")) {
                    String jSONObject2 = jSONObject.toString();
                    Intrinsics.c(jSONObject2, "jsonObject.toString()");
                    n(str, jSONObject2, uVar, z5);
                    return;
                }
                return;
            }
        }
        if (!JSONArray.class.isAssignableFrom(cls)) {
            if (String.class.isAssignableFrom(cls) || Number.class.isAssignableFrom(cls) || Boolean.class.isAssignableFrom(cls)) {
                uVar.e(str, obj.toString());
                return;
            }
            if (!Date.class.isAssignableFrom(cls)) {
                String str2 = ya.v.f58450j;
                HashSet hashSet = ya.o.f58431a;
                return;
            } else {
                String format2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ", Locale.US).format((Date) obj);
                Intrinsics.c(format2, "iso8601DateFormat.format(date)");
                uVar.e(str, format2);
                return;
            }
        }
        JSONArray jSONArray = (JSONArray) obj;
        int length = jSONArray.length();
        if (length <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            String format3 = String.format(Locale.ROOT, "%s[%d]", Arrays.copyOf(new Object[]{str, Integer.valueOf(i10)}, 2));
            Object opt2 = jSONArray.opt(i10);
            Intrinsics.c(opt2, "jsonArray.opt(i)");
            n(format3, opt2, uVar, z5);
            if (i11 >= length) {
                return;
            } else {
                i10 = i11;
            }
        }
    }

    public static void o(ya.x xVar, Na.D d7, int i10, URL url, FilterOutputStream filterOutputStream, boolean z5) {
        String b7;
        C0413j c0413j = new C0413j();
        c0413j.f5936c = filterOutputStream;
        c0413j.f5937d = d7;
        c0413j.f5934a = true;
        c0413j.f5935b = z5;
        if (i10 == 1) {
            ya.v vVar = (ya.v) xVar.f58467c.get(0);
            HashMap hashMap = new HashMap();
            for (String key : vVar.f58456d.keySet()) {
                Object obj = vVar.f58456d.get(key);
                if (i(obj)) {
                    Intrinsics.c(key, "key");
                    hashMap.put(key, new ya.r(vVar, obj));
                }
            }
            d7.b();
            Bundle bundle = vVar.f58456d;
            for (String key2 : bundle.keySet()) {
                Object obj2 = bundle.get(key2);
                if (j(obj2)) {
                    Intrinsics.c(key2, "key");
                    c0413j.l(key2, obj2, vVar);
                }
            }
            d7.b();
            q(hashMap, c0413j);
            JSONObject jSONObject = vVar.f58455c;
            if (jSONObject != null) {
                String path = url.getPath();
                Intrinsics.c(path, "url.path");
                m(jSONObject, path, c0413j);
                return;
            }
            return;
        }
        xVar.getClass();
        Iterator<E> it = xVar.iterator();
        while (true) {
            if (it.hasNext()) {
                AccessToken accessToken = ((ya.v) it.next()).f58453a;
                if (accessToken != null) {
                    b7 = accessToken.f26719h;
                    break;
                }
            } else {
                String str = ya.v.f58450j;
                b7 = ya.o.b();
                break;
            }
        }
        if (b7.length() == 0) {
            throw new ya.i("App ID was not specified at the request or Settings.");
        }
        c0413j.e("batch_app_id", b7);
        HashMap hashMap2 = new HashMap();
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = xVar.iterator();
        while (it2.hasNext()) {
            ya.v vVar2 = (ya.v) it2.next();
            vVar2.getClass();
            String str2 = ya.v.f58450j;
            JSONObject jSONObject2 = new JSONObject();
            String h6 = vVar2.h(String.format("https://graph.%s", Arrays.copyOf(new Object[]{ya.o.e()}, 1)));
            vVar2.a();
            Uri parse = Uri.parse(vVar2.b(h6, true));
            String format = String.format("%s?%s", Arrays.copyOf(new Object[]{parse.getPath(), parse.getQuery()}, 2));
            jSONObject2.put("relative_url", format);
            jSONObject2.put("method", vVar2.f58460h);
            AccessToken accessToken2 = vVar2.f58453a;
            if (accessToken2 != null) {
                Na.D.f10601c.p(accessToken2.f26716e);
            }
            ArrayList arrayList = new ArrayList();
            Iterator<String> it3 = vVar2.f58456d.keySet().iterator();
            while (it3.hasNext()) {
                Object obj3 = vVar2.f58456d.get(it3.next());
                if (i(obj3)) {
                    String format2 = String.format(Locale.ROOT, "%s%d", Arrays.copyOf(new Object[]{"file", Integer.valueOf(hashMap2.size())}, 2));
                    arrayList.add(format2);
                    hashMap2.put(format2, new ya.r(vVar2, obj3));
                }
            }
            if (!arrayList.isEmpty()) {
                jSONObject2.put("attached_files", TextUtils.join(",", arrayList));
            }
            JSONObject jSONObject3 = vVar2.f58455c;
            if (jSONObject3 != null) {
                ArrayList arrayList2 = new ArrayList();
                m(jSONObject3, format, new C0398g(14, arrayList2));
                jSONObject2.put("body", TextUtils.join(ContainerUtils.FIELD_DELIMITER, arrayList2));
            }
            jSONArray.put(jSONObject2);
        }
        String jSONArray2 = jSONArray.toString();
        Intrinsics.c(jSONArray2, "requestJsonArray.toString()");
        c0413j.e("batch", jSONArray2);
        d7.b();
        q(hashMap2, c0413j);
    }

    public static void p(ya.x requests, ArrayList arrayList) {
        Intrinsics.d(requests, "requests");
        ArrayList arrayList2 = requests.f58467c;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        if (size > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                ya.v vVar = (ya.v) arrayList2.get(i10);
                if (vVar.f58459g != null) {
                    arrayList3.add(new Pair(vVar.f58459g, arrayList.get(i10)));
                }
                if (i11 >= size) {
                    break;
                } else {
                    i10 = i11;
                }
            }
        }
        if (arrayList3.size() > 0) {
            io.sentry.android.core.internal.util.n nVar = new io.sentry.android.core.internal.util.n(7, arrayList3, requests);
            Handler handler = requests.f58465a;
            if ((handler == null ? null : Boolean.valueOf(handler.post(nVar))) == null) {
                nVar.run();
            }
        }
    }

    public static void q(HashMap hashMap, C0413j c0413j) {
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = ya.v.f58450j;
            if (i(((ya.r) entry.getValue()).b())) {
                c0413j.l((String) entry.getKey(), ((ya.r) entry.getValue()).b(), ((ya.r) entry.getValue()).a());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void r(java.net.HttpURLConnection r13, ya.x r14) {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4415t.r(java.net.HttpURLConnection, ya.x):void");
    }

    public static HttpURLConnection s(ya.x requests) {
        Intrinsics.d(requests, "requests");
        ArrayList arrayList = requests.f58467c;
        Iterator<E> it = requests.iterator();
        while (it.hasNext()) {
            ya.v vVar = (ya.v) it.next();
            if (ya.z.f58474a == vVar.f58460h && P4.y.l0(vVar.f58456d.getString("fields"))) {
                io.sentry.util.g gVar = Na.D.f10601c;
                StringBuilder sb2 = new StringBuilder("GET requests for /");
                String str = vVar.f58454b;
                if (str == null) {
                    str = "";
                }
                sb2.append(str);
                sb2.append(" should contain an explicit \"fields\" parameter.");
                io.sentry.util.g.n(ya.A.f58367d, "Request", sb2.toString());
            }
        }
        try {
            URL url = arrayList.size() == 1 ? new URL(((ya.v) arrayList.get(0)).g()) : new URL(String.format("https://graph.%s", Arrays.copyOf(new Object[]{ya.o.e()}, 1)));
            HttpURLConnection httpURLConnection = null;
            try {
                httpURLConnection = e(url);
                r(httpURLConnection, requests);
                return httpURLConnection;
            } catch (IOException e10) {
                P4.y.N(httpURLConnection);
                throw new ya.i("could not construct request body", e10);
            } catch (JSONException e11) {
                P4.y.N(httpURLConnection);
                throw new ya.i("could not construct request body", e11);
            }
        } catch (MalformedURLException e12) {
            throw new ya.i("could not construct URL for request", e12);
        }
    }

    @Override // r4.InterfaceC4696b
    public InterfaceC4697c a(C2.T t9) {
        return new C4779g((Context) t9.f2314c, (String) t9.f2315d, (Hh.H) t9.f2316e, t9.f2312a, t9.f2313b);
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f52832a) {
            case 0:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(59, "measurement.rb.attribution.query_parameters_to_remove", "").get();
            case 1:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(25, 0L, "measurement.rb.attribution.max_trigger_uris_queried_at_once").get()).longValue());
            case 2:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Boolean) C2246n1.f30329a.k0(10, "measurement.config.default_flag_values", true).get();
            case 3:
                List list4 = AbstractC4427z.f52944a;
                return (Boolean) com.google.android.gms.internal.measurement.J1.f29753c.get();
            case 4:
                List list5 = AbstractC4427z.f52944a;
                return Boolean.valueOf(com.google.android.gms.internal.measurement.E1.a());
            case 5:
                List list6 = AbstractC4427z.f52944a;
                C2117a2.f30130b.get();
                return (Boolean) C2137c2.f30166a.k0(6, "measurement.rb.attribution.service", true).get();
            case 6:
                List list7 = AbstractC4427z.f52944a;
                return Boolean.valueOf(C2147d2.a());
            case 7:
                List list8 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(0, 10000L, "measurement.ad_id_cache_time").get();
            default:
                return new Boolean(((Boolean) C2286r2.f30397a.get()).booleanValue());
        }
    }
}
