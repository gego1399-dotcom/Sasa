package vd;

import A.B;
import Ad.N;
import Ad.Z;
import Ad.d0;
import Ad.f0;
import Ad.g0;
import Ad.k0;
import C2.P;
import Rh.C;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import androidx.room.I;
import c3.C1550C;
import com.checkout.components.wallet.BuildConfig;
import com.google.android.gms.internal.measurement.AbstractC2280q5;
import com.google.android.gms.internal.measurement.AbstractC2291r7;
import com.google.android.gms.internal.measurement.AbstractC2321u7;
import com.google.android.gms.internal.measurement.E7;
import com.google.android.recaptcha.internal.I7;
import com.google.crypto.tink.shaded.protobuf.AbstractC2615j;
import com.google.crypto.tink.shaded.protobuf.AbstractC2629y;
import com.google.crypto.tink.shaded.protobuf.C2613h;
import com.google.crypto.tink.shaded.protobuf.F;
import com.google.crypto.tink.shaded.protobuf.r;
import hd.E;
import hd.J;
import hd.l0;
import hd.q0;
import io.sentry.B1;
import io.sentry.IAppStartExtender;
import io.sentry.ISpan;
import io.sentry.ITransaction;
import io.sentry.L0;
import io.sentry.N0;
import io.sentry.Sentry;
import io.sentry.SentryLevel;
import io.sentry.SentryMetricsEvent;
import io.sentry.SentryOptions;
import io.sentry.Y0;
import io.sentry.android.core.C3809d;
import io.sentry.android.core.D0;
import io.sentry.o1;
import io.sentry.util.AutoClosableReentrantLock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import nc.J0;
import od.AbstractC4509n;
import od.C4502g;
import ud.C4921a;
import ud.C4922b;
import z2.M;
import z2.O;
import z2.Q;

/* loaded from: classes.dex */
public class l implements IAppStartExtender, io.sentry.metrics.a {

    /* renamed from: a, reason: collision with root package name */
    public Object f56806a;

    /* renamed from: b, reason: collision with root package name */
    public Object f56807b;

    /* renamed from: c, reason: collision with root package name */
    public Object f56808c;

    /* renamed from: d, reason: collision with root package name */
    public Object f56809d;

    /* renamed from: e, reason: collision with root package name */
    public Object f56810e;

    /* renamed from: f, reason: collision with root package name */
    public Object f56811f;

    public /* synthetic */ l(Context context) {
        this.f56807b = "files";
        this.f56808c = "common";
        this.f56809d = AbstractC2321u7.f30452b;
        this.f56810e = "";
        this.f56811f = J.z();
        AbstractC2280q5.b(context != null, "Context cannot be null", new Object[0]);
        this.f56806a = context.getPackageName();
    }

    public static C1550C h(M m, J j10, C1550C c1550c, O o3) {
        Q currentTimeline = m.getCurrentTimeline();
        int currentPeriodIndex = m.getCurrentPeriodIndex();
        Object l10 = currentTimeline.p() ? null : currentTimeline.l(currentPeriodIndex);
        int b7 = (m.isPlayingAd() || currentTimeline.p()) ? -1 : currentTimeline.f(currentPeriodIndex, o3, false).b(P.Q(m.getCurrentPosition()) - o3.f58787e);
        for (int i10 = 0; i10 < j10.size(); i10++) {
            C1550C c1550c2 = (C1550C) j10.get(i10);
            if (l(c1550c2, l10, m.isPlayingAd(), m.getCurrentAdGroupIndex(), m.getCurrentAdIndexInAdGroup(), b7)) {
                return c1550c2;
            }
        }
        if (j10.isEmpty() && c1550c != null && l(c1550c, l10, m.isPlayingAd(), m.getCurrentAdGroupIndex(), m.getCurrentAdIndexInAdGroup(), b7)) {
            return c1550c;
        }
        return null;
    }

    public static boolean l(C1550C c1550c, Object obj, boolean z5, int i10, int i11, int i12) {
        Object obj2 = c1550c.f23255a;
        int i13 = c1550c.f23256b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z5 && i13 == i10 && c1550c.f23257c == i11) {
            return true;
        }
        return !z5 && i13 == -1 && c1550c.f23259e == i12;
    }

    public void a(Ll.g gVar, C1550C c1550c, Q q5) {
        if (c1550c == null) {
            return;
        }
        if (q5.b(c1550c.f23255a) != -1) {
            gVar.g(c1550c, q5);
            return;
        }
        Q q10 = (Q) ((q0) this.f56808c).get(c1550c);
        if (q10 != null) {
            gVar.g(c1550c, q10);
        }
    }

    @Override // io.sentry.IAppStartExtender
    public void b() {
        I7 a2;
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f56807b;
        autoClosableReentrantLock.a();
        try {
            if (((ISpan) this.f56810e) != null) {
                Sentry.getCurrentScopes().getOptions().getLogger().n(SentryLevel.WARNING, "App start is already being extended.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            io.sentry.android.core.performance.h hVar = (io.sentry.android.core.performance.h) this.f56806a;
            if (!hVar.g(true) || hVar.n.get() != 0 || hVar.f48614o.get()) {
                Sentry.getCurrentScopes().getOptions().getLogger().n(SentryLevel.WARNING, "Cannot extend app start: the app start window has already passed.", new Object[0]);
                autoClosableReentrantLock.close();
                return;
            }
            C3809d c3809d = (C3809d) this.f56809d;
            if (c3809d != null && (a2 = c3809d.a()) != null) {
                this.f56811f = (ITransaction) a2.f31782a;
                this.f56810e = (ISpan) a2.f31783b;
            }
            autoClosableReentrantLock.close();
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.IAppStartExtender
    public void c() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f56808c;
        autoClosableReentrantLock.a();
        try {
            AutoClosableReentrantLock autoClosableReentrantLock2 = (AutoClosableReentrantLock) this.f56807b;
            autoClosableReentrantLock2.a();
            try {
                ISpan iSpan = (ISpan) this.f56810e;
                autoClosableReentrantLock2.close();
                if (iSpan != null && !iSpan.c()) {
                    iSpan.l(B1.OK);
                }
                autoClosableReentrantLock.close();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void close(boolean z5) {
        Y0 y02 = (Y0) this.f56809d;
        if (z5) {
            m(true);
            y02.submit(new D0(4, this));
        } else {
            y02.a(((SentryOptions) this.f56806a).getShutdownTimeoutMillis());
            while (!((ConcurrentLinkedQueue) this.f56808c).isEmpty()) {
                j();
            }
        }
    }

    public synchronized J0 d() {
        J0 j02;
        try {
            if (((String) this.f56806a) != null) {
                this.f56809d = o();
            }
            this.f56811f = n();
            j02 = new J0(12);
            j02.f52359b = (J0) this.f56811f;
        } catch (Throwable th2) {
            throw th2;
        }
        return j02;
    }

    @Override // io.sentry.metrics.a
    public void flush(long j10) {
        m(true);
        try {
            Zg.a aVar = (Zg.a) this.f56811f;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            aVar.getClass();
            ((io.sentry.transport.n) aVar.f19319b).tryAcquireSharedNanos(1, timeUnit.toNanos(j10));
        } catch (InterruptedException e10) {
            ((SentryOptions) this.f56806a).getLogger().j(SentryLevel.ERROR, "Failed to flush metrics events", e10);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.IAppStartExtender
    public ISpan g() {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f56807b;
        autoClosableReentrantLock.a();
        try {
            ISpan iSpan = (ISpan) this.f56810e;
            if (iSpan != null) {
                if (iSpan.s() == null) {
                    autoClosableReentrantLock.close();
                    return iSpan;
                }
            }
            autoClosableReentrantLock.close();
            return null;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void i(N0 n02) {
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f56808c;
        autoClosableReentrantLock.a();
        try {
            AutoClosableReentrantLock autoClosableReentrantLock2 = (AutoClosableReentrantLock) this.f56807b;
            autoClosableReentrantLock2.a();
            try {
                ITransaction iTransaction = (ITransaction) this.f56811f;
                ISpan iSpan = (ISpan) this.f56810e;
                autoClosableReentrantLock2.close();
                if (iTransaction != null && !iTransaction.c()) {
                    N0 s6 = iSpan == null ? null : iSpan.s();
                    if (s6 != null) {
                        if (s6.b(n02) > 0) {
                            n02 = s6;
                        }
                    }
                    iTransaction.t(B1.OK, n02);
                }
                autoClosableReentrantLock.close();
            } finally {
            }
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void j() {
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) this.f56808c;
        ArrayList arrayList = new ArrayList(1000);
        do {
            SentryMetricsEvent sentryMetricsEvent = (SentryMetricsEvent) concurrentLinkedQueue.poll();
            if (sentryMetricsEvent != null) {
                arrayList.add(sentryMetricsEvent);
            }
            if (concurrentLinkedQueue.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 1000);
        if (arrayList.isEmpty()) {
            return;
        }
        L0 l02 = (L0) this.f56807b;
        o1 o1Var = new o1(arrayList);
        l02.getClass();
        try {
            l02.u(l02.m(o1Var), null);
        } catch (IOException e10) {
            l02.f47850b.getLogger().h(SentryLevel.WARNING, e10, "Capturing metrics failed.", new Object[0]);
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            io.sentry.transport.n nVar = (io.sentry.transport.n) ((Zg.a) this.f56811f).f19319b;
            int i11 = io.sentry.transport.n.f49577a;
            nVar.releaseShared(1);
        }
    }

    public boolean k() {
        boolean z5;
        AutoClosableReentrantLock autoClosableReentrantLock = (AutoClosableReentrantLock) this.f56807b;
        autoClosableReentrantLock.a();
        try {
            ITransaction iTransaction = (ITransaction) this.f56811f;
            if (iTransaction != null) {
                if (!iTransaction.c()) {
                    z5 = true;
                    autoClosableReentrantLock.close();
                    return z5;
                }
            }
            z5 = false;
            autoClosableReentrantLock.close();
            return z5;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public void m(boolean z5) {
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f56810e;
        if (z5) {
            atomicBoolean.set(true);
        } else if (!atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        try {
            ((Y0) this.f56809d).schedule(new g3.n(13, this), z5 ? 0 : 5000);
        } catch (RejectedExecutionException e10) {
            atomicBoolean.set(false);
            ((SentryOptions) this.f56806a).getLogger().j(SentryLevel.WARNING, "Metrics batch processor flush task rejected", e10);
        }
    }

    public J0 n() {
        int i10 = 5;
        try {
            Bd.d dVar = (Bd.d) this.f56809d;
            if (dVar != null) {
                try {
                    g0 g0Var = (g0) Rh.J.i0((C4922b) this.f56807b, dVar).f14492b;
                    AbstractC2629y abstractC2629y = (AbstractC2629y) g0Var.f(5);
                    abstractC2629y.c();
                    AbstractC2629y.d(abstractC2629y.f32986b, g0Var);
                    return new J0(i10, (d0) abstractC2629y);
                } catch (F | GeneralSecurityException e10) {
                    Log.w("J0", "cannot decrypt keyset: ", e10);
                }
            }
            g0 g0Var2 = (g0) Rj.J.F((C4922b) this.f56807b).f14492b;
            AbstractC2629y abstractC2629y2 = (AbstractC2629y) g0Var2.f(5);
            abstractC2629y2.c();
            AbstractC2629y.d(abstractC2629y2.f32986b, g0Var2);
            return new J0(i10, (d0) abstractC2629y2);
        } catch (FileNotFoundException e11) {
            if (Log.isLoggable("J0", 4)) {
                e11.getMessage();
            }
            if (((C4502g) this.f56810e) == null) {
                throw new GeneralSecurityException("cannot read or generate keyset");
            }
            J0 j02 = new J0(i10, g0.s());
            C4502g c4502g = (C4502g) this.f56810e;
            synchronized (j02) {
                j02.h(c4502g.f53462a);
                int q5 = AbstractC4509n.a((g0) j02.l().f14492b).o().q();
                synchronized (j02) {
                    for (int i11 = 0; i11 < ((g0) ((d0) j02.f52359b).f32986b).p(); i11++) {
                        try {
                            f0 o3 = ((g0) ((d0) j02.f52359b).f32986b).o(i11);
                            if (o3.r() == q5) {
                                if (!o3.t().equals(Z.ENABLED)) {
                                    throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + q5);
                                }
                                d0 d0Var = (d0) j02.f52359b;
                                d0Var.c();
                                g0.m((g0) d0Var.f32986b, q5);
                                if (((Bd.d) this.f56809d) != null) {
                                    Rh.J l10 = j02.l();
                                    C4922b c4922b = (C4922b) this.f56808c;
                                    Bd.d dVar2 = (Bd.d) this.f56809d;
                                    byte[] bArr = new byte[0];
                                    g0 g0Var3 = (g0) l10.f14492b;
                                    byte[] a2 = dVar2.a(g0Var3.c(), bArr);
                                    try {
                                        if (!g0.t(dVar2.b(a2, bArr), r.a()).equals(g0Var3)) {
                                            throw new GeneralSecurityException("cannot encrypt keyset");
                                        }
                                        Ad.M p10 = N.p();
                                        C2613h r5 = AbstractC2615j.r(0, a2.length, a2);
                                        p10.c();
                                        N.m((N) p10.f32986b, r5);
                                        k0 a10 = AbstractC4509n.a(g0Var3);
                                        p10.c();
                                        N.n((N) p10.f32986b, a10);
                                        if (!((SharedPreferences.Editor) c4922b.f55477b).putString((String) c4922b.f55476a, I.T0(((N) p10.a()).c())).commit()) {
                                            throw new IOException("Failed to write to SharedPreferences");
                                        }
                                    } catch (F unused) {
                                        throw new GeneralSecurityException("invalid keyset, corrupted key material");
                                    }
                                } else {
                                    Rj.J.T(j02.l(), (C4922b) this.f56808c);
                                }
                                return j02;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    throw new GeneralSecurityException("key not found: " + q5);
                }
            }
        }
    }

    public Bd.d o() {
        C4921a c4921a = new C4921a();
        boolean c2 = c4921a.c((String) this.f56806a);
        if (!c2) {
            try {
                C4921a.a((String) this.f56806a);
            } catch (GeneralSecurityException | ProviderException e10) {
                Log.w("J0", "cannot use Android Keystore, it'll be disabled", e10);
                return null;
            }
        }
        try {
            return c4921a.b((String) this.f56806a);
        } catch (GeneralSecurityException | ProviderException e11) {
            if (c2) {
                throw new KeyStoreException(B.m("the master key ", (String) this.f56806a, " exists but is unusable"), e11);
            }
            Log.w("J0", "cannot use Android Keystore, it'll be disabled", e11);
            return null;
        }
    }

    public void p(Q q5) {
        Ll.g a2 = hd.N.a();
        if (((J) this.f56807b).isEmpty()) {
            a(a2, (C1550C) this.f56810e, q5);
            if (!Objects.equals((C1550C) this.f56811f, (C1550C) this.f56810e)) {
                a(a2, (C1550C) this.f56811f, q5);
            }
            if (!Objects.equals((C1550C) this.f56809d, (C1550C) this.f56810e) && !Objects.equals((C1550C) this.f56809d, (C1550C) this.f56811f)) {
                a(a2, (C1550C) this.f56809d, q5);
            }
        } else {
            for (int i10 = 0; i10 < ((J) this.f56807b).size(); i10++) {
                a(a2, (C1550C) ((J) this.f56807b).get(i10), q5);
            }
            if (!((J) this.f56807b).contains((C1550C) this.f56809d)) {
                a(a2, (C1550C) this.f56809d, q5);
            }
        }
        this.f56808c = a2.d(true);
    }

    public void q(Context context, String str, String str2) {
        if (context == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        this.f56807b = new C4922b(context, str, str2, 0);
        this.f56808c = new C4922b(context, str, str2, 1);
    }

    public void r(String str) {
        AbstractC2280q5.b(AbstractC2321u7.f30451a.matcher(str).matches(), "Module must match [a-z]+(_[a-z]+)*: %s", str);
        AbstractC2280q5.b(!AbstractC2321u7.f30453c.contains(str), "Module name is reserved and cannot be used: %s", str);
        this.f56808c = str;
    }

    public void s(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        Pattern pattern = AbstractC2321u7.f30451a;
        this.f56810e = str;
    }

    public Uri t() {
        String u;
        String str = (String) this.f56807b;
        String str2 = (String) this.f56808c;
        Account account = AbstractC2291r7.f30406a;
        Account account2 = (Account) this.f56809d;
        AbstractC2280q5.b(account2.type.indexOf(58) == -1, "Account type contains ':'.", new Object[0]);
        AbstractC2280q5.b(account2.type.indexOf(47) == -1, "Account type contains '/'.", new Object[0]);
        AbstractC2280q5.b(account2.name.indexOf(47) == -1, "Account name contains '/'.", new Object[0]);
        if (AbstractC2291r7.f30406a.equals(account2)) {
            u = "shared";
        } else {
            String str3 = account2.type;
            String str4 = account2.name;
            u = C.u(new StringBuilder(C.f(1, str3) + String.valueOf(str4).length()), str3, ":", str4);
        }
        String str5 = (String) this.f56810e;
        StringBuilder sb2 = new StringBuilder(u.length() + str2.length() + str.length() + 2 + 1 + 1 + String.valueOf(str5).length());
        B.z(sb2, "/", str, "/", str2);
        String r5 = B.r(sb2, "/", u, "/", str5);
        l0 g8 = ((E) this.f56811f).g();
        Pattern pattern = E7.f29650a;
        return new Uri.Builder().scheme(BuildConfig.PLATFORM_TYPE).authority((String) this.f56806a).path(r5).encodedFragment(g8.isEmpty() ? null : "transform=".concat(String.valueOf(D2.a.r("+").p(g8)))).build();
    }

    public l(SentryOptions sentryOptions, L0 l02) {
        this.f56810e = new AtomicBoolean(false);
        this.f56811f = new Zg.a(24);
        this.f56806a = sentryOptions;
        this.f56807b = l02;
        this.f56808c = new ConcurrentLinkedQueue();
        this.f56809d = new Y0(sentryOptions);
    }

    public l() {
        this.f56807b = null;
        this.f56808c = null;
        this.f56806a = null;
        this.f56809d = null;
        this.f56810e = null;
    }
}
