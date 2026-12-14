package com.google.firebase.messaging;

import L.C0558a;
import Vl.C1022m;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.LocaleList;
import android.util.Log;
import android.view.Choreographer;
import android.widget.ImageView;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.identity.C2111q;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dc.AbstractC2931r0;
import dc.AbstractC2932s;
import dc.C2886E;
import dc.C2907f;
import dc.C2914i0;
import de.C2957h;
import g2.ChoreographerFrameCallbackC3348a;
import j5.C3922b;
import j5.C3925e;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import k1.C4000a;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import l5.C4142a;
import me.C4253d;
import n5.AbstractC4340a;
import nc.E1;
import nc.G1;
import nc.Q0;
import nc.U;
import nf.C4430a;
import o2.C4479d;
import oj.RunnableC4534e;
import org.json.JSONException;
import org.json.JSONObject;
import rh.C4724c;
import rh.InterfaceC4723b;
import rh.InterfaceC4725d;
import v7.C5028a;
import vf.InterfaceC5061b;
import wf.AbstractC5109a;
import xe.C5200d;
import y7.C5324a;
import z1.C5369b;

/* renamed from: com.google.firebase.messaging.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2637g implements i5.f, Q0, U, pj.e, InterfaceC4723b, InterfaceC5061b {

    /* renamed from: e, reason: collision with root package name */
    public static C2637g f33116e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33117a;

    /* renamed from: b, reason: collision with root package name */
    public Object f33118b;

    /* renamed from: c, reason: collision with root package name */
    public Object f33119c;

    /* renamed from: d, reason: collision with root package name */
    public Object f33120d;

    public /* synthetic */ C2637g(int i10, boolean z5) {
        this.f33117a = i10;
    }

    public static final void d(C2637g c2637g, Network network, boolean z5) {
        Unit unit;
        boolean z6;
        Network[] allNetworks = ((ConnectivityManager) c2637g.f33118b).getAllNetworks();
        int length = allNetworks.length;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            Network network2 = allNetworks[i10];
            i10++;
            if (Intrinsics.areEqual(network2, network)) {
                z6 = z5;
            } else {
                NetworkCapabilities networkCapabilities = ((ConnectivityManager) c2637g.f33118b).getNetworkCapabilities(network2);
                z6 = networkCapabilities != null && networkCapabilities.hasCapability(12);
            }
            if (z6) {
                z10 = true;
                break;
            }
        }
        n5.k kVar = (n5.k) c2637g.f33119c;
        if (((a5.g) kVar.f52165b.get()) == null) {
            unit = null;
        } else {
            kVar.f52167d = z10;
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kVar.a();
        }
    }

    public static C3925e h(j5.j jVar, Throwable th2) {
        Drawable b7;
        if (th2 instanceof j5.m) {
            Drawable drawable = jVar.f49899z;
            C3922b c3922b = jVar.f49871B;
            Integer num = jVar.f49898y;
            c3922b.getClass();
            b7 = n5.d.b(jVar, drawable, num);
            if (b7 == null) {
                Drawable drawable2 = jVar.f49897x;
                Integer num2 = jVar.f49896w;
                c3922b.getClass();
                b7 = n5.d.b(jVar, drawable2, num2);
            }
        } else {
            Drawable drawable3 = jVar.f49897x;
            Integer num3 = jVar.f49896w;
            jVar.f49871B.getClass();
            b7 = n5.d.b(jVar, drawable3, num3);
        }
        return new C3925e(b7, jVar, th2);
    }

    public static boolean n(j5.j jVar, Bitmap.Config config) {
        if (config == Bitmap.Config.HARDWARE) {
            if (!jVar.f49887k) {
                return false;
            }
            C4142a c4142a = jVar.f49879c;
            if (c4142a instanceof C4142a) {
                ImageView imageView = c4142a.f51282b;
                if (imageView.isAttachedToWindow() && !imageView.isHardwareAccelerated()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void u(HashMap hashMap) {
        if (!"websocket".equals(hashMap.get("upgrade"))) {
            throw new C4253d("connection failed: missing header field in server handshake: Upgrade");
        }
        if (!"upgrade".equals(hashMap.get("connection"))) {
            throw new C4253d("connection failed: missing header field in server handshake: Connection");
        }
    }

    public static void v(String str) {
        int parseInt = Integer.parseInt(str.substring(9, 12));
        if (parseInt == 407) {
            throw new C4253d("connection failed: proxy authentication not supported");
        }
        if (parseInt == 404) {
            throw new C4253d("connection failed: 404 not found");
        }
        if (parseInt != 101) {
            throw new C4253d(j0.f.f(parseInt, "connection failed: unknown status code "));
        }
    }

    public static wb.f x(Class cls) {
        try {
            return (wb.f) cls.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e10) {
            if (e10 instanceof InstantiationException) {
                throw new IllegalArgumentException("dataType doesn't have default constructor", e10);
            }
            if (e10 instanceof IllegalAccessException) {
                throw new IllegalArgumentException("dataType default constructor is not accessible", e10);
            }
            if (e10 instanceof ReflectiveOperationException) {
                throw new IllegalArgumentException("Linkage exception", e10);
            }
            throw new RuntimeException(e10);
        }
    }

    @Override // vf.InterfaceC5061b
    public String a(String str, String str2) {
        R6.p pVar;
        String str3 = (String) this.f33119c;
        Context context = (Context) this.f33118b;
        if (((R6.p) this.f33120d) == null) {
            String a2 = r0.r.a(context, str3, "agc_plugin_", "crypto_component");
            if (a2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(new String(AbstractC5109a.a(a2), "utf-8"));
                    pVar = new R6.p(new nh.i(jSONObject.getString("rx"), jSONObject.getString("ry"), jSONObject.getString("rz"), jSONObject.getString("salt"), jSONObject.getString("algorithm"), jSONObject.getInt("iterationCount")));
                } catch (UnsupportedEncodingException | IllegalArgumentException | JSONException e10) {
                    Log.e("AGC_FlexibleDecrypt", "FlexibleDecrypt exception: " + e10.getMessage());
                }
                this.f33120d = pVar;
            }
            pVar = null;
            this.f33120d = pVar;
        }
        if (((R6.p) this.f33120d) == null) {
            Log.w("AGC_FlexibleDecrypt", "decrypt Flexible Decrypt error, use old instead");
            this.f33120d = new R6.p(new nh.i(r0.r.a(context, str3, "agc_", "/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138"), r0.r.a(context, str3, "agc_", "/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C"), r0.r.a(context, str3, "agc_", "/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B"), r0.r.a(context, str3, "agc_", "/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD"), "PBKDF2WithHmacSHA1", 5000));
        }
        return ((R6.p) this.f33120d).n(r0.r.a(context, str3, "agc_plugin_", str), str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011a  */
    /* JADX WARN: Type inference failed for: r13v11, types: [java.lang.String] */
    @Override // nc.Q0, nc.U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.String r10, int r11, java.lang.Throwable r12, byte[] r13, java.util.Map r14) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.C2637g.b(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    @Override // pj.e
    public void c(Object obj) {
        oj.h hVar = (oj.h) this.f33118b;
        try {
            if (obj instanceof String) {
                Tl.g gVar = hVar.f53584o;
                gVar.getClass();
                C1022m c1022m = C1022m.f17163d;
                gVar.h(1, C5200d.f((String) obj));
            } else if (obj instanceof byte[]) {
                Tl.g gVar2 = hVar.f53584o;
                byte[] bArr = (byte[]) obj;
                byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.c(copyOf, "copyOf(...)");
                gVar2.h(2, new C1022m(copyOf));
            }
        } catch (IllegalStateException unused) {
            oj.h.f53583p.fine("websocket closed before we could write");
        }
        int[] iArr = (int[]) this.f33119c;
        int i10 = iArr[0] - 1;
        iArr[0] = i10;
        if (i10 == 0) {
            ((RunnableC4534e) this.f33120d).run();
        }
    }

    @Override // i5.f
    public boolean e() {
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f33118b;
        Network[] allNetworks = connectivityManager.getAllNetworks();
        int length = allNetworks.length;
        int i10 = 0;
        while (i10 < length) {
            Network network = allNetworks[i10];
            i10++;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities != null && networkCapabilities.hasCapability(12)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x005a A[Catch: LinkageError -> 0x0029, Exception -> 0x002b, CancellationException -> 0x002d, TryCatch #2 {CancellationException -> 0x002d, Exception -> 0x002b, LinkageError -> 0x0029, blocks: (B:10:0x0025, B:11:0x0056, B:13:0x005a, B:16:0x005f, B:21:0x003a), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f A[Catch: LinkageError -> 0x0029, Exception -> 0x002b, CancellationException -> 0x002d, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x002d, Exception -> 0x002b, LinkageError -> 0x0029, blocks: (B:10:0x0025, B:11:0x0056, B:13:0x005a, B:16:0x005f, B:21:0x003a), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object f(Cj.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof V7.t
            if (r0 == 0) goto L13
            r0 = r8
            V7.t r0 = (V7.t) r0
            int r1 = r0.f16881l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f16881l = r1
            goto L18
        L13:
            V7.t r0 = new V7.t
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f16879j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f16881l
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r8)     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            goto L56
        L29:
            r8 = move-exception
            goto L71
        L2b:
            r8 = move-exception
            goto L7c
        L2d:
            r8 = move-exception
            goto L87
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L37:
            kotlin.ResultKt.a(r8)
            ci.y0 r8 = com.checkout.risk.w.f26633b     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.Object r2 = r7.f33118b     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            android.content.Context r2 = (android.content.Context) r2     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            com.checkout.risk.x r4 = new com.checkout.risk.x     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.Object r5 = r7.f33119c     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.Object r6 = r7.f33120d     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            com.checkout.risk.y r6 = (com.checkout.risk.y) r6     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            r4.<init>(r5, r6)     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            r0.f16881l = r3     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.Object r8 = r8.f(r2, r4, r0)     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            if (r8 != r1) goto L56
            return r1
        L56:
            com.checkout.risk.w r8 = (com.checkout.risk.w) r8     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            if (r8 == 0) goto L5f
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            return r8
        L5f:
            kotlin.Result$Companion r8 = kotlin.Result.INSTANCE     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.String r0 = "Risk.getInstance() returned null"
            r8.<init>(r0)     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)     // Catch: java.lang.LinkageError -> L29 java.lang.Exception -> L2b java.util.concurrent.CancellationException -> L2d
            return r8
        L71:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)
            goto L86
        L7c:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r8)
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)
        L86:
            return r8
        L87:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.C2637g.f(Cj.c):java.lang.Object");
    }

    public void g(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        HashMap hashMap = (HashMap) this.f33118b;
        ve.g gVar = new ve.g(byteArrayOutputStream, hashMap, (HashMap) this.f33119c, (se.d) this.f33120d);
        if (obj == null) {
            return;
        }
        se.d dVar = (se.d) hashMap.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, gVar);
        } else {
            throw new se.b("No encoder for " + obj.getClass());
        }
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        switch (this.f33117a) {
            case 18:
                long b7 = p0.h.b();
                if (b7 == p0.k.f53808a) {
                    return this.f33120d;
                }
                p0.j jVar = (p0.j) ((AtomicReference) this.f33118b).get();
                int a2 = jVar.a(b7);
                if (a2 >= 0) {
                    return jVar.f53807c[a2];
                }
                return null;
            default:
                C5028a apiClientImpl = (C5028a) ((InterfaceC4725d) this.f33118b).get();
                L8.a aVar = (L8.a) ((C4479d) this.f33119c).get();
                K8.c logger = (K8.c) ((C4724c) this.f33120d).f54621a;
                Intrinsics.d(apiClientImpl, "apiClientImpl");
                Intrinsics.d(logger, "logger");
                return new C5324a(apiClientImpl, aVar, logger);
        }
    }

    public void i(C3.h hVar, boolean z5) {
        if (z5) {
            ((de.p) hVar.f2541c).b(this, hVar.f2540b);
        }
        for (Object obj : ((ge.i) this.f33120d).f45328a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            new C2637g((le.c) entry.getKey(), this, (ge.i) entry.getValue(), 5).i(hVar, true);
        }
    }

    public k1.b j() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((ie.i) this.f33120d)) {
            try {
                k1.b bVar = (k1.b) this.f33119c;
                if (bVar != null && localeList == ((LocaleList) this.f33118b)) {
                    return bVar;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(new C4000a(localeList.get(i10)));
                }
                k1.b bVar2 = new k1.b(arrayList);
                this.f33118b = localeList;
                this.f33119c = bVar2;
                return bVar2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public byte[] k() {
        HashMap hashMap = (HashMap) this.f33120d;
        URI uri = (URI) this.f33118b;
        String path = uri.getPath();
        String query = uri.getQuery();
        StringBuilder m = j0.f.m(path);
        m.append(query == null ? "" : "?".concat(query));
        String sb2 = m.toString();
        String host = uri.getHost();
        if (uri.getPort() != -1) {
            StringBuilder o3 = j0.f.o(host, ":");
            o3.append(uri.getPort());
            host = o3.toString();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("Host", host);
        linkedHashMap.put("Upgrade", "websocket");
        linkedHashMap.put("Connection", "Upgrade");
        linkedHashMap.put("Sec-WebSocket-Version", "13");
        linkedHashMap.put("Sec-WebSocket-Key", (String) this.f33119c);
        for (String str : hashMap.keySet()) {
            if (!linkedHashMap.containsKey(str)) {
                linkedHashMap.put(str, (String) hashMap.get(str));
            }
        }
        StringBuilder m6 = j0.f.m(A.B.m("GET ", sb2, " HTTP/1.1\r\n"));
        String str2 = new String();
        for (String str3 : linkedHashMap.keySet()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(str2);
            sb3.append(str3);
            sb3.append(": ");
            str2 = A.B.q(sb3, (String) linkedHashMap.get(str3), "\r\n");
        }
        m6.append(str2);
        byte[] bytes = j0.f.h(m6.toString(), "\r\n").getBytes(Charset.defaultCharset());
        byte[] bArr = new byte[bytes.length];
        System.arraycopy(bytes, 0, bArr, 0, bytes.length);
        return bArr;
    }

    public C2957h l() {
        le.c cVar = (le.c) this.f33118b;
        C2637g c2637g = (C2637g) this.f33119c;
        if (c2637g == null) {
            return cVar != null ? new C2957h(cVar) : C2957h.f42393d;
        }
        ge.k.c(cVar != null);
        return c2637g.l().r(cVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(86:5|(4:7|(1:9)|10|(2:12|(2:13|(2:15|(3:17|18|(1:20)(0))(1:21))(1:22)))(0))(0)|23|(83:275|276|(1:27)|28|29|30|(1:32)|272|34|35|36|37|38|(74:251|(67:253|(1:255)|41|(1:43)|44|(1:46)|47|(2:49|(1:235)(57:53|54|(1:56)|57|(1:59)(2:225|(1:230)(1:229))|60|(1:62)|63|(1:65)(5:213|(1:215)|216|(1:218)(1:224)|(1:220)(2:221|(1:223)))|66|(1:68)(6:195|(4:198|(2:206|207)(1:204)|205|196)|208|209|(1:211)|212)|69|(1:71)(1:194)|(1:73)|74|(40:190|191|(1:80)|81|(1:83)|84|(34:181|(1:185)|(1:88)|89|(30:176|(1:180)|(1:93)|94|(26:173|(1:175)|(1:98)|99|(22:169|170|(1:103)|104|(3:159|160|(19:162|(1:164)|165|(1:108)|109|(4:144|145|146|(2:148|(13:150|(3:113|(1:118)(1:116)|117)|119|(1:121)|122|(1:124)|125|(1:143)|127|(4:132|133|(1:135)(1:138)|136)|129|130|131)(2:151|152))(2:153|154))|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)(2:166|167))|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|76|(40:186|187|(0)|81|(0)|84|(0)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|78|(0)|81|(0)|84|(0)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131))(1:250)|236|(2:245|246)|(1:244)(1:243)|54|(0)|57|(0)(0)|60|(0)|63|(0)(0)|66|(0)(0)|69|(0)(0)|(0)|74|(0)|76|(0)|78|(0)|81|(0)|84|(0)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|256|(70:258|(1:260)|41|(0)|44|(0)|47|(0)(0)|236|(1:238)|245|246|(1:241)|244|54|(0)|57|(0)(0)|60|(0)|63|(0)(0)|66|(0)(0)|69|(0)(0)|(0)|74|(0)|76|(0)|78|(0)|81|(0)|84|(0)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)(1:268)|261|(3:263|(1:265)(1:267)|266)|41|(0)|44|(0)|47|(0)(0)|236|(0)|245|246|(0)|244|54|(0)|57|(0)(0)|60|(0)|63|(0)(0)|66|(0)(0)|69|(0)(0)|(0)|74|(0)|76|(0)|78|(0)|81|(0)|84|(0)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|40|41|(0)|44|(0)|47|(0)(0)|236|(0)|245|246|(0)|244|54|(0)|57|(0)(0)|60|(0)|63|(0)(0)|66|(0)(0)|69|(0)(0)|(0)|74|(0)|76|(0)|78|(0)|81|(0)|84|(0)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131)|25|(0)|28|29|30|(0)|272|34|35|36|37|38|(0)|40|41|(0)|44|(0)|47|(0)(0)|236|(0)|245|246|(0)|244|54|(0)|57|(0)(0)|60|(0)|63|(0)(0)|66|(0)(0)|69|(0)(0)|(0)|74|(0)|76|(0)|78|(0)|81|(0)|84|(0)|86|(0)|89|(0)|91|(0)|94|(0)|96|(0)|99|(0)|101|(0)|104|(0)|106|(0)|109|(0)|111|(0)|119|(0)|122|(0)|125|(0)|127|(0)|129|130|131) */
    /* JADX WARN: Code restructure failed: missing block: B:248:0x020e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:249:0x020f, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x00cd, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:274:0x00ce, code lost:
    
        android.util.Log.w("FirebaseMessaging", "Couldn't get own application info: " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c9, code lost:
    
        if (r0 != null) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x05c8  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x05d2  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x05fb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x04e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x04a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0398 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7 A[Catch: NameNotFoundException -> 0x00cd, TRY_LEAVE, TryCatch #12 {NameNotFoundException -> 0x00cd, blocks: (B:30:0x00c1, B:32:0x00c7), top: B:29:0x00c1 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0425  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x045f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x048e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m() {
        /*
            Method dump skipped, instructions count: 1656
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.C2637g.m():boolean");
    }

    public boolean o(A1.e eVar, y1.d dVar, boolean z5) {
        C5369b c5369b = (C5369b) this.f33119c;
        int[] iArr = dVar.c0;
        int[] iArr2 = dVar.f58097l;
        c5369b.f58673a = iArr[0];
        c5369b.f58674b = iArr[1];
        c5369b.f58675c = dVar.l();
        c5369b.f58676d = dVar.i();
        c5369b.f58681i = false;
        c5369b.f58682j = z5;
        boolean z6 = c5369b.f58673a == 3;
        boolean z10 = c5369b.f58674b == 3;
        boolean z11 = z6 && dVar.f58070L > BitmapDescriptorFactory.HUE_RED;
        boolean z12 = z10 && dVar.f58070L > BitmapDescriptorFactory.HUE_RED;
        if (z11 && iArr2[0] == 4) {
            c5369b.f58673a = 1;
        }
        if (z12 && iArr2[1] == 4) {
            c5369b.f58674b = 1;
        }
        eVar.a(dVar, c5369b);
        dVar.y(c5369b.f58677e);
        dVar.v(c5369b.f58678f);
        dVar.f58105w = c5369b.f58680h;
        int i10 = c5369b.f58679g;
        dVar.f58074P = i10;
        dVar.f58105w = i10 > 0;
        c5369b.f58682j = false;
        return c5369b.f58681i;
    }

    public j5.n p(j5.j jVar, k5.f fVar) {
        Bitmap.Config config = ((jVar.f49882f.isEmpty() || ArraysKt.s(n5.f.f52153a, jVar.f49881e)) && n(jVar, jVar.f49881e) && ((im.c) this.f33120d).g(fVar)) ? jVar.f49881e : Bitmap.Config.ARGB_8888;
        int i10 = ((n5.k) this.f33119c).f52167d ? jVar.f49875F : 4;
        boolean z5 = jVar.f49888l && jVar.f49882f.isEmpty() && config != Bitmap.Config.ALPHA_8;
        Zl.b bVar = fVar.f50532a;
        k5.b bVar2 = k5.b.f50528a;
        return new j5.n(jVar.f49877a, config, fVar, (Intrinsics.areEqual(bVar, bVar2) || Intrinsics.areEqual(fVar.f50533b, bVar2)) ? 2 : jVar.f49876G, n5.d.a(jVar), z5, jVar.m, jVar.f49884h, jVar.f49885i, jVar.f49894t, jVar.f49873D, jVar.f49874E, i10);
    }

    public void q(Object obj) {
        long b7 = p0.h.b();
        if (b7 == p0.k.f53808a) {
            this.f33120d = obj;
            return;
        }
        synchronized (this.f33119c) {
            p0.j jVar = (p0.j) ((AtomicReference) this.f33118b).get();
            int a2 = jVar.a(b7);
            if (a2 >= 0) {
                jVar.f53807c[a2] = obj;
            } else {
                ((AtomicReference) this.f33118b).set(jVar.b(b7, obj));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public void r(y1.e eVar, int i10, int i11) {
        int i12 = eVar.f58075Q;
        int i13 = eVar.f58076R;
        eVar.f58075Q = 0;
        eVar.f58076R = 0;
        eVar.y(i10);
        eVar.v(i11);
        if (i12 < 0) {
            eVar.f58075Q = 0;
        } else {
            eVar.f58075Q = i12;
        }
        if (i13 < 0) {
            eVar.f58076R = 0;
        } else {
            eVar.f58076R = i13;
        }
        ((y1.e) this.f33120d).E();
    }

    public C2637g s(C2957h c2957h) {
        le.c x10 = c2957h.x();
        C2637g c2637g = this;
        while (true) {
            ge.i iVar = (ge.i) c2637g.f33120d;
            if (x10 == null) {
                return c2637g;
            }
            C2637g c2637g2 = new C2637g(x10, c2637g, iVar.f45328a.containsKey(x10) ? (ge.i) iVar.f45328a.get(x10) : new ge.i(), 5);
            c2957h = c2957h.A();
            x10 = c2957h.x();
            c2637g = c2637g2;
        }
    }

    @Override // i5.f
    public void shutdown() {
        ((ConnectivityManager) this.f33118b).unregisterNetworkCallback((R6.o) this.f33120d);
    }

    public void t() {
        ge.i iVar = (ge.i) this.f33120d;
        C2637g c2637g = (C2637g) this.f33119c;
        if (c2637g != null) {
            le.c cVar = (le.c) this.f33118b;
            ge.i iVar2 = (ge.i) c2637g.f33120d;
            boolean z5 = iVar.f45329b == null && iVar.f45328a.isEmpty();
            HashMap hashMap = iVar2.f45328a;
            boolean containsKey = hashMap.containsKey(cVar);
            if (z5 && containsKey) {
                hashMap.remove(cVar);
                c2637g.t();
            } else {
                if (z5 || containsKey) {
                    return;
                }
                hashMap.put(cVar, iVar);
                c2637g.t();
            }
        }
    }

    public String toString() {
        switch (this.f33117a) {
            case 2:
                String valueOf = String.valueOf((List) this.f33118b);
                String valueOf2 = String.valueOf((Map) this.f33119c);
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + valueOf.length() + 18);
                sb2.append("Rules: ");
                sb2.append(valueOf);
                sb2.append("\n  Macros: ");
                sb2.append(valueOf2);
                return sb2.toString();
            case 5:
                le.c cVar = (le.c) this.f33118b;
                StringBuilder v10 = Rh.C.v("", cVar == null ? "<anon>" : cVar.f51393a, "\n");
                v10.append(((ge.i) this.f33120d).a("\t"));
                return v10.toString();
            default:
                return super.toString();
        }
    }

    public wb.c w() {
        wb.c cVar;
        synchronized (this) {
            if (((wb.b) this.f33118b) == null) {
                wb.b B10 = wb.b.B((Context) this.f33119c);
                this.f33118b = B10;
                AbstractC2931r0.f42223b = new C2886E(4);
                if (!B10.f56985g) {
                    Object obj = AbstractC2932s.f42235b.f17009a;
                    new StringBuilder(String.valueOf((String) obj).length() + 112);
                    B10.f56985g = true;
                }
                wb.b bVar = (wb.b) this.f33118b;
                synchronized (bVar) {
                    cVar = new wb.c((C2907f) bVar.f42132d);
                    cVar.b3();
                }
                this.f33120d = cVar;
            }
        }
        return (wb.c) this.f33120d;
    }

    public C2637g(Context context, String str) {
        this.f33117a = 22;
        this.f33118b = context;
        this.f33119c = str;
    }

    public /* synthetic */ C2637g(Object obj, Object obj2, Object obj3, int i10) {
        this.f33117a = i10;
        this.f33118b = obj;
        this.f33119c = obj2;
        this.f33120d = obj3;
    }

    public C2637g(Context context, String publicKey, com.checkout.risk.y yVar) {
        this.f33117a = 13;
        Intrinsics.d(context, "context");
        Intrinsics.d(publicKey, "publicKey");
        this.f33118b = context;
        this.f33119c = publicKey;
        this.f33120d = yVar;
    }

    public C2637g(ArrayList arrayList, HashMap hashMap, String str) {
        this.f33117a = 2;
        this.f33118b = Collections.unmodifiableList(arrayList);
        this.f33119c = Collections.unmodifiableMap(hashMap);
        this.f33120d = str;
    }

    public C2637g(E1 e12, String str, G1 g12) {
        this.f33117a = 16;
        this.f33118b = str;
        this.f33119c = g12;
        this.f33120d = e12;
    }

    public C2637g(C4430a c4430a, InterfaceC4725d interfaceC4725d, C4479d c4479d, C4724c c4724c) {
        this.f33117a = 19;
        this.f33118b = interfaceC4725d;
        this.f33119c = c4479d;
        this.f33120d = c4724c;
    }

    public C2637g(a5.g gVar, n5.k kVar) {
        Object iVar;
        this.f33117a = 9;
        this.f33118b = gVar;
        this.f33119c = kVar;
        int i10 = Build.VERSION.SDK_INT;
        if (AbstractC4340a.f52146a) {
            iVar = new n5.h(false);
        } else if (i10 != 26 && i10 != 27) {
            iVar = new n5.h(true);
        } else {
            iVar = new n5.i();
        }
        this.f33120d = iVar;
    }

    public C2637g(C2914i0 c2914i0, Clock clock) {
        this.f33117a = 21;
        Preconditions.checkNotNull(c2914i0);
        Preconditions.checkNotNull(clock);
        this.f33118b = clock;
        this.f33119c = new HashMap();
        this.f33120d = new ArrayList();
    }

    public C2637g(int i10) {
        this.f33117a = i10;
        switch (i10) {
            case 12:
                this.f33118b = new WeakHashMap();
                this.f33119c = new WeakHashMap();
                this.f33120d = new WeakHashMap();
                break;
            case 18:
                this.f33118b = new AtomicReference(p0.h.f53793b);
                this.f33119c = new Object();
                break;
            default:
                this.f33120d = new ie.i(16);
                break;
        }
    }

    public C2637g(FirebaseMessagingService firebaseMessagingService, C2111q c2111q, ExecutorService executorService) {
        this.f33117a = 0;
        this.f33118b = executorService;
        this.f33119c = firebaseMessagingService;
        this.f33120d = c2111q;
    }

    public C2637g(Context context, LocationManager locationManager) {
        this.f33117a = 11;
        this.f33120d = new C0558a();
        this.f33118b = context;
        this.f33119c = locationManager;
    }

    public C2637g(ConnectivityManager connectivityManager, n5.k kVar) {
        this.f33117a = 7;
        this.f33118b = connectivityManager;
        this.f33119c = kVar;
        R6.o oVar = new R6.o(3, this);
        this.f33120d = oVar;
        connectivityManager.registerNetworkCallback(new NetworkRequest.Builder().addCapability(12).build(), oVar);
    }

    public C2637g(y1.e eVar) {
        this.f33117a = 23;
        this.f33118b = new ArrayList();
        this.f33119c = new C5369b();
        this.f33120d = eVar;
    }

    public C2637g(C2111q c2111q) {
        this.f33117a = 4;
        this.f33117a = 4;
        this.f33118b = c2111q;
        this.f33119c = Choreographer.getInstance();
        this.f33120d = new ChoreographerFrameCallbackC3348a(0, this);
    }
}
