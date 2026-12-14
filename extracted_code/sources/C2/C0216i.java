package C2;

import A0.C0065i;
import ak.InterfaceC1173Q;
import ak.InterfaceC1192k;
import android.opengl.GLES20;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import be.C1519a;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import dc.C2914i0;
import de.AbstractC2952c;
import de.C2957h;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import mk.InterfaceC4331e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import qk.InterfaceC4672e;

/* renamed from: C2.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0216i implements R3.B, InterfaceC4331e {

    /* renamed from: f, reason: collision with root package name */
    public static long f2344f;

    /* renamed from: a, reason: collision with root package name */
    public int f2345a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f2346b;

    /* renamed from: c, reason: collision with root package name */
    public Object f2347c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f2348d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f2349e;

    public C0216i(Km.f c2, InterfaceC1192k interfaceC1192k, InterfaceC4672e typeParameterOwner, int i10) {
        Intrinsics.d(c2, "c");
        Intrinsics.d(typeParameterOwner, "typeParameterOwner");
        this.f2346b = c2;
        this.f2347c = interfaceC1192k;
        this.f2345a = i10;
        ArrayList typeParameters = typeParameterOwner.getTypeParameters();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = typeParameters.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            linkedHashMap.put(it.next(), Integer.valueOf(i11));
            i11++;
        }
        this.f2348d = linkedHashMap;
        this.f2349e = ((Pk.l) ((C4327a) ((Km.f) this.f2346b).f9360b).f52081a).d(new com.shakebugs.shake.internal.D(28, this));
    }

    public static void d(int i10, int i11, String str) {
        int glCreateShader = GLES20.glCreateShader(i11);
        GLES20.glShaderSource(glCreateShader, str);
        GLES20.glCompileShader(glCreateShader);
        int[] iArr = {0};
        GLES20.glGetShaderiv(glCreateShader, 35713, iArr, 0);
        AbstractC2083t.n(GLES20.glGetShaderInfoLog(glCreateShader) + ", source: \n" + str, iArr[0] == 1);
        GLES20.glAttachShader(i10, glCreateShader);
        GLES20.glDeleteShader(glCreateShader);
        AbstractC2083t.m();
    }

    @Override // R3.B
    public void a(y yVar) {
        M m;
        M m6;
        SparseArray sparseArray;
        int i10;
        x xVar;
        char c2;
        int i11;
        int i12;
        M m8;
        SparseArray sparseArray2 = (SparseArray) this.f2347c;
        SparseIntArray sparseIntArray = (SparseIntArray) this.f2348d;
        x xVar2 = (x) this.f2346b;
        R3.D d7 = (R3.D) this.f2349e;
        SparseArray sparseArray3 = d7.f13455h;
        SparseBooleanArray sparseBooleanArray = d7.f13456i;
        O1.j jVar = d7.f13453f;
        List list = d7.f13450c;
        int i13 = d7.f13448a;
        if (yVar.z() == 2) {
            if (i13 == 1 || i13 == 2 || d7.n == 1) {
                m = (M) list.get(0);
            } else {
                m = new M(((M) list.get(0)).d());
                list.add(m);
            }
            if ((yVar.z() & 128) != 0) {
                yVar.N(1);
                int G5 = yVar.G();
                yVar.N(3);
                yVar.k(0, 2, (byte[]) xVar2.f2391b);
                xVar2.q(0);
                xVar2.t(3);
                d7.f13465t = xVar2.i(13);
                yVar.k(0, 2, (byte[]) xVar2.f2391b);
                xVar2.q(0);
                xVar2.t(4);
                yVar.N(xVar2.i(12));
                if (i13 == 2 && d7.f13463r == null) {
                    R3.G a2 = jVar.a(21, new C0065i(21, null, 0, null, P.f2294b));
                    d7.f13463r = a2;
                    if (a2 != null) {
                        a2.b(m, d7.m, new R3.F(G5, 21, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE));
                    }
                }
                sparseArray2.clear();
                sparseIntArray.clear();
                int a10 = yVar.a();
                while (a10 > 0) {
                    yVar.k(0, 5, (byte[]) xVar2.f2391b);
                    xVar2.q(0);
                    int i14 = xVar2.i(8);
                    xVar2.t(3);
                    int i15 = xVar2.i(13);
                    xVar2.t(4);
                    int i16 = xVar2.i(12);
                    int i17 = yVar.f2400b;
                    int i18 = i17 + i16;
                    int i19 = -1;
                    String str = null;
                    ArrayList arrayList = null;
                    int i20 = 0;
                    int i21 = a10;
                    while (true) {
                        if (yVar.f2400b >= i18) {
                            xVar = xVar2;
                            break;
                        }
                        int z5 = yVar.z();
                        xVar = xVar2;
                        int z6 = yVar.f2400b + yVar.z();
                        if (z6 > i18) {
                            break;
                        }
                        SparseArray sparseArray4 = sparseArray3;
                        if (z5 == 5) {
                            long B10 = yVar.B();
                            if (B10 == 1094921523) {
                                i19 = 129;
                            } else if (B10 == 1161904947) {
                                i19 = 135;
                            } else {
                                if (B10 != 1094921524) {
                                    if (B10 == 1212503619) {
                                        i19 = 36;
                                    }
                                }
                                i19 = 172;
                            }
                            i11 = z6;
                            i12 = G5;
                            m8 = m;
                        } else if (z5 == 106) {
                            i11 = z6;
                            i12 = G5;
                            m8 = m;
                            i19 = 129;
                        } else if (z5 == 122) {
                            i12 = G5;
                            m8 = m;
                            i19 = 135;
                            i11 = z6;
                        } else {
                            if (z5 == 127) {
                                int z10 = yVar.z();
                                if (z10 != 21) {
                                    if (z10 == 14) {
                                        i19 = 136;
                                    } else if (z10 == 33) {
                                        i19 = 139;
                                    }
                                }
                                i19 = 172;
                            } else if (z5 == 123) {
                                i19 = 138;
                            } else if (z5 == 10) {
                                str = yVar.x(3, StandardCharsets.UTF_8).trim();
                                i11 = z6;
                                i20 = yVar.z();
                                i12 = G5;
                                m8 = m;
                            } else {
                                if (z5 == 89) {
                                    ArrayList arrayList2 = new ArrayList();
                                    while (yVar.f2400b < z6) {
                                        String trim = yVar.x(3, StandardCharsets.UTF_8).trim();
                                        yVar.z();
                                        M m10 = m;
                                        byte[] bArr = new byte[4];
                                        yVar.k(0, 4, bArr);
                                        arrayList2.add(new R3.E(trim, bArr));
                                        m = m10;
                                        z6 = z6;
                                        G5 = G5;
                                    }
                                    i11 = z6;
                                    i12 = G5;
                                    m8 = m;
                                    arrayList = arrayList2;
                                    i19 = 89;
                                } else {
                                    i11 = z6;
                                    i12 = G5;
                                    m8 = m;
                                    if (z5 == 111) {
                                        i19 = 257;
                                    }
                                }
                                yVar.N(i11 - yVar.f2400b);
                                m = m8;
                                xVar2 = xVar;
                                sparseArray3 = sparseArray4;
                                G5 = i12;
                            }
                            i11 = z6;
                            i12 = G5;
                            m8 = m;
                        }
                        yVar.N(i11 - yVar.f2400b);
                        m = m8;
                        xVar2 = xVar;
                        sparseArray3 = sparseArray4;
                        G5 = i12;
                    }
                    SparseArray sparseArray5 = sparseArray3;
                    int i22 = G5;
                    M m11 = m;
                    yVar.M(i18);
                    C0065i c0065i = new C0065i(i19, str, i20, arrayList, Arrays.copyOfRange(yVar.f2399a, i17, i18));
                    if (i14 == 6 || i14 == 5) {
                        i14 = i19;
                    }
                    int i23 = i21 - (i16 + 5);
                    int i24 = i13 == 2 ? i14 : i15;
                    if (sparseBooleanArray.get(i24)) {
                        c2 = 21;
                    } else {
                        c2 = 21;
                        R3.G a11 = (i13 == 2 && i14 == 21) ? d7.f13463r : jVar.a(i14, c0065i);
                        if (i13 != 2 || i15 < sparseIntArray.get(i24, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE)) {
                            sparseIntArray.put(i24, i15);
                            sparseArray2.put(i24, a11);
                        }
                    }
                    a10 = i23;
                    m = m11;
                    xVar2 = xVar;
                    sparseArray3 = sparseArray5;
                    G5 = i22;
                }
                SparseArray sparseArray6 = sparseArray3;
                int i25 = G5;
                M m12 = m;
                int size = sparseIntArray.size();
                int i26 = 0;
                while (i26 < size) {
                    int keyAt = sparseIntArray.keyAt(i26);
                    int valueAt = sparseIntArray.valueAt(i26);
                    sparseBooleanArray.put(keyAt, true);
                    d7.f13457j.put(valueAt, true);
                    R3.G g8 = (R3.G) sparseArray2.valueAt(i26);
                    if (g8 != null) {
                        if (g8 != d7.f13463r) {
                            i10 = i25;
                            m6 = m12;
                            g8.b(m6, d7.m, new R3.F(i10, keyAt, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE));
                        } else {
                            m6 = m12;
                            i10 = i25;
                        }
                        sparseArray = sparseArray6;
                        sparseArray.put(valueAt, g8);
                    } else {
                        m6 = m12;
                        sparseArray = sparseArray6;
                        i10 = i25;
                    }
                    i26++;
                    sparseArray6 = sparseArray;
                    i25 = i10;
                    m12 = m6;
                }
                SparseArray sparseArray7 = sparseArray6;
                if (i13 == 2) {
                    if (d7.f13460o) {
                        return;
                    }
                    d7.m.y();
                    d7.n = 0;
                    d7.f13460o = true;
                    return;
                }
                sparseArray7.remove(this.f2345a);
                int i27 = i13 == 1 ? 0 : d7.n - 1;
                d7.n = i27;
                if (i27 == 0) {
                    d7.m.y();
                    d7.f13460o = true;
                }
            }
        }
    }

    @Override // R3.B
    public void b(M m, k3.p pVar, R3.F f6) {
    }

    @Override // mk.InterfaceC4331e
    public InterfaceC1173Q c(gk.F javaTypeParameter) {
        Intrinsics.d(javaTypeParameter, "javaTypeParameter");
        nk.I i10 = (nk.I) ((Pk.j) this.f2349e).invoke(javaTypeParameter);
        return i10 != null ? i10 : ((InterfaceC4331e) ((Km.f) this.f2346b).f9361c).c(javaTypeParameter);
    }

    public void e(int i10) {
        String str;
        C2914i0 c2914i0 = (C2914i0) this.f2349e;
        if (this.f2345a != 3) {
            boolean z5 = false;
            if (c2914i0.p()) {
                c2914i0.i("closing realtime connection", null, new Object[0]);
            }
            this.f2345a = 3;
            be.x xVar = (be.x) this.f2347c;
            if (xVar != null) {
                xVar.c();
                this.f2347c = null;
            }
            be.s sVar = (be.s) this.f2348d;
            C2914i0 c2914i02 = sVar.f23074y;
            if (c2914i02.p()) {
                if (i10 == 1) {
                    str = "SERVER_RESET";
                } else {
                    if (i10 != 2) {
                        throw null;
                    }
                    str = "OTHER";
                }
                c2914i02.i("Got on disconnect due to ".concat(str), null, new Object[0]);
            }
            sVar.f23060h = be.m.f23022a;
            sVar.f23059g = null;
            sVar.f23052G = false;
            sVar.f23064l.clear();
            ArrayList arrayList = new ArrayList();
            Iterator it = sVar.n.entrySet().iterator();
            while (it.hasNext()) {
                be.q qVar = (be.q) ((Map.Entry) it.next()).getValue();
                if (qVar.f23040b.containsKey("h") && qVar.f23042d) {
                    arrayList.add(qVar);
                    it.remove();
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((be.q) it2.next()).f23041c.p("disconnected", null);
            }
            if (sVar.f23056d.size() == 0) {
                long currentTimeMillis = System.currentTimeMillis();
                long j10 = sVar.f23058f;
                long j11 = currentTimeMillis - j10;
                if (j10 > 0 && j11 > 30000) {
                    z5 = true;
                }
                if (i10 == 1 || z5) {
                    ce.a aVar = sVar.f23075z;
                    aVar.f23722j = true;
                    aVar.f23721i = 0L;
                }
                sVar.p();
            }
            sVar.f23058f = 0L;
            de.p pVar = sVar.f23053a;
            pVar.getClass();
            pVar.t(AbstractC2952c.f42374d, Boolean.FALSE);
            HashMap v10 = im.c.v(pVar.f42428b);
            ArrayList arrayList2 = new ArrayList();
            pVar.f42431e.a(C2957h.f42393d, new de.M(pVar, v10, arrayList2));
            pVar.f42431e = new de.u();
            pVar.m(arrayList2);
        }
    }

    public void f(String str) {
        C2914i0 c2914i0 = (C2914i0) this.f2349e;
        if (c2914i0.p()) {
            c2914i0.i("Connection shutdown command received. Shutting down...", null, new Object[0]);
        }
        be.s sVar = (be.s) this.f2348d;
        C2914i0 c2914i02 = sVar.f23074y;
        if (str.equals("Invalid appcheck token")) {
            int i10 = sVar.f23049D;
            if (i10 < 3) {
                sVar.f23049D = i10 + 1;
                c2914i02.x("Detected invalid AppCheck token. Reconnecting (" + (3 - sVar.f23049D) + " attempts remaining)");
                e(2);
            }
        }
        c2914i02.x("Firebase Database connection was forcefully killed by the server. Will not attempt reconnect. Reason: ".concat(str));
        sVar.c("server_kill");
        e(2);
    }

    public void g(Map map) {
        C2914i0 c2914i0 = (C2914i0) this.f2349e;
        if (c2914i0.p()) {
            c2914i0.i("Got control message: " + map.toString(), null, new Object[0]);
        }
        try {
            String str = (String) map.get("t");
            if (str == null) {
                if (c2914i0.p()) {
                    c2914i0.i("Got invalid control message: " + map.toString(), null, new Object[0]);
                }
                e(2);
                return;
            }
            if (str.equals("s")) {
                f((String) map.get("d"));
                return;
            }
            if (str.equals("r")) {
                k((String) map.get("d"));
            } else if (str.equals("h")) {
                i((Map) map.get("d"));
            } else if (c2914i0.p()) {
                c2914i0.i("Ignoring unknown control message: ".concat(str), null, new Object[0]);
            }
        } catch (ClassCastException e10) {
            if (c2914i0.p()) {
                c2914i0.i("Failed to parse control message: " + e10.toString(), null, new Object[0]);
            }
            e(2);
        }
    }

    public void h(Map map) {
        List g8;
        List list;
        C2914i0 c2914i0 = (C2914i0) this.f2349e;
        ArrayList arrayList = null;
        if (c2914i0.p()) {
            c2914i0.i("received data message: " + map.toString(), null, new Object[0]);
        }
        be.s sVar = (be.s) this.f2348d;
        C2914i0 c2914i02 = sVar.f23074y;
        if (map.containsKey("r")) {
            be.l lVar = (be.l) sVar.f23064l.remove(Long.valueOf(((Integer) map.get("r")).intValue()));
            if (lVar != null) {
                lVar.a((Map) map.get("b"));
                return;
            }
            return;
        }
        if (map.containsKey(UiComponentContainer.RESULT_ERROR)) {
            return;
        }
        if (!map.containsKey("a")) {
            if (c2914i02.p()) {
                c2914i02.i("Ignoring unknown message: " + map, null, new Object[0]);
                return;
            }
            return;
        }
        String str = (String) map.get("a");
        Map map2 = (Map) map.get("b");
        de.p pVar = sVar.f23053a;
        if (c2914i02.p()) {
            c2914i02.i("handleServerMessage: " + str + " " + map2, null, new Object[0]);
        }
        if (str.equals("d") || str.equals("m")) {
            boolean equals = str.equals("m");
            String str2 = (String) map2.get("p");
            Object obj = map2.get("d");
            Object obj2 = map2.get("t");
            Long valueOf = obj2 instanceof Integer ? Long.valueOf(((Integer) obj2).intValue()) : obj2 instanceof Long ? (Long) obj2 : null;
            if (equals && (obj instanceof Map) && ((Map) obj).size() == 0) {
                if (c2914i02.p()) {
                    c2914i02.i(Rh.C.p("ignoring empty merge for path ", str2), null, new Object[0]);
                    return;
                }
                return;
            }
            ArrayList h02 = kotlin.jvm.internal.j.h0(str2);
            pVar.getClass();
            C2957h c2957h = new C2957h(h02);
            C2914i0 c2914i03 = pVar.f42435i;
            if (c2914i03.p()) {
                c2914i03.i("onDataUpdate: " + c2957h, null, new Object[0]);
            }
            if (pVar.f42437k.p()) {
                c2914i03.i("onDataUpdate: " + c2957h + " " + obj, null, new Object[0]);
            }
            try {
                if (valueOf != null) {
                    de.G g9 = new de.G(valueOf.longValue());
                    if (equals) {
                        HashMap hashMap = new HashMap();
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            hashMap.put(new C2957h((String) entry.getKey()), kotlin.jvm.internal.k.f(entry.getValue(), le.j.f51404e));
                        }
                        de.F f6 = pVar.n;
                        g8 = (List) f6.f42346g.c(new de.x(f6, g9, c2957h, hashMap, 0));
                    } else {
                        le.r f10 = kotlin.jvm.internal.k.f(obj, le.j.f51404e);
                        de.F f11 = pVar.n;
                        g8 = (List) f11.f42346g.c(new de.x(f11, g9, c2957h, f10, 1));
                    }
                } else if (equals) {
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry2 : ((Map) obj).entrySet()) {
                        hashMap2.put(new C2957h((String) entry2.getKey()), kotlin.jvm.internal.k.f(entry2.getValue(), le.j.f51404e));
                    }
                    de.F f12 = pVar.n;
                    g8 = (List) f12.f42346g.c(new de.D(f12, hashMap2, c2957h));
                } else {
                    g8 = pVar.n.g(c2957h, kotlin.jvm.internal.k.f(obj, le.j.f51404e));
                }
                if (g8.size() > 0) {
                    pVar.p(c2957h);
                }
                pVar.m(g8);
                return;
            } catch (Yd.d e10) {
                c2914i03.j("FIREBASE INTERNAL ERROR", e10);
                return;
            }
        }
        if (!str.equals("rm")) {
            if (str.equals("c")) {
                ArrayList h03 = kotlin.jvm.internal.j.h0((String) map2.get("p"));
                HashMap hashMap3 = sVar.f23066p;
                if (c2914i02.p()) {
                    c2914i02.i("removing all listens at path " + h03, null, new Object[0]);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Map.Entry entry3 : hashMap3.entrySet()) {
                    be.r rVar = (be.r) entry3.getKey();
                    be.p pVar2 = (be.p) entry3.getValue();
                    if (rVar.f23043a.equals(h03)) {
                        arrayList2.add(pVar2);
                    }
                }
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    hashMap3.remove(((be.p) it.next()).f23036b);
                }
                sVar.b();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((be.p) it2.next()).f23035a.p("permission_denied", null);
                }
                return;
            }
            if (str.equals("ac")) {
                c2914i02.i(A.B.o("Auth token revoked: ", (String) map2.get("s"), " (", (String) map2.get("d"), ")"), null, new Object[0]);
                sVar.f23067q = null;
                sVar.f23068r = true;
                pVar.getClass();
                pVar.t(AbstractC2952c.f42373c, Boolean.FALSE);
                sVar.f23059g.e(2);
                return;
            }
            if (str.equals("apc")) {
                c2914i02.i(A.B.o("App check token revoked: ", (String) map2.get("s"), " (", (String) map2.get("d"), ")"), null, new Object[0]);
                sVar.f23069s = null;
                sVar.f23070t = true;
                return;
            } else if (!str.equals("sd")) {
                if (c2914i02.p()) {
                    c2914i02.i("Unrecognized action from server: ".concat(str), null, new Object[0]);
                    return;
                }
                return;
            } else {
                String str3 = (String) map2.get(RemoteMessageConst.MessageBody.MSG);
                io.sentry.O o3 = (io.sentry.O) c2914i02.f42130b;
                String str4 = (String) c2914i02.f42131c;
                String t9 = c2914i02.t(str3, new Object[0]);
                System.currentTimeMillis();
                o3.b(2, str4, t9);
                return;
            }
        }
        String str5 = (String) map2.get("p");
        ArrayList h04 = kotlin.jvm.internal.j.h0(str5);
        Object obj3 = map2.get("d");
        Object obj4 = map2.get("t");
        Long valueOf2 = obj4 instanceof Integer ? Long.valueOf(((Integer) obj4).intValue()) : obj4 instanceof Long ? (Long) obj4 : null;
        ArrayList arrayList3 = new ArrayList();
        for (Map map3 : (List) obj3) {
            String str6 = (String) map3.get("s");
            String str7 = (String) map3.get("e");
            arrayList3.add(new be.t(map3.get("m"), str6 != null ? kotlin.jvm.internal.j.h0(str6) : arrayList, str7 != null ? kotlin.jvm.internal.j.h0(str7) : arrayList));
            arrayList = null;
        }
        if (arrayList3.isEmpty()) {
            if (c2914i02.p()) {
                c2914i02.i("Ignoring empty range merge for path ".concat(str5), null, new Object[0]);
                return;
            }
            return;
        }
        pVar.getClass();
        C2957h c2957h2 = new C2957h(h04);
        C2914i0 c2914i04 = pVar.f42435i;
        if (c2914i04.p()) {
            c2914i04.i("onRangeMergeUpdate: " + c2957h2, null, new Object[0]);
        }
        if (pVar.f42437k.p()) {
            c2914i04.i("onRangeMergeUpdate: " + c2957h2 + " " + arrayList3, null, new Object[0]);
        }
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new le.u((be.t) it3.next()));
        }
        if (valueOf2 != null) {
            de.F f13 = pVar.n;
            de.G g10 = new de.G(valueOf2.longValue());
            ie.g gVar = (ie.g) f13.f42342c.get(g10);
            if (gVar != null) {
                C2957h c2957h3 = gVar.f47157a;
                ge.k.c(c2957h2.equals(c2957h3));
                de.v vVar = (de.v) f13.f42340a.s(c2957h3);
                ge.k.b("Missing sync point for query tag that we're tracking", vVar != null);
                ie.h h6 = vVar.h(gVar);
                ge.k.b("Missing view for query tag that we're tracking", h6 != null);
                le.r rVar2 = ((le.l) ((N1.b) h6.f47161c.f31783b).f10485c).f51406a;
                Iterator it4 = arrayList4.iterator();
                le.r rVar3 = rVar2;
                while (it4.hasNext()) {
                    le.u uVar = (le.u) it4.next();
                    uVar.getClass();
                    rVar3 = uVar.a(C2957h.f42393d, rVar3, uVar.f51422c);
                }
                list = (List) f13.f42346g.c(new de.x(f13, g10, c2957h2, rVar3, 1));
            } else {
                list = Collections.EMPTY_LIST;
            }
        } else {
            de.F f14 = pVar.n;
            de.v vVar2 = (de.v) f14.f42340a.s(c2957h2);
            if (vVar2 == null) {
                list = Collections.EMPTY_LIST;
            } else {
                ie.h d7 = vVar2.d();
                if (d7 != null) {
                    le.r rVar4 = ((le.l) ((N1.b) d7.f47161c.f31783b).f10485c).f51406a;
                    Iterator it5 = arrayList4.iterator();
                    while (it5.hasNext()) {
                        le.u uVar2 = (le.u) it5.next();
                        uVar2.getClass();
                        rVar4 = uVar2.a(C2957h.f42393d, rVar4, uVar2.f51422c);
                    }
                    list = f14.g(c2957h2, rVar4);
                } else {
                    list = Collections.EMPTY_LIST;
                }
            }
        }
        if (list.size() > 0) {
            pVar.p(c2957h2);
        }
        pVar.m(list);
    }

    public void i(Map map) {
        long longValue = ((Long) map.get("ts")).longValue();
        String str = (String) map.get("h");
        be.s sVar = (be.s) this.f2348d;
        sVar.f23055c = str;
        String str2 = (String) map.get("s");
        if (this.f2345a == 1) {
            ((be.x) this.f2347c).getClass();
            C2914i0 c2914i0 = (C2914i0) this.f2349e;
            if (c2914i0.p()) {
                c2914i0.i("realtime connection established", null, new Object[0]);
            }
            this.f2345a = 2;
            de.p pVar = sVar.f23053a;
            C2914i0 c2914i02 = sVar.f23074y;
            if (c2914i02.p()) {
                c2914i02.i("onReady", null, new Object[0]);
            }
            sVar.f23058f = System.currentTimeMillis();
            if (c2914i02.p()) {
                c2914i02.i("handling timestamp", null, new Object[0]);
            }
            long currentTimeMillis = longValue - System.currentTimeMillis();
            HashMap hashMap = new HashMap();
            hashMap.put("serverTimeOffset", Long.valueOf(currentTimeMillis));
            pVar.getClass();
            for (Map.Entry entry : hashMap.entrySet()) {
                pVar.t(le.c.b((String) entry.getKey()), entry.getValue());
            }
            if (sVar.f23057e) {
                HashMap hashMap2 = new HashMap();
                if (sVar.u.f22994e) {
                    hashMap2.put("persistence.android.enabled", 1);
                }
                hashMap2.put("sdk.android." + "22.0.1".replace('.', '-'), 1);
                if (c2914i02.p()) {
                    c2914i02.i("Sending first connection stats", null, new Object[0]);
                }
                if (!hashMap2.isEmpty()) {
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("c", hashMap2);
                    sVar.o("s", false, hashMap3, new be.g(1, sVar));
                } else if (c2914i02.p()) {
                    c2914i02.i("Not sending stats because stats are empty", null, new Object[0]);
                }
            }
            if (c2914i02.p()) {
                c2914i02.i("calling restore tokens", null, new Object[0]);
            }
            be.m mVar = sVar.f23060h;
            kotlin.jvm.internal.j.O(mVar == be.m.f23024c, "Wanted to restore tokens, but was in wrong state: %s", mVar);
            if (sVar.f23067q != null) {
                if (c2914i02.p()) {
                    c2914i02.i("Restoring auth.", null, new Object[0]);
                }
                sVar.f23060h = be.m.f23025d;
                sVar.j(true);
            } else {
                if (c2914i02.p()) {
                    c2914i02.i("Not restoring auth because auth token is null.", null, new Object[0]);
                }
                sVar.f23060h = be.m.f23026e;
                sVar.i(true);
            }
            sVar.f23057e = false;
            sVar.f23046A = str2;
            pVar.t(AbstractC2952c.f42374d, Boolean.TRUE);
        }
    }

    public void j(HashMap hashMap) {
        C2914i0 c2914i0 = (C2914i0) this.f2349e;
        try {
            String str = (String) hashMap.get("t");
            if (str == null) {
                if (c2914i0.p()) {
                    c2914i0.i("Failed to parse server message: missing message type:" + hashMap.toString(), null, new Object[0]);
                }
                e(2);
                return;
            }
            if (str.equals("d")) {
                h((Map) hashMap.get("d"));
            } else if (str.equals("c")) {
                g((Map) hashMap.get("d"));
            } else if (c2914i0.p()) {
                c2914i0.i("Ignoring unknown server message type: ".concat(str), null, new Object[0]);
            }
        } catch (ClassCastException e10) {
            if (c2914i0.p()) {
                c2914i0.i("Failed to parse server message: " + e10.toString(), null, new Object[0]);
            }
            e(2);
        }
    }

    public void k(String str) {
        C2914i0 c2914i0 = (C2914i0) this.f2349e;
        if (c2914i0.p()) {
            c2914i0.i(Rh.C.u(new StringBuilder("Got a reset; killing connection to "), (String) ((R6.p) this.f2346b).f13781c, "; Updating internalHost to ", str), null, new Object[0]);
        }
        ((be.s) this.f2348d).f23055c = str;
        e(1);
    }

    public C0216i() {
        int glCreateProgram = GLES20.glCreateProgram();
        this.f2345a = glCreateProgram;
        AbstractC2083t.m();
        d(glCreateProgram, 35633, "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n");
        d(glCreateProgram, 35632, "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        GLES20.glLinkProgram(glCreateProgram);
        int[] iArr = {0};
        GLES20.glGetProgramiv(glCreateProgram, 35714, iArr, 0);
        AbstractC2083t.n("Unable to link shader program: \n" + GLES20.glGetProgramInfoLog(glCreateProgram), iArr[0] == 1);
        GLES20.glUseProgram(glCreateProgram);
        this.f2348d = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(glCreateProgram, 35721, iArr2, 0);
        this.f2346b = new Tc.e[iArr2[0]];
        for (int i10 = 0; i10 < iArr2[0]; i10++) {
            int i11 = this.f2345a;
            int[] iArr3 = new int[1];
            GLES20.glGetProgramiv(i11, 35722, iArr3, 0);
            int i12 = iArr3[0];
            byte[] bArr = new byte[i12];
            GLES20.glGetActiveAttrib(i11, i10, i12, new int[1], 0, new int[1], 0, new int[1], 0, bArr, 0);
            int i13 = 0;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                if (bArr[i13] == 0) {
                    i12 = i13;
                    break;
                }
                i13++;
            }
            String str = new String(bArr, 0, i12);
            GLES20.glGetAttribLocation(i11, str);
            Tc.e eVar = new Tc.e(23);
            ((Tc.e[]) this.f2346b)[i10] = eVar;
            ((HashMap) this.f2348d).put(str, eVar);
        }
        this.f2349e = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.f2345a, 35718, iArr4, 0);
        this.f2347c = new Tc.e[iArr4[0]];
        for (int i14 = 0; i14 < iArr4[0]; i14++) {
            int i15 = this.f2345a;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i15, 35719, iArr5, 0);
            int i16 = iArr5[0];
            byte[] bArr2 = new byte[i16];
            GLES20.glGetActiveUniform(i15, i14, i16, new int[1], 0, new int[1], 0, new int[1], 0, bArr2, 0);
            int i17 = 0;
            while (true) {
                if (i17 >= i16) {
                    break;
                }
                if (bArr2[i17] == 0) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
            String str2 = new String(bArr2, 0, i16);
            GLES20.glGetUniformLocation(i15, str2);
            Tc.e eVar2 = new Tc.e(24);
            ((Tc.e[]) this.f2347c)[i14] = eVar2;
            ((HashMap) this.f2349e).put(str2, eVar2);
        }
        AbstractC2083t.m();
    }

    public C0216i(C1519a c1519a, R6.p pVar, String str, be.s sVar, String str2, String str3) {
        long j10 = f2344f;
        f2344f = 1 + j10;
        this.f2346b = pVar;
        this.f2348d = sVar;
        this.f2349e = new C2914i0(10, c1519a.f22993d, A.B.k(j10, "conn_"), "Connection");
        this.f2345a = 1;
        this.f2347c = new be.x(c1519a, pVar, str, str3, this, str2);
    }

    public C0216i(A1.e eVar, io.flutter.plugin.platform.y yVar, byte[] bArr, Jf.b[] bVarArr, int i10) {
        this.f2346b = eVar;
        this.f2347c = yVar;
        this.f2348d = bArr;
        this.f2349e = bVarArr;
        this.f2345a = i10;
    }

    public C0216i(R3.D d7, int i10) {
        this.f2349e = d7;
        this.f2346b = new x(5, new byte[5]);
        this.f2347c = new SparseArray();
        this.f2348d = new SparseIntArray();
        this.f2345a = i10;
    }
}
