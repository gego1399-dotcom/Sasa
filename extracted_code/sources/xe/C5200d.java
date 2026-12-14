package xe;

import A2.k;
import Ca.h;
import Em.ExecutorC0296a;
import Gl.B;
import Na.M;
import P4.y;
import Rh.J;
import Vl.AbstractC1011b;
import Vl.C1019j;
import Vl.C1022m;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import androidx.room.I;
import com.adjust.sdk.Constants;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.gms.internal.measurement.AbstractC2320u6;
import com.google.android.gms.internal.measurement.B1;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2290r6;
import com.google.android.gms.internal.measurement.C2355y1;
import com.google.android.gms.internal.measurement.E0;
import com.google.android.gms.internal.measurement.H6;
import com.google.android.gms.internal.measurement.X1;
import com.google.android.gms.internal.measurement.Z1;
import com.google.gson.internal.n;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.x;
import kotlin.jvm.internal.Intrinsics;
import nc.AbstractC4427z;
import nc.InterfaceC4410q;
import org.json.JSONArray;
import t2.InterfaceC4844b;

/* renamed from: xe.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5200d implements InterfaceC4844b, n, lb.b, InterfaceC4410q {

    /* renamed from: b, reason: collision with root package name */
    public static C5200d f57517b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57518c = new C5200d(15);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57519d = new C5200d(16);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57520e = new C5200d(17);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57521f = new C5200d(18);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57522g = new C5200d(19);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57523h = new C5200d(20);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57524i = new C5200d(21);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57525j = new C5200d(22);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57526k = new C5200d(23);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57527l = new C5200d(24);
    public static final /* synthetic */ C5200d m = new C5200d(25);
    public static final /* synthetic */ C5200d n = new C5200d(26);

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57528o = new C5200d(27);

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57529p = new C5200d(28);

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ C5200d f57530q = new C5200d(29);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57531a;

    public /* synthetic */ C5200d(int i10) {
        this.f57531a = i10;
    }

    public static ArrayList a(List protocols) {
        int collectionSizeOrDefault;
        Intrinsics.d(protocols, "protocols");
        ArrayList arrayList = new ArrayList();
        for (Object obj : protocols) {
            if (((B) obj) != B.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((B) it.next()).f5822a);
        }
        return arrayList2;
    }

    public static byte[] c(List protocols) {
        Intrinsics.d(protocols, "protocols");
        C1019j c1019j = new C1019j();
        Iterator it = a(protocols).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            c1019j.v(str.length());
            c1019j.i0(str);
        }
        return c1019j.j(c1019j.f17162b);
    }

    public static C1022m d(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (Wl.b.a(str.charAt(i11 + 1)) + (Wl.b.a(str.charAt(i11)) << 4));
        }
        return new C1022m(bArr);
    }

    public static C1022m f(String str) {
        Intrinsics.d(str, "<this>");
        byte[] bytes = str.getBytes(kotlin.text.a.f50919a);
        Intrinsics.c(bytes, "getBytes(...)");
        C1022m c1022m = new C1022m(bytes);
        c1022m.f17166c = str;
        return c1022m;
    }

    public static String g(Context context, Uri uri) {
        try {
            String extensionFromMimeType = uri.getScheme().equals(RemoteMessageConst.Notification.CONTENT) ? MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri)) : MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(new File(uri.getPath())).toString());
            if (extensionFromMimeType == null || extensionFromMimeType.isEmpty()) {
                return null;
            }
            return "." + p(extensionFromMimeType);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0061, code lost:
    
        r14.close();
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x006b A[Catch: all -> 0x0081, TryCatch #1 {all -> 0x0081, blocks: (B:5:0x000d, B:54:0x004f, B:11:0x0065, B:13:0x006b, B:16:0x0084, B:17:0x00a7, B:26:0x00d3, B:40:0x00e5, B:39:0x00e2, B:42:0x008b, B:45:0x009d, B:46:0x0099, B:9:0x0061, B:65:0x005e, B:64:0x005b, B:34:0x00dc, B:48:0x0039, B:50:0x003f, B:53:0x0047, B:59:0x0055, B:20:0x00bf, B:21:0x00c1, B:23:0x00c8, B:25:0x00cc), top: B:4:0x000d, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c8 A[Catch: all -> 0x00da, LOOP:0: B:21:0x00c1->B:23:0x00c8, LOOP_END, TryCatch #4 {all -> 0x00da, blocks: (B:20:0x00bf, B:21:0x00c1, B:23:0x00c8, B:25:0x00cc), top: B:19:0x00bf, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String j(android.content.Context r13, android.net.Uri r14) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xe.C5200d.j(android.content.Context, android.net.Uri):java.lang.String");
    }

    public static boolean k() {
        return Intrinsics.areEqual("Dalvik", System.getProperty("java.vm.name"));
    }

    public static boolean l(Context context, Uri uri, cb.a aVar) {
        Intrinsics.d(context, "context");
        Intrinsics.d(uri, "uri");
        Intent intent = new Intent("android.intent.action.VIEW");
        if (aVar != null) {
            Km.f d7 = aVar.d();
            if (d7 != null && Intrinsics.areEqual(d7.E(), Boolean.TRUE)) {
                Map z5 = d7.z();
                if (z5 != null) {
                    intent.putExtra("com.android.browser.headers", Hf.c.q(z5));
                }
            } else {
                intent = null;
            }
        }
        if (intent == null) {
            return false;
        }
        intent.setData(uri);
        context.startActivity(intent);
        return true;
    }

    public static C1022m m(int i10, byte[] bArr) {
        if (i10 == -1234567890) {
            i10 = bArr.length;
        }
        AbstractC1011b.e(bArr.length, 0, i10);
        return new C1022m(ArraysKt.copyOfRange(bArr, 0, i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static Yj.d n(java.lang.String r7, zk.C5432c r8) {
        /*
            java.lang.String r0 = "packageFqName"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            Yj.e[] r0 = Yj.e.values()
            int r1 = r0.length
            r2 = 0
            r3 = r2
        Lc:
            r4 = 0
            if (r3 >= r1) goto L25
            r5 = r0[r3]
            zk.c r6 = r5.f18964a
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r8)
            if (r6 == 0) goto L22
            java.lang.String r6 = r5.f18965b
            boolean r6 = kotlin.text.p.m1(r7, r6, r2)
            if (r6 == 0) goto L22
            goto L26
        L22:
            int r3 = r3 + 1
            goto Lc
        L25:
            r5 = r4
        L26:
            if (r5 != 0) goto L29
            goto L69
        L29:
            java.lang.String r8 = r5.f18965b
            int r8 = r8.length()
            java.lang.String r7 = r7.substring(r8)
            java.lang.String r8 = "this as java.lang.String).substring(startIndex)"
            kotlin.jvm.internal.Intrinsics.c(r7, r8)
            int r8 = r7.length()
            if (r8 != 0) goto L40
        L3e:
            r7 = r4
            goto L5d
        L40:
            int r8 = r7.length()
            r0 = r2
        L45:
            if (r2 >= r8) goto L59
            char r1 = r7.charAt(r2)
            int r1 = r1 + (-48)
            if (r1 < 0) goto L3e
            r3 = 10
            if (r1 >= r3) goto L3e
            int r0 = r0 * 10
            int r0 = r0 + r1
            int r2 = r2 + 1
            goto L45
        L59:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        L5d:
            if (r7 == 0) goto L69
            int r7 = r7.intValue()
            Yj.d r8 = new Yj.d
            r8.<init>(r5, r7)
            return r8
        L69:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: xe.C5200d.n(java.lang.String, zk.c):Yj.d");
    }

    public static File o(String str, String str2) {
        File file = new File(str);
        if (file.getCanonicalPath().startsWith(str2)) {
            return file;
        }
        throw new IllegalArgumentException("Trying to open path outside of the expected directory. File: " + file.getCanonicalPath() + " was expected to be within directory: " + str2 + ".");
    }

    public static String p(String str) {
        if (str == null) {
            return null;
        }
        String[] strArr = {"..", "/"};
        String str2 = str.split("/")[r4.length - 1];
        for (int i10 = 0; i10 < 2; i10++) {
            str2 = str2.replace(strArr[i10], "_");
        }
        return str2;
    }

    public static void q() {
        File[] listFiles;
        if (y.j0()) {
            return;
        }
        File z5 = k.z();
        if (z5 == null) {
            listFiles = new File[0];
        } else {
            listFiles = z5.listFiles(new M(3));
            if (listFiles == null) {
                listFiles = new File[0];
            }
        }
        ArrayList arrayList = new ArrayList(listFiles.length);
        for (File file : listFiles) {
            arrayList.add(AbstractC2205j0.z(file));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((Pa.c) next).c()) {
                arrayList2.add(next);
            }
        }
        List w02 = CollectionsKt.w0(arrayList2, new O1.b(3));
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = I.U1(0, Math.min(w02.size(), 5)).iterator();
        while (((Qj.f) it2).f12962c) {
            jSONArray.put(w02.get(((x) it2).nextInt()));
        }
        k.U("crash_reports", jSONArray, new Qa.b(1, w02));
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f57531a) {
            case 15:
                return new Boolean(B1.a());
            case 16:
                List list = AbstractC4427z.f52944a;
                return C2355y1.a();
            case 17:
                List list2 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(68, 10000L, "measurement.upload.max_conversions_per_day").get()).longValue());
            case 18:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(44, "measurement.sgtm.service_upload_apps_list", "").get();
            case 19:
                List list4 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(41, 1800000L, "measurement.sgtm.batch.retry_interval").get();
            case 20:
                List list5 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(50, 5000L, "measurement.sgtm.upload.min_delay_after_startup").get();
            case 21:
                List list6 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(63, 43200000L, "measurement.upload.backoff_period").get();
            case 22:
                List list7 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(28, 500L, "measurement.upload.minimum_delay").get();
            case 23:
                List list8 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(8, "measurement.config.url_scheme", Constants.SCHEME).get();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                List list9 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(17, 4L, "measurement.lifetimevalue.max_currency_tracked").get()).longValue());
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                List list10 = AbstractC4427z.f52944a;
                X1.f30074b.get();
                return (String) Z1.f30114a.m0(5, "measurement.test.string_flag", "---").get();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                List list11 = AbstractC4427z.f52944a;
                X1.f30074b.get();
                J j10 = Z1.f30114a;
                AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) j10.f14492b;
                AbstractC2320u6 abstractC2320u6 = (AbstractC2320u6) atomicReferenceArray.get(2);
                AbstractC2320u6 abstractC2320u62 = abstractC2320u6;
                if (abstractC2320u6 == null) {
                    C2290r6 c2290r6 = new C2290r6((H6) ((E0) j10.f14493c).f29642a);
                    boolean o3 = AbstractC1704b.o(atomicReferenceArray, c2290r6);
                    abstractC2320u62 = c2290r6;
                    if (!o3) {
                        AbstractC2320u6 abstractC2320u63 = (AbstractC2320u6) atomicReferenceArray.get(2);
                        abstractC2320u63.getClass();
                        abstractC2320u62 = abstractC2320u63;
                    }
                }
                return (Double) abstractC2320u62.get();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                List list12 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(61, 604800000L, "measurement.sdk.attribution.cache.ttl").get();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                List list13 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(60, "measurement.rb.attribution.uri_scheme", Constants.SCHEME).get();
            default:
                List list14 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(80, "measurement.rb.attribution.user_properties", "_npa,npa|_fot,fot").get();
        }
    }

    public String e(List list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(list);
            objectOutputStream.flush();
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        } catch (IOException e10) {
            throw new RuntimeException(e10);
        }
    }

    @Override // wj.InterfaceC5121a
    public Object get() {
        return new ExecutorC0296a(2, Executors.newSingleThreadExecutor());
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        return new ArrayList();
    }

    public synchronized h i() {
        h hVar;
        try {
            if (h.f2666g == null) {
                h.f2666g = new h();
            }
            hVar = h.f2666g;
            if (hVar == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.appevents.codeless.CodelessMatcher");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return hVar;
    }
}
