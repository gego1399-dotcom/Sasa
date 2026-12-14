package R6;

import F2.InterfaceC0374g;
import M0.v;
import M0.y;
import P.O;
import P2.u;
import Qk.Q;
import a0.C1067V;
import a0.EnumC1081j;
import ak.InterfaceC1173Q;
import ak.InterfaceC1183b;
import ak.InterfaceC1188g;
import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.HandlerThread;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import com.huawei.hms.android.HwBuildEx;
import d1.L;
import h1.AbstractC3533l;
import i1.w;
import io.sentry.D1;
import io.sentry.SentryLevel;
import io.sentry.android.core.SentryAndroidOptions;
import java.io.BufferedInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.spec.SecretKeySpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import vf.InterfaceC5062c;
import y.C5276t;

/* loaded from: classes3.dex */
public final class p implements Rk.c, i1.q, T2.k, Y6.h {

    /* renamed from: e, reason: collision with root package name */
    public static volatile p f13778e;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13779a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13780b;

    /* renamed from: c, reason: collision with root package name */
    public Object f13781c;

    /* renamed from: d, reason: collision with root package name */
    public Object f13782d;

    public /* synthetic */ p(int i10, Object obj, Object obj2, boolean z5) {
        this.f13779a = i10;
        this.f13780b = z5;
        this.f13781c = obj;
        this.f13782d = obj2;
    }

    public static void B(BufferedInputStream bufferedInputStream, long j10) {
        while (j10 > 0) {
            long skip = bufferedInputStream.skip(j10);
            if (skip != 0) {
                j10 -= skip;
            } else {
                if (bufferedInputStream.read() == -1) {
                    throw new EOFException("Unexpected end of stream while skipping bytes");
                }
                j10--;
            }
        }
    }

    public static boolean c(String str) {
        return !TextUtils.isEmpty(str) && Pattern.matches("^\\[!([A-Fa-f0-9]*)]", str);
    }

    public static String i(String str) {
        try {
            Matcher matcher = Pattern.compile("^\\[!([A-Fa-f0-9]*)]").matcher(str);
            return matcher.find() ? matcher.group(1) : "";
        } catch (IllegalStateException | IndexOutOfBoundsException unused) {
            Log.e("AGC_Mark", "getRawString exception");
            return "";
        }
    }

    public static p s(Context context) {
        if (f13778e == null) {
            synchronized (p.class) {
                try {
                    if (f13778e == null) {
                        f13778e = new p(context.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f13778e;
    }

    public void A(boolean z5) {
        this.f13780b = z5;
    }

    public long C(w wVar, long j10, boolean z5, Sd.a aVar) {
        C1067V c1067v = (C1067V) this.f13782d;
        long e10 = C1067V.e(c1067v, wVar, j10, z5, false, aVar, false);
        if (!L.a(e10, (L) this.f13781c)) {
            this.f13780b = false;
        }
        c1067v.r(L.c(e10) ? O.f11682c : O.f11681b);
        return e10;
    }

    @Override // Rk.c
    public boolean b(Q c12, Q c2) {
        boolean z5 = this.f13780b;
        InterfaceC1183b a2 = (InterfaceC1183b) this.f13781c;
        InterfaceC1183b b7 = (InterfaceC1183b) this.f13782d;
        Intrinsics.d(a2, "$a");
        Intrinsics.d(b7, "$b");
        Intrinsics.d(c12, "c1");
        Intrinsics.d(c2, "c2");
        if (Intrinsics.areEqual(c12, c2)) {
            return true;
        }
        InterfaceC1188g j10 = c12.j();
        InterfaceC1188g j11 = c2.j();
        if (!(j10 instanceof InterfaceC1173Q) || !(j11 instanceof InterfaceC1173Q)) {
            return false;
        }
        Ck.b bVar = new Ck.b(0, a2, b7);
        return Ck.d.f2770a.d((InterfaceC1173Q) j10, (InterfaceC1173Q) j11, z5, bVar);
    }

    public boolean d(long j10) {
        Object obj;
        List list = (List) ((io.sentry.internal.debugmeta.b) this.f13782d).f49152b;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (v.d(((y) obj).f10042a, j10)) {
                break;
            }
            i10++;
        }
        y yVar = (y) obj;
        if (yVar != null) {
            return yVar.f10049h;
        }
        return false;
    }

    public void e(String str) {
        ((ArrayList) this.f13782d).add(str);
    }

    public void f(String str) {
        ((ArrayList) this.f13781c).add(new C4.b(str, "direct://"));
    }

    public void g(String str) {
        ((ArrayList) this.f13781c).add(new C4.b("*", str));
    }

    @Override // Y6.h
    public Object get() {
        if (this.f13780b) {
            throw new IllegalStateException("Recursive Registry initialization! In your AppGlideModule and LibraryGlideModules, Make sure you're using the provided Registry rather calling glide.getRegistry()!");
        }
        Trace.beginSection(A2.k.c0("Glide registry"));
        this.f13780b = true;
        try {
            return android.support.v4.media.session.a.m((com.bumptech.glide.b) this.f13781c, (ArrayList) this.f13782d);
        } finally {
            this.f13780b = false;
            Trace.endSection();
        }
    }

    public void h(String str, String str2) {
        ((ArrayList) this.f13781c).add(new C4.b(str2, str));
    }

    public C4.c j() {
        return new C4.c((ArrayList) this.f13781c, (ArrayList) this.f13782d, this.f13780b);
    }

    public void k() {
        e("<local>");
    }

    public boolean l(U6.c cVar) {
        boolean z5 = true;
        if (cVar == null) {
            return true;
        }
        boolean remove = ((Set) this.f13781c).remove(cVar);
        if (!((HashSet) this.f13782d).remove(cVar) && !remove) {
            z5 = false;
        }
        if (z5) {
            cVar.clear();
        }
        return z5;
    }

    @Override // T2.k
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public T2.c a(A8.a aVar) {
        MediaCodec mediaCodec;
        T2.m eVar;
        int i10;
        T2.c cVar;
        String str = ((T2.o) aVar.f691c).f15548a;
        T2.c cVar2 = null;
        try {
            Trace.beginSection("createCodec:" + str);
            mediaCodec = MediaCodec.createByCodecName(str);
            try {
                if (!this.f13780b || Build.VERSION.SDK_INT < 36) {
                    eVar = new T2.e(mediaCodec, (HandlerThread) ((T2.b) this.f13782d).get());
                    i10 = 0;
                } else {
                    eVar = new u(15, mediaCodec);
                    i10 = 4;
                }
                cVar = new T2.c(mediaCodec, (HandlerThread) ((T2.b) this.f13781c).get(), eVar, (T2.j) aVar.f690b);
            } catch (Exception e10) {
                e = e10;
            }
            try {
                Trace.endSection();
                Surface surface = (Surface) aVar.f694f;
                if (surface == null && ((T2.o) aVar.f691c).f15555h && Build.VERSION.SDK_INT >= 35) {
                    i10 |= 8;
                }
                T2.c.s(cVar, (MediaFormat) aVar.f692d, surface, (MediaCrypto) aVar.f695g, i10);
                return cVar;
            } catch (Exception e11) {
                e = e11;
                cVar2 = cVar;
                if (cVar2 != null) {
                    cVar2.release();
                } else if (mediaCodec != null) {
                    mediaCodec.release();
                }
                throw e;
            }
        } catch (Exception e12) {
            e = e12;
            mediaCodec = null;
        }
    }

    public String n(String str, String str2) {
        String str3;
        switch (this.f13779a) {
            case 16:
                if (!this.f13780b) {
                    InterfaceC5062c interfaceC5062c = (InterfaceC5062c) this.f13781c;
                    try {
                        this.f13782d = r0.m.a(new nh.i(interfaceC5062c.getString("/code/code1", null), interfaceC5062c.getString("/code/code2", null), interfaceC5062c.getString("/code/code3", null), interfaceC5062c.getString("/code/code4", null), "PBKDF2WithHmacSHA1", HwBuildEx.VersionCodes.CUR_DEVELOPMENT));
                    } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
                        Log.e("AGC_Mark", "Exception when reading the 'K&I' for 'Config'.");
                        this.f13782d = null;
                    }
                    this.f13780b = true;
                }
                if (((SecretKeySpec) this.f13782d) == null) {
                    str3 = "mKey is null, return default value";
                } else if (c(str)) {
                    try {
                        break;
                    } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException unused2) {
                        str3 = "UnsupportedEncodingException||GeneralSecurityException||IllegalArgumentException";
                    }
                }
                Log.e("AGC_Mark", str3);
                break;
            default:
                if (!this.f13780b) {
                    try {
                        this.f13781c = r0.m.a((nh.i) this.f13782d);
                    } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException unused3) {
                        Log.e("AGC_LocalResource", "Exception when reading the 'K&I' for 'Config'.");
                        this.f13781c = null;
                    }
                    this.f13780b = true;
                }
                if (((SecretKeySpec) this.f13781c) != null && !TextUtils.isEmpty(str)) {
                    try {
                        break;
                    } catch (UnsupportedEncodingException | IllegalArgumentException | GeneralSecurityException e10) {
                        Log.e("AGC_LocalResource", "decrypt exception:" + e10.getMessage());
                        return str2;
                    }
                }
                break;
        }
        return str2;
    }

    @Override // i1.q
    public int o(int i10) {
        int i11 = (!this.f13780b || i10 <= 0) ? i10 : i10 - 1;
        ArrayList arrayList = (ArrayList) this.f13782d;
        int i12 = 0;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i13 = 0;
            while (i12 < size) {
                Object obj = arrayList.get(i12);
                i12++;
                if (((Number) obj).intValue() < i10 && (i13 = i13 + 1) < 0) {
                    CollectionsKt.B0();
                    throw null;
                }
            }
            i12 = i13;
        }
        return i11 - i12;
    }

    public void p() {
        this.f13780b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x001d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.android.core.C3808c0 q(java.io.BufferedInputStream r10, int r11, java.io.File r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.f13781c
            io.sentry.android.core.SentryAndroidOptions r0 = (io.sentry.android.core.SentryAndroidOptions) r0
            r1 = 0
            io.sentry.android.core.a0 r2 = new io.sentry.android.core.a0     // Catch: java.lang.Throwable -> L7a
            r2.<init>(r10, r11)     // Catch: java.lang.Throwable -> L7a
            java.io.InputStreamReader r10 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L7c
            java.nio.charset.Charset r11 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L7c
            r10.<init>(r2, r11)     // Catch: java.lang.Throwable -> L7c
            io.sentry.JsonObjectReader r11 = new io.sentry.JsonObjectReader     // Catch: java.lang.Throwable -> L45
            r11.<init>(r10)     // Catch: java.lang.Throwable -> L45
            io.sentry.vendor.gson.stream.a r3 = r11.f47844a     // Catch: java.lang.Throwable -> L45
            r11.D()     // Catch: java.lang.Throwable -> L45
            r4 = r1
            r5 = r4
        L1d:
            io.sentry.vendor.gson.stream.b r6 = r3.peek()     // Catch: java.lang.Throwable -> L45
            io.sentry.vendor.gson.stream.b r7 = io.sentry.vendor.gson.stream.b.NAME     // Catch: java.lang.Throwable -> L45
            if (r6 != r7) goto L5f
            java.lang.String r6 = r3.l0()     // Catch: java.lang.Throwable -> L45
            int r7 = r6.hashCode()     // Catch: java.lang.Throwable -> L45
            r8 = 55126294(0x3492916, float:5.9115755E-37)
            if (r7 == r8) goto L47
            r8 = 1874684019(0x6fbd6873, float:1.1723788E29)
            if (r7 == r8) goto L38
            goto L58
        L38:
            java.lang.String r7 = "platform"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L58
            java.lang.String r4 = r11.q1()     // Catch: java.lang.Throwable -> L45
            goto L5b
        L45:
            r11 = move-exception
            goto L7e
        L47:
            java.lang.String r7 = "timestamp"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L58
            io.sentry.ILogger r5 = r0.getLogger()     // Catch: java.lang.Throwable -> L45
            java.util.Date r5 = r11.q0(r5)     // Catch: java.lang.Throwable -> L45
            goto L5b
        L58:
            r11.N()     // Catch: java.lang.Throwable -> L45
        L5b:
            if (r4 == 0) goto L1d
            if (r5 == 0) goto L1d
        L5f:
            java.lang.String r11 = "native"
            boolean r11 = r11.equals(r4)     // Catch: java.lang.Throwable -> L45
            if (r11 == 0) goto L73
            if (r5 == 0) goto L73
            io.sentry.android.core.c0 r11 = new io.sentry.android.core.c0     // Catch: java.lang.Throwable -> L45
            long r3 = r5.getTime()     // Catch: java.lang.Throwable -> L45
            r11.<init>(r12, r3)     // Catch: java.lang.Throwable -> L45
            r1 = r11
        L73:
            r10.close()     // Catch: java.lang.Throwable -> L7c
            r2.close()     // Catch: java.lang.Throwable -> L7a
            return r1
        L7a:
            r10 = move-exception
            goto L90
        L7c:
            r10 = move-exception
            goto L87
        L7e:
            r10.close()     // Catch: java.lang.Throwable -> L82
            goto L86
        L82:
            r10 = move-exception
            r11.addSuppressed(r10)     // Catch: java.lang.Throwable -> L7c
        L86:
            throw r11     // Catch: java.lang.Throwable -> L7c
        L87:
            r2.close()     // Catch: java.lang.Throwable -> L8b
            goto L8f
        L8b:
            r11 = move-exception
            r10.addSuppressed(r11)     // Catch: java.lang.Throwable -> L7a
        L8f:
            throw r10     // Catch: java.lang.Throwable -> L7a
        L90:
            io.sentry.ILogger r11 = r0.getLogger()
            io.sentry.SentryLevel r0 = io.sentry.SentryLevel.DEBUG
            java.lang.String r12 = r12.getName()
            java.lang.Object[] r12 = new java.lang.Object[]{r12}
            java.lang.String r2 = "Error parsing event JSON from: %s"
            r11.h(r0, r10, r2, r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.p.q(java.io.BufferedInputStream, int, java.io.File):io.sentry.android.core.c0");
    }

    @Override // i1.q
    public int r(int i10) {
        if (this.f13780b) {
            i10++;
        }
        return ((Number) ((List) this.f13781c).get(i10)).intValue();
    }

    public EnumC1081j t() {
        Ac.h hVar = (Ac.h) this.f13782d;
        int i10 = hVar.f746b;
        int i11 = hVar.f747c;
        return i10 < i11 ? EnumC1081j.f19553b : i10 > i11 ? EnumC1081j.f19552a : EnumC1081j.f19554c;
    }

    public String toString() {
        switch (this.f13779a) {
            case 6:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(super.toString());
                sb2.append("{numRequests=");
                sb2.append(((Set) this.f13781c).size());
                sb2.append(", isPaused=");
                return AbstractC3533l.l(sb2, this.f13780b, "}");
            case 9:
                return "SingleSelectionLayout(isStartHandle=" + this.f13780b + ", crossed=" + t() + ", info=\n\t" + ((Ac.h) this.f13782d) + ')';
            case 11:
                StringBuilder sb3 = new StringBuilder("http");
                sb3.append(this.f13780b ? "s" : "");
                sb3.append("://");
                sb3.append((String) this.f13781c);
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public void u(double d7, double d8) {
        double[] dArr = (double[]) this.f13781c;
        double d10 = 1.0d;
        if (!this.f13780b) {
            d10 = 1.0d / (((dArr[7] * d8) + (dArr[3] * d7)) + dArr[15]);
        }
        double d11 = ((dArr[4] * d8) + (dArr[0] * d7) + dArr[12]) * d10;
        double d12 = ((dArr[5] * d8) + (dArr[1] * d7) + dArr[13]) * d10;
        double[] dArr2 = (double[]) this.f13782d;
        if (d11 < dArr2[0]) {
            dArr2[0] = d11;
        } else if (d11 > dArr2[1]) {
            dArr2[1] = d11;
        }
        if (d12 < dArr2[2]) {
            dArr2[2] = d12;
        } else if (d12 > dArr2[3]) {
            dArr2[3] = d12;
        }
    }

    public Properties v() {
        D1 d12 = (D1) this.f13782d;
        String str = (String) this.f13781c;
        try {
            File file = new File(str.trim());
            if (file.isFile() && file.canRead()) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    Properties properties = new Properties();
                    properties.load(bufferedInputStream);
                    bufferedInputStream.close();
                    return properties;
                } finally {
                }
            }
            if (file.isFile()) {
                if (!file.canRead()) {
                    d12.n(SentryLevel.ERROR, "Failed to load Sentry configuration since it is not readable: %s", str);
                }
            } else if (this.f13780b) {
                d12.n(SentryLevel.ERROR, "Failed to load Sentry configuration since it is not a file or does not exist: %s", str);
                return null;
            }
            return null;
        } catch (Throwable th2) {
            d12.h(SentryLevel.ERROR, th2, "Failed to load Sentry configuration from file: %s", str);
            return null;
        }
    }

    public void w() {
        if (this.f13780b || ((HashSet) this.f13782d).isEmpty()) {
            return;
        }
        A6.c cVar = (A6.c) this.f13781c;
        E6.n nVar = (E6.n) cVar.f656c;
        boolean z5 = false;
        cVar.f654a = ((ConnectivityManager) nVar.get()).getActiveNetwork() != null;
        try {
            ((ConnectivityManager) nVar.get()).registerDefaultNetworkCallback((o) cVar.f657d);
            z5 = true;
        } catch (RuntimeException e10) {
            if (Log.isLoggable("ConnectivityMonitor", 5)) {
                Log.w("ConnectivityMonitor", "Failed to register callback", e10);
            }
        }
        this.f13780b = z5;
    }

    public void x() {
        if (this.f13780b) {
            C1067V.a((C1067V) this.f13782d, (L) this.f13781c);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x001d A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public io.sentry.android.core.C3806b0 y(java.lang.String r9) {
        /*
            r8 = this;
            r0 = 0
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L66
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L66
            java.nio.charset.Charset r3 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L66
            byte[] r9 = r9.getBytes(r3)     // Catch: java.lang.Throwable -> L66
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L66
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> L66
            io.sentry.JsonObjectReader r9 = new io.sentry.JsonObjectReader     // Catch: java.lang.Throwable -> L45
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L45
            io.sentry.vendor.gson.stream.a r2 = r9.f47844a     // Catch: java.lang.Throwable -> L45
            r9.D()     // Catch: java.lang.Throwable -> L45
            r3 = -1
            r4 = r0
        L1d:
            io.sentry.vendor.gson.stream.b r5 = r2.peek()     // Catch: java.lang.Throwable -> L45
            io.sentry.vendor.gson.stream.b r6 = io.sentry.vendor.gson.stream.b.NAME     // Catch: java.lang.Throwable -> L45
            if (r5 != r6) goto L5b
            java.lang.String r5 = r2.l0()     // Catch: java.lang.Throwable -> L45
            int r6 = r5.hashCode()     // Catch: java.lang.Throwable -> L45
            r7 = -1106363674(0xffffffffbe0e3ae6, float:-0.13889655)
            if (r6 == r7) goto L47
            r7 = 3575610(0x368f3a, float:5.010497E-39)
            if (r6 == r7) goto L38
            goto L54
        L38:
            java.lang.String r6 = "type"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L45
            if (r5 == 0) goto L54
            java.lang.String r4 = r9.q1()     // Catch: java.lang.Throwable -> L45
            goto L57
        L45:
            r9 = move-exception
            goto L6c
        L47:
            java.lang.String r6 = "length"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.Throwable -> L45
            if (r5 == 0) goto L54
            int r3 = r9.nextInt()     // Catch: java.lang.Throwable -> L45
            goto L57
        L54:
            r9.N()     // Catch: java.lang.Throwable -> L45
        L57:
            if (r4 == 0) goto L1d
            if (r3 < 0) goto L1d
        L5b:
            if (r3 < 0) goto L68
            io.sentry.android.core.b0 r9 = new io.sentry.android.core.b0     // Catch: java.lang.Throwable -> L45
            r9.<init>(r4, r3)     // Catch: java.lang.Throwable -> L45
            r1.close()     // Catch: java.lang.Throwable -> L66
            return r9
        L66:
            r9 = move-exception
            goto L75
        L68:
            r1.close()     // Catch: java.lang.Throwable -> L66
            return r0
        L6c:
            r1.close()     // Catch: java.lang.Throwable -> L70
            goto L74
        L70:
            r1 = move-exception
            r9.addSuppressed(r1)     // Catch: java.lang.Throwable -> L66
        L74:
            throw r9     // Catch: java.lang.Throwable -> L66
        L75:
            java.lang.Object r1 = r8.f13781c
            io.sentry.android.core.SentryAndroidOptions r1 = (io.sentry.android.core.SentryAndroidOptions) r1
            io.sentry.ILogger r1 = r1.getLogger()
            io.sentry.SentryLevel r2 = io.sentry.SentryLevel.DEBUG
            r3 = 0
            java.lang.Object[] r3 = new java.lang.Object[r3]
            java.lang.String r4 = "Error parsing item header"
            r1.h(r2, r9, r4, r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: R6.p.y(java.lang.String):io.sentry.android.core.b0");
    }

    public void z() {
        e("<-loopback>");
    }

    public /* synthetic */ p(int i10, Object obj, String str, boolean z5) {
        this.f13779a = i10;
        this.f13781c = str;
        this.f13782d = obj;
        this.f13780b = z5;
    }

    public p(nh.i iVar) {
        this.f13779a = 17;
        this.f13780b = false;
        this.f13782d = iVar;
    }

    public p(InterfaceC5062c interfaceC5062c) {
        this.f13779a = 16;
        this.f13780b = false;
        this.f13781c = interfaceC5062c;
    }

    public p(C5276t c5276t, io.sentry.internal.debugmeta.b bVar) {
        this.f13779a = 4;
        this.f13781c = c5276t;
        this.f13782d = bVar;
    }

    public p(SentryAndroidOptions sentryAndroidOptions) {
        this.f13779a = 14;
        this.f13782d = new ArrayList();
        this.f13780b = false;
        this.f13781c = sentryAndroidOptions;
    }

    public p(Context context) {
        this.f13779a = 0;
        this.f13782d = new HashSet();
        E6.n nVar = new E6.n(new G6.e(context, 9));
        m mVar = new m(this);
        A6.c cVar = new A6.c();
        cVar.f657d = new o(0, cVar);
        cVar.f656c = nVar;
        cVar.f655b = mVar;
        this.f13781c = cVar;
    }

    public p(int i10) {
        this.f13779a = 7;
        T2.b bVar = new T2.b(i10, 0);
        T2.b bVar2 = new T2.b(i10, 1);
        this.f13781c = bVar;
        this.f13782d = bVar2;
        this.f13780b = true;
    }

    public p(InterfaceC0374g interfaceC0374g) {
        this.f13779a = 8;
        this.f13781c = interfaceC0374g;
        this.f13782d = new io.sentry.util.g(2);
    }

    public p(com.bumptech.glide.b bVar, ArrayList arrayList, io.sentry.config.a aVar) {
        this.f13779a = 12;
        this.f13781c = bVar;
        this.f13782d = arrayList;
    }

    public p(int i10, byte b7) {
        this.f13779a = i10;
        switch (i10) {
            case 5:
                break;
            case 6:
                this.f13781c = Collections.newSetFromMap(new WeakHashMap());
                this.f13782d = new HashSet();
                break;
            default:
                this.f13780b = false;
                this.f13781c = new ArrayList();
                this.f13782d = new ArrayList();
                break;
        }
    }

    public p(C1067V c1067v) {
        this.f13779a = 10;
        this.f13782d = c1067v;
        this.f13780b = true;
    }
}
