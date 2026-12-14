package ze;

import Id.o;
import Jd.k;
import android.net.TrafficStats;
import android.util.Log;
import androidx.room.I;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import g0.AbstractC3328c;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import tc.C4874j;
import tc.C4881q;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final class c implements d {
    public static final Object m = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final FirebaseApp f59160a;

    /* renamed from: b, reason: collision with root package name */
    public final Be.c f59161b;

    /* renamed from: c, reason: collision with root package name */
    public final Ae.d f59162c;

    /* renamed from: d, reason: collision with root package name */
    public final j f59163d;

    /* renamed from: e, reason: collision with root package name */
    public final o f59164e;

    /* renamed from: f, reason: collision with root package name */
    public final h f59165f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f59166g;

    /* renamed from: h, reason: collision with root package name */
    public final ExecutorService f59167h;

    /* renamed from: i, reason: collision with root package name */
    public final k f59168i;

    /* renamed from: j, reason: collision with root package name */
    public String f59169j;

    /* renamed from: k, reason: collision with root package name */
    public final HashSet f59170k;

    /* renamed from: l, reason: collision with root package name */
    public final ArrayList f59171l;

    static {
        new AtomicInteger(1);
    }

    public c(FirebaseApp firebaseApp, InterfaceC5344b interfaceC5344b, ExecutorService executorService, k kVar) {
        firebaseApp.a();
        Be.c cVar = new Be.c(firebaseApp.f32990a, interfaceC5344b);
        Ae.d dVar = new Ae.d();
        dVar.f804b = firebaseApp;
        if (W4.f.f17551b == null) {
            W4.f.f17551b = new W4.f(2);
        }
        W4.f fVar = W4.f.f17551b;
        if (j.f59179d == null) {
            j.f59179d = new j(fVar);
        }
        j jVar = j.f59179d;
        o oVar = new o(new Id.d(2, firebaseApp));
        h hVar = new h();
        this.f59166g = new Object();
        this.f59170k = new HashSet();
        this.f59171l = new ArrayList();
        this.f59160a = firebaseApp;
        this.f59161b = cVar;
        this.f59162c = dVar;
        this.f59163d = jVar;
        this.f59164e = oVar;
        this.f59165f = hVar;
        this.f59167h = executorService;
        this.f59168i = kVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022 A[Catch: all -> 0x0071, TryCatch #0 {all -> 0x0071, blocks: (B:6:0x000e, B:12:0x0022, B:14:0x0033, B:16:0x0057, B:17:0x005e, B:19:0x0039, B:21:0x003d, B:23:0x004f), top: B:5:0x000e, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[Catch: all -> 0x0079, TRY_ENTER, TryCatch #1 {all -> 0x0079, blocks: (B:4:0x0003, B:25:0x0075, B:26:0x007b, B:33:0x008d, B:34:0x0090, B:6:0x000e, B:12:0x0022, B:14:0x0033, B:16:0x0057, B:17:0x005e, B:19:0x0039, B:21:0x003d, B:23:0x004f), top: B:3:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            r8 = this;
            java.lang.Object r0 = ze.c.m
            monitor-enter(r0)
            com.google.firebase.FirebaseApp r1 = r8.f59160a     // Catch: java.lang.Throwable -> L79
            r1.a()     // Catch: java.lang.Throwable -> L79
            android.content.Context r1 = r1.f32990a     // Catch: java.lang.Throwable -> L79
            ud.b r1 = ud.C4922b.a(r1)     // Catch: java.lang.Throwable -> L79
            Ae.d r2 = r8.f59162c     // Catch: java.lang.Throwable -> L71
            Ae.b r2 = r2.x()     // Catch: java.lang.Throwable -> L71
            int r3 = r2.f793b     // Catch: java.lang.Throwable -> L71
            r4 = 2
            r5 = 1
            if (r3 == r4) goto L1f
            if (r3 != r5) goto L1d
            goto L1f
        L1d:
            r3 = 0
            goto L20
        L1f:
            r3 = r5
        L20:
            if (r3 == 0) goto L73
            ze.h r3 = r8.f59165f     // Catch: java.lang.Throwable -> L71
            com.google.firebase.FirebaseApp r4 = r8.f59160a     // Catch: java.lang.Throwable -> L71
            r4.a()     // Catch: java.lang.Throwable -> L71
            java.lang.String r6 = r4.f32991b     // Catch: java.lang.Throwable -> L71
            java.lang.String r7 = "CHIME_ANDROID_SDK"
            boolean r6 = r6.equals(r7)     // Catch: java.lang.Throwable -> L71
            if (r6 != 0) goto L39
            boolean r4 = r4.isDefaultApp()     // Catch: java.lang.Throwable -> L71
            if (r4 == 0) goto L57
        L39:
            int r4 = r2.f793b     // Catch: java.lang.Throwable -> L71
            if (r4 != r5) goto L57
            Id.o r4 = r8.f59164e     // Catch: java.lang.Throwable -> L71
            java.lang.Object r4 = r4.get()     // Catch: java.lang.Throwable -> L71
            Ae.c r4 = (Ae.c) r4     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = r4.a()     // Catch: java.lang.Throwable -> L71
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L71
            if (r5 == 0) goto L5e
            r3.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = ze.h.a()     // Catch: java.lang.Throwable -> L71
            goto L5e
        L57:
            r3.getClass()     // Catch: java.lang.Throwable -> L71
            java.lang.String r4 = ze.h.a()     // Catch: java.lang.Throwable -> L71
        L5e:
            Ae.d r3 = r8.f59162c     // Catch: java.lang.Throwable -> L71
            Ae.a r2 = r2.a()     // Catch: java.lang.Throwable -> L71
            r2.f783a = r4     // Catch: java.lang.Throwable -> L71
            r4 = 3
            r2.f784b = r4     // Catch: java.lang.Throwable -> L71
            Ae.b r2 = r2.a()     // Catch: java.lang.Throwable -> L71
            r3.v(r2)     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r2 = move-exception
            goto L8b
        L73:
            if (r1 == 0) goto L7b
            r1.d()     // Catch: java.lang.Throwable -> L79
            goto L7b
        L79:
            r1 = move-exception
            goto L91
        L7b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            r8.h(r2)
            Jd.k r0 = r8.f59168i
            ze.b r1 = new ze.b
            r2 = 2
            r1.<init>(r8, r2)
            r0.execute(r1)
            return
        L8b:
            if (r1 == 0) goto L90
            r1.d()     // Catch: java.lang.Throwable -> L79
        L90:
            throw r2     // Catch: java.lang.Throwable -> L79
        L91:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ze.c.a():void");
    }

    public final Ae.b b(Ae.b bVar) {
        int i10;
        int responseCode;
        Be.b bVar2;
        Be.b bVar3;
        Be.c cVar = this.f59161b;
        FirebaseApp firebaseApp = this.f59160a;
        firebaseApp.a();
        String str = firebaseApp.f32992c.f33000a;
        String str2 = bVar.f792a;
        FirebaseApp firebaseApp2 = this.f59160a;
        firebaseApp2.a();
        String str3 = firebaseApp2.f32992c.f33006g;
        String str4 = bVar.f795d;
        Be.d dVar = cVar.f1993c;
        if (!dVar.a()) {
            throw new e("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a2 = Be.c.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        for (int i11 = 0; i11 <= 1; i11 = i10 + 1) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection c2 = cVar.c(a2, str);
            try {
                try {
                    c2.setRequestMethod("POST");
                    c2.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    c2.setDoOutput(true);
                    Be.c.h(c2);
                    responseCode = c2.getResponseCode();
                    dVar.b(responseCode);
                } finally {
                    c2.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
            } catch (IOException | AssertionError unused) {
                i10 = i11;
            }
            if (responseCode >= 200 && responseCode < 300) {
                bVar3 = Be.c.f(c2);
            } else {
                Be.c.b(c2, null, str, str3);
                i10 = i11;
                if (responseCode == 401 || responseCode == 404) {
                    if (((byte) (0 | 1)) != 1) {
                        throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                    }
                    bVar2 = new Be.b(3, 0L, null);
                } else {
                    if (responseCode == 429) {
                        throw new e("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        if (((byte) (0 | 1)) != 1) {
                            throw new IllegalStateException("Missing required properties: tokenExpirationTimestamp");
                        }
                        bVar2 = new Be.b(2, 0L, null);
                    }
                }
                c2.disconnect();
                TrafficStats.clearThreadStatsTag();
                bVar3 = bVar2;
            }
            int d7 = AbstractC3328c.d(bVar3.f1988c);
            if (d7 != 0) {
                if (d7 == 1) {
                    Ae.a a10 = bVar.a();
                    a10.f789g = "BAD CONFIG";
                    a10.f784b = 5;
                    return a10.a();
                }
                if (d7 != 2) {
                    throw new e("Firebase Installations Service is unavailable. Please try again later.");
                }
                synchronized (this) {
                    this.f59169j = null;
                }
                Ae.a a11 = bVar.a();
                a11.f784b = 2;
                return a11.a();
            }
            String str5 = bVar3.f1986a;
            long j10 = bVar3.f1987b;
            j jVar = this.f59163d;
            jVar.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            jVar.f59180a.getClass();
            long seconds = timeUnit.toSeconds(System.currentTimeMillis());
            Ae.a a12 = bVar.a();
            a12.f785c = str5;
            a12.f787e = j10;
            byte b7 = (byte) (a12.f790h | 1);
            a12.f788f = seconds;
            a12.f790h = (byte) (b7 | 2);
            return a12.a();
        }
        throw new e("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final C4881q c() {
        String str;
        e();
        synchronized (this) {
            str = this.f59169j;
        }
        if (str != null) {
            return I.Y0(str);
        }
        C4874j c4874j = new C4874j();
        g gVar = new g(c4874j);
        synchronized (this.f59166g) {
            this.f59171l.add(gVar);
        }
        C4881q c4881q = c4874j.f55147a;
        this.f59167h.execute(new RunnableC5420b(this, 0));
        return c4881q;
    }

    public final C4881q d() {
        e();
        C4874j c4874j = new C4874j();
        f fVar = new f(this.f59163d, c4874j);
        synchronized (this.f59166g) {
            this.f59171l.add(fVar);
        }
        C4881q c4881q = c4874j.f55147a;
        this.f59167h.execute(new RunnableC5420b(this, 1));
        return c4881q;
    }

    public final void e() {
        FirebaseApp firebaseApp = this.f59160a;
        firebaseApp.a();
        Preconditions.checkNotEmpty(firebaseApp.f32992c.f33001b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        firebaseApp.a();
        Preconditions.checkNotEmpty(firebaseApp.f32992c.f33006g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        firebaseApp.a();
        Preconditions.checkNotEmpty(firebaseApp.f32992c.f33000a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        firebaseApp.a();
        String str = firebaseApp.f32992c.f33001b;
        Pattern pattern = j.f59178c;
        Preconditions.checkArgument(str.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        firebaseApp.a();
        Preconditions.checkArgument(j.f59178c.matcher(firebaseApp.f32992c.f33000a).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    public final Ae.b f(Ae.b bVar) {
        int responseCode;
        Be.a e10;
        String str = bVar.f792a;
        String c2 = (str == null || str.length() != 11) ? null : ((Ae.c) this.f59164e.get()).c();
        FirebaseApp firebaseApp = this.f59160a;
        firebaseApp.a();
        String str2 = firebaseApp.f32992c.f33000a;
        firebaseApp.a();
        String str3 = firebaseApp.f32992c.f33006g;
        firebaseApp.a();
        String str4 = firebaseApp.f32992c.f33001b;
        Be.c cVar = this.f59161b;
        Be.d dVar = cVar.f1993c;
        if (!dVar.a()) {
            throw new e("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL a2 = Be.c.a("projects/" + str3 + "/installations");
        for (int i10 = 0; i10 <= 1; i10++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection c4 = cVar.c(a2, str2);
            try {
                try {
                    c4.setRequestMethod("POST");
                    c4.setDoOutput(true);
                    if (c2 != null) {
                        c4.addRequestProperty("x-goog-fis-android-iid-migration-auth", c2);
                    }
                    Be.c.g(c4, str, str4);
                    responseCode = c4.getResponseCode();
                    dVar.b(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (responseCode >= 200 && responseCode < 300) {
                    e10 = Be.c.e(c4);
                    c4.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    Be.c.b(c4, str4, str2, str3);
                    if (responseCode == 429) {
                        throw new e("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        Be.a aVar = new Be.a(null, null, null, null, 2);
                        c4.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        e10 = aVar;
                    }
                    c4.disconnect();
                    TrafficStats.clearThreadStatsTag();
                }
                int d7 = AbstractC3328c.d(e10.f1985e);
                if (d7 != 0) {
                    if (d7 != 1) {
                        throw new e("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    Ae.a a10 = bVar.a();
                    a10.f789g = "BAD CONFIG";
                    a10.f784b = 5;
                    return a10.a();
                }
                String str5 = e10.f1982b;
                String str6 = e10.f1983c;
                j jVar = this.f59163d;
                jVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jVar.f59180a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                Be.b bVar2 = e10.f1984d;
                String str7 = bVar2.f1986a;
                long j10 = bVar2.f1987b;
                Ae.a a11 = bVar.a();
                a11.f783a = str5;
                a11.f784b = 4;
                a11.f785c = str7;
                a11.f786d = str6;
                a11.f787e = j10;
                byte b7 = (byte) (a11.f790h | 1);
                a11.f788f = seconds;
                a11.f790h = (byte) (b7 | 2);
                return a11.a();
            } catch (Throwable th2) {
                c4.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        throw new e("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void g(Exception exc) {
        synchronized (this.f59166g) {
            try {
                Iterator it = this.f59171l.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(Ae.b bVar) {
        synchronized (this.f59166g) {
            try {
                Iterator it = this.f59171l.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).b(bVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
