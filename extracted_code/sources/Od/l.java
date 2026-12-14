package Od;

import A.B;
import L6.E;
import Na.M;
import Rd.A;
import Rd.C0818o0;
import Rd.C0823r0;
import Rd.C0825s0;
import Rd.C0827t0;
import Rd.C0829u0;
import Rd.J;
import Rd.K;
import Rd.L;
import Rd.N;
import Rd.T0;
import Rd.U0;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import androidx.room.I;
import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import tc.C4874j;
import tc.C4881q;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: t, reason: collision with root package name */
    public static final M f11324t = new M(2);
    public static final Charset u = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final Context f11325a;

    /* renamed from: b, reason: collision with root package name */
    public final Ih.d f11326b;

    /* renamed from: c, reason: collision with root package name */
    public final Ae.d f11327c;

    /* renamed from: d, reason: collision with root package name */
    public final Ud.c f11328d;

    /* renamed from: e, reason: collision with root package name */
    public final Pd.e f11329e;

    /* renamed from: f, reason: collision with root package name */
    public final v f11330f;

    /* renamed from: g, reason: collision with root package name */
    public final Ud.c f11331g;

    /* renamed from: h, reason: collision with root package name */
    public final a f11332h;

    /* renamed from: i, reason: collision with root package name */
    public final Qd.f f11333i;

    /* renamed from: j, reason: collision with root package name */
    public final Ld.c f11334j;

    /* renamed from: k, reason: collision with root package name */
    public final Md.a f11335k;

    /* renamed from: l, reason: collision with root package name */
    public final i f11336l;
    public final Ud.c m;
    public r n;

    /* renamed from: o, reason: collision with root package name */
    public Wd.d f11337o = null;

    /* renamed from: p, reason: collision with root package name */
    public final C4874j f11338p = new C4874j();

    /* renamed from: q, reason: collision with root package name */
    public final C4874j f11339q = new C4874j();

    /* renamed from: r, reason: collision with root package name */
    public final C4874j f11340r = new C4874j();

    /* renamed from: s, reason: collision with root package name */
    public final AtomicBoolean f11341s = new AtomicBoolean(false);

    public l(Context context, v vVar, Ih.d dVar, Ud.c cVar, Ae.d dVar2, a aVar, Ud.c cVar2, Qd.f fVar, Ud.c cVar3, Ld.c cVar4, Md.a aVar2, i iVar, Pd.e eVar) {
        this.f11325a = context;
        this.f11330f = vVar;
        this.f11326b = dVar;
        this.f11331g = cVar;
        this.f11327c = dVar2;
        this.f11332h = aVar;
        this.f11328d = cVar2;
        this.f11333i = fVar;
        this.f11334j = cVar4;
        this.f11335k = aVar2;
        this.f11336l = iVar;
        this.m = cVar3;
        this.f11329e = eVar;
    }

    public static C4881q a(l lVar) {
        C4881q O6;
        ArrayList arrayList = new ArrayList();
        for (File file : Ud.c.u(((File) lVar.f11331g.f16225d).listFiles(f11324t))) {
            try {
                long parseLong = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    O6 = I.Y0(null);
                } catch (ClassNotFoundException unused) {
                    Log.isLoggable("FirebaseCrashlytics", 3);
                    O6 = I.O(new ScheduledThreadPoolExecutor(1), new k(lVar, parseLong));
                }
                arrayList.add(O6);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return I.W1(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x011d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21, types: [int] */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r27v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(boolean r27, Wd.d r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 1614
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Od.l.b(boolean, Wd.d, boolean):void");
    }

    public final void c(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        Integer num;
        Map unmodifiableMap;
        List unmodifiableList;
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        Log.isLoggable("FirebaseCrashlytics", 3);
        Locale locale = Locale.US;
        v vVar = this.f11330f;
        a aVar = this.f11332h;
        C0825s0 c0825s0 = new C0825s0(vVar.f11385c, aVar.f11289f, aVar.f11290g, vVar.c().f11295a, B.d(B.a(aVar.f11287d)), aVar.f11291h);
        String str5 = Build.VERSION.RELEASE;
        String str6 = Build.VERSION.CODENAME;
        C0829u0 c0829u0 = new C0829u0(g.g());
        Context context = this.f11325a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = statFs.getBlockCount() * statFs.getBlockSize();
        f fVar = f.f11304a;
        String str7 = Build.CPU_ABI;
        if (TextUtils.isEmpty(str7)) {
            Log.isLoggable("FirebaseCrashlytics", 2);
        } else {
            f fVar2 = (f) f.f11305b.get(str7.toLowerCase(locale));
            if (fVar2 != null) {
                fVar = fVar2;
            }
        }
        int ordinal = fVar.ordinal();
        String str8 = Build.MODEL;
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        long a2 = g.a(context);
        boolean f6 = g.f();
        int c2 = g.c();
        String str9 = Build.MANUFACTURER;
        String str10 = Build.PRODUCT;
        C0827t0 c0827t0 = new C0827t0(ordinal, availableProcessors, a2, blockCount, f6, c2);
        Ld.c cVar = this.f11334j;
        C0823r0 c0823r0 = new C0823r0(c0825s0, c0829u0, c0827t0);
        cVar.getClass();
        Log.isLoggable("FirebaseCrashlytics", 2);
        cVar.f9826a.a(new Ld.a(str, currentTimeMillis, c0823r0));
        if (!bool.booleanValue() || str == null) {
            str2 = str9;
            str3 = str8;
            str4 = str10;
        } else {
            Ud.c cVar2 = this.f11328d;
            synchronized (((String) cVar2.f16223b)) {
                cVar2.f16223b = str;
                Qd.e eVar = (Qd.e) ((AtomicMarkableReference) ((A2.d) cVar2.f16226e).f527b).getReference();
                synchronized (eVar) {
                    unmodifiableMap = Collections.unmodifiableMap(new HashMap(eVar.f12845a));
                }
                Kl.q qVar = (Kl.q) cVar2.f16228g;
                synchronized (qVar) {
                    unmodifiableList = Collections.unmodifiableList(new ArrayList(qVar.f9352a));
                }
                str3 = str8;
                str2 = str9;
                str4 = str10;
                ((Pd.e) cVar2.f16225d).f12447b.a(new La.e(cVar2, str, unmodifiableMap, unmodifiableList, 1));
            }
        }
        Qd.f fVar3 = this.f11333i;
        fVar3.f12850b.a();
        fVar3.f12850b = Qd.f.f12848c;
        if (str != null) {
            fVar3.f12850b = new Qd.o(fVar3.f12849a.n(str, "userlog"));
        }
        this.f11336l.a(str);
        Ud.c cVar3 = this.m;
        q qVar2 = (q) cVar3.f16223b;
        Charset charset = U0.f14066a;
        A a10 = new A();
        a10.f13929a = "20.0.5";
        a aVar2 = qVar2.f11367c;
        String str11 = aVar2.f11284a;
        if (str11 == null) {
            throw new NullPointerException("Null gmpAppId");
        }
        a10.f13930b = str11;
        v vVar2 = qVar2.f11366b;
        String str12 = vVar2.c().f11295a;
        if (str12 == null) {
            throw new NullPointerException("Null installationUuid");
        }
        a10.f13932d = str12;
        a10.f13933e = vVar2.c().f11296b;
        a10.f13934f = vVar2.c().f11297c;
        String str13 = aVar2.f11289f;
        if (str13 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        a10.f13936h = str13;
        String str14 = aVar2.f11290g;
        if (str14 == null) {
            throw new NullPointerException("Null displayVersion");
        }
        a10.f13937i = str14;
        a10.f13931c = 4;
        a10.m = (byte) (a10.m | 1);
        J j10 = new J();
        j10.f13989f = false;
        byte b7 = (byte) (j10.m | 2);
        j10.f13987d = currentTimeMillis;
        j10.m = (byte) (b7 | 1);
        if (str == null) {
            throw new NullPointerException("Null identifier");
        }
        j10.f13985b = str;
        String str15 = q.f11364g;
        if (str15 == null) {
            throw new NullPointerException("Null generator");
        }
        j10.f13984a = str15;
        String str16 = vVar2.f11385c;
        if (str16 == null) {
            throw new NullPointerException("Null identifier");
        }
        String str17 = vVar2.c().f11295a;
        Ae.d dVar = aVar2.f11291h;
        if (((Ae.d) dVar.f804b) == null) {
            dVar.f804b = new Ae.d(dVar);
        }
        Ae.d dVar2 = (Ae.d) dVar.f804b;
        String str18 = (String) dVar2.f803a;
        if (dVar2 == null) {
            dVar.f804b = new Ae.d(dVar);
        }
        j10.f13990g = new L(str16, str13, str14, str17, str18, (String) ((Ae.d) dVar.f804b).f804b);
        C0818o0 c0818o0 = new C0818o0();
        c0818o0.f14242a = 3;
        c0818o0.f14246e = (byte) (c0818o0.f14246e | 1);
        if (str5 == null) {
            throw new NullPointerException("Null version");
        }
        c0818o0.f14243b = str5;
        if (str6 == null) {
            throw new NullPointerException("Null buildVersion");
        }
        c0818o0.f14244c = str6;
        c0818o0.f14245d = g.g();
        c0818o0.f14246e = (byte) (c0818o0.f14246e | 2);
        j10.f13992i = c0818o0.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int i10 = 7;
        if (!TextUtils.isEmpty(str7) && (num = (Integer) q.f11363f.get(str7.toLowerCase(locale))) != null) {
            i10 = num.intValue();
        }
        int availableProcessors2 = Runtime.getRuntime().availableProcessors();
        long a11 = g.a(qVar2.f11365a);
        long blockCount2 = statFs2.getBlockCount() * statFs2.getBlockSize();
        boolean f10 = g.f();
        int c4 = g.c();
        N n = new N();
        n.f14014a = i10;
        byte b8 = (byte) (n.f14023j | 1);
        n.f14023j = b8;
        if (str3 == null) {
            throw new NullPointerException("Null model");
        }
        n.f14015b = str3;
        n.f14016c = availableProcessors2;
        n.f14017d = a11;
        n.f14018e = blockCount2;
        n.f14019f = f10;
        n.f14020g = c4;
        n.f14023j = (byte) (((byte) (((byte) (((byte) (((byte) (b8 | 2)) | 4)) | 8)) | 16)) | 32);
        String str19 = str2;
        if (str19 == null) {
            throw new NullPointerException("Null manufacturer");
        }
        n.f14021h = str19;
        String str20 = str4;
        if (str20 == null) {
            throw new NullPointerException("Null modelClass");
        }
        n.f14022i = str20;
        j10.f13993j = n.a();
        j10.f13995l = 3;
        j10.m = (byte) (j10.m | 4);
        a10.f13938j = j10.a();
        Rd.B a12 = a10.a();
        Ud.c cVar4 = ((Ud.a) cVar3.f16224c).f16217b;
        T0 t02 = a12.f13951k;
        if (t02 == null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            return;
        }
        String str21 = ((K) t02).f13997b;
        try {
            Ud.a.f16213g.getClass();
            Ud.a.f(cVar4.n(str21, "report"), Sd.c.f15087a.j(a12));
            File n3 = cVar4.n(str21, "start-time");
            long j11 = ((K) t02).f13999d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(n3), Ud.a.f16211e);
            try {
                outputStreamWriter.write("");
                n3.setLastModified(j11 * 1000);
                outputStreamWriter.close();
            } finally {
            }
        } catch (IOException unused) {
            Log.isLoggable("FirebaseCrashlytics", 3);
        }
    }

    public final boolean d(Wd.d dVar) {
        Pd.e.a();
        r rVar = this.n;
        if (rVar != null && rVar.f11374e.get()) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        try {
            b(true, dVar, true);
            Log.isLoggable("FirebaseCrashlytics", 2);
            return true;
        } catch (Exception e10) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e10);
            return false;
        }
    }

    public final String e() {
        NavigableSet c2 = ((Ud.a) this.m.f16224c).c();
        if (c2.isEmpty()) {
            return null;
        }
        return (String) c2.first();
    }

    public final String f() {
        InputStream resourceAsStream;
        Context context = this.f11325a;
        int d7 = g.d(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = d7 == 0 ? null : context.getResources().getString(d7);
        if (string != null) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            return Base64.encodeToString(string.getBytes(u), 0);
        }
        ClassLoader classLoader = l.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            return null;
        }
        try {
            Log.isLoggable("FirebaseCrashlytics", 3);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = resourceAsStream.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String encodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return encodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th2) {
            try {
                resourceAsStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final synchronized void g(Wd.d dVar, Thread thread, Throwable th2, boolean z5) {
        Throwable th3;
        C4881q h6;
        try {
            try {
                Objects.toString(th2);
                thread.getName();
                Log.isLoggable("FirebaseCrashlytics", 3);
                if (!z5) {
                    try {
                        Rj.J.B();
                    } catch (Throwable th4) {
                        th3 = th4;
                        throw th3;
                    }
                }
                long currentTimeMillis = System.currentTimeMillis();
                Pd.b bVar = this.f11329e.f12446a;
                j jVar = new j(this, currentTimeMillis, th2, thread, dVar, z5);
                synchronized (bVar.f12442b) {
                    h6 = bVar.f12443c.h(bVar.f12441a, new Ch.d(21, jVar));
                    bVar.f12443c = h6;
                }
                if (!z5) {
                    try {
                        try {
                            y.a(h6);
                        } catch (TimeoutException unused) {
                            Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                        }
                    } catch (Exception e10) {
                        Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e10);
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                th3 = th;
                throw th3;
            }
        } catch (Throwable th6) {
            th = th6;
            th3 = th;
            throw th3;
        }
    }

    public final void h(String str, String str2) {
        try {
            ((A2.d) this.f11328d.f16227f).b(str, str2);
        } catch (IllegalArgumentException e10) {
            Context context = this.f11325a;
            if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                throw e10;
            }
            Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
        }
    }

    public final void i(C4881q c4881q) {
        C4881q c4881q2;
        C4881q a2;
        C4874j c4874j = this.f11338p;
        Ud.c cVar = ((Ud.a) this.m.f16224c).f16217b;
        if (Ud.c.u(((File) cVar.f16227f).listFiles()).isEmpty() && Ud.c.u(((File) cVar.f16228g).listFiles()).isEmpty() && Ud.c.u(((File) cVar.f16229h).listFiles()).isEmpty()) {
            Log.isLoggable("FirebaseCrashlytics", 2);
            c4874j.d(Boolean.FALSE);
            return;
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        Ih.d dVar = this.f11326b;
        if (dVar.h()) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            c4874j.d(Boolean.FALSE);
            a2 = I.Y0(Boolean.TRUE);
        } else {
            Log.isLoggable("FirebaseCrashlytics", 3);
            Log.isLoggable("FirebaseCrashlytics", 2);
            c4874j.d(Boolean.TRUE);
            synchronized (dVar.f8111d) {
                c4881q2 = ((C4874j) dVar.f8112e).f55147a;
            }
            C4881q o3 = c4881q2.o(new E(8));
            Log.isLoggable("FirebaseCrashlytics", 3);
            a2 = Pd.a.a(o3, this.f11339q.f55147a);
        }
        a2.n(this.f11329e.f12446a, new io.sentry.internal.debugmeta.b(16, this, c4881q, false));
    }
}
