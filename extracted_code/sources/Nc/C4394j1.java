package nc;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Looper;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.measurement.internal.zzah;
import com.google.android.gms.measurement.internal.zzr;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: nc.j1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4394j1 extends AbstractC4354B {

    /* renamed from: d, reason: collision with root package name */
    public final ServiceConnectionC4391i1 f52697d;

    /* renamed from: e, reason: collision with root package name */
    public InterfaceC4355C f52698e;

    /* renamed from: f, reason: collision with root package name */
    public volatile Boolean f52699f;

    /* renamed from: g, reason: collision with root package name */
    public final C4382f1 f52700g;

    /* renamed from: h, reason: collision with root package name */
    public ScheduledExecutorService f52701h;

    /* renamed from: i, reason: collision with root package name */
    public final N f52702i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f52703j;

    /* renamed from: k, reason: collision with root package name */
    public final C4382f1 f52704k;

    public C4394j1(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52703j = new ArrayList();
        this.f52702i = new N(c4390i0.f52678l);
        this.f52697d = new ServiceConnectionC4391i1(this);
        this.f52700g = new C4382f1(this, c4390i0, 0);
        this.f52704k = new C4382f1(this, c4390i0, 1);
    }

    @Override // nc.AbstractC4354B
    public final boolean E() {
        return false;
    }

    public final void F(AtomicReference atomicReference) {
        B();
        C();
        P(new RunnableC4379e1(this, atomicReference, R(false)));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(android.os.Bundle r8) {
        /*
            r7 = this;
            r7.B()
            r7.C()
            com.google.android.gms.measurement.internal.zzbf r4 = new com.google.android.gms.measurement.internal.zzbf
            r4.<init>(r8)
            r7.N()
            java.lang.Object r0 = r7.f50144b
            nc.i0 r0 = (nc.C4390i0) r0
            nc.f r1 = r0.f52671e
            r2 = 0
            nc.y r3 = nc.AbstractC4427z.f52937W0
            boolean r1 = r1.M(r2, r3)
            r2 = 0
            if (r1 == 0) goto L59
            nc.K r0 = r0.o()
            java.lang.Object r1 = r0.f50144b
            nc.i0 r1 = (nc.C4390i0) r1
            nc.K1 r3 = r1.f52676j
            nc.S r1 = r1.f52673g
            nc.C4390i0.k(r3)
            byte[] r3 = nc.K1.j0(r4)
            if (r3 != 0) goto L3f
            nc.C4390i0.m(r1)
            Kl.b r0 = r1.f52429h
            java.lang.String r1 = "Null default event parameters; not writing to database"
            r0.b(r1)
        L3d:
            r0 = r2
            goto L54
        L3f:
            int r5 = r3.length
            r6 = 131072(0x20000, float:1.83671E-40)
            if (r5 <= r6) goto L4f
            nc.C4390i0.m(r1)
            Kl.b r0 = r1.f52429h
            java.lang.String r1 = "Default event parameters too long for local database. Sending directly to service"
            r0.b(r1)
            goto L3d
        L4f:
            r1 = 4
            boolean r0 = r0.I(r1, r3)
        L54:
            if (r0 == 0) goto L59
            r0 = 1
            r3 = r0
            goto L5a
        L59:
            r3 = r2
        L5a:
            com.google.android.gms.measurement.internal.zzr r2 = r7.R(r2)
            nc.g1 r0 = new nc.g1
            r1 = r7
            r5 = r8
            r0.<init>(r1, r2, r3, r4, r5)
            r7.P(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4394j1.G(android.os.Bundle):void");
    }

    public final void H() {
        B();
        C();
        if (S()) {
            return;
        }
        if (I()) {
            ServiceConnectionC4391i1 serviceConnectionC4391i1 = this.f52697d;
            C4394j1 c4394j1 = serviceConnectionC4391i1.f52692c;
            c4394j1.B();
            Context context = ((C4390i0) c4394j1.f50144b).f52668b;
            synchronized (serviceConnectionC4391i1) {
                try {
                    if (serviceConnectionC4391i1.f52690a) {
                        S s6 = ((C4390i0) serviceConnectionC4391i1.f52692c.f50144b).f52673g;
                        C4390i0.m(s6);
                        s6.f52434o.b("Connection attempt already in progress");
                        return;
                    } else {
                        if (serviceConnectionC4391i1.f52691b != null && (serviceConnectionC4391i1.f52691b.isConnecting() || serviceConnectionC4391i1.f52691b.isConnected())) {
                            S s10 = ((C4390i0) serviceConnectionC4391i1.f52692c.f50144b).f52673g;
                            C4390i0.m(s10);
                            s10.f52434o.b("Already awaiting connection attempt");
                            return;
                        }
                        serviceConnectionC4391i1.f52691b = new M(context, Looper.getMainLooper(), 93, serviceConnectionC4391i1, serviceConnectionC4391i1, null);
                        S s11 = ((C4390i0) serviceConnectionC4391i1.f52692c.f50144b).f52673g;
                        C4390i0.m(s11);
                        s11.f52434o.b("Connecting to remote service");
                        serviceConnectionC4391i1.f52690a = true;
                        Preconditions.checkNotNull(serviceConnectionC4391i1.f52691b);
                        serviceConnectionC4391i1.f52691b.checkAvailabilityAndConnect();
                        return;
                    }
                } finally {
                }
            }
        }
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        if (c4390i0.f52671e.E()) {
            return;
        }
        List<ResolveInfo> queryIntentServices = c4390i0.f52668b.getPackageManager().queryIntentServices(new Intent().setClassName(c4390i0.f52668b, "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (queryIntentServices == null || queryIntentServices.isEmpty()) {
            S s12 = c4390i0.f52673g;
            C4390i0.m(s12);
            s12.f52428g.b("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(c4390i0.f52668b, "com.google.android.gms.measurement.AppMeasurementService"));
        ServiceConnectionC4391i1 serviceConnectionC4391i12 = this.f52697d;
        C4394j1 c4394j12 = serviceConnectionC4391i12.f52692c;
        c4394j12.B();
        Context context2 = ((C4390i0) c4394j12.f50144b).f52668b;
        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
        synchronized (serviceConnectionC4391i12) {
            try {
                if (serviceConnectionC4391i12.f52690a) {
                    S s13 = ((C4390i0) serviceConnectionC4391i12.f52692c.f50144b).f52673g;
                    C4390i0.m(s13);
                    s13.f52434o.b("Connection attempt already in progress");
                } else {
                    C4394j1 c4394j13 = serviceConnectionC4391i12.f52692c;
                    S s14 = ((C4390i0) c4394j13.f50144b).f52673g;
                    C4390i0.m(s14);
                    s14.f52434o.b("Using local app measurement service");
                    serviceConnectionC4391i12.f52690a = true;
                    connectionTracker.bindService(context2, intent, c4394j13.f52697d, 129);
                }
            } finally {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean I() {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4394j1.I():boolean");
    }

    public final void J() {
        B();
        C();
        ServiceConnectionC4391i1 serviceConnectionC4391i1 = this.f52697d;
        if (serviceConnectionC4391i1.f52691b != null && (serviceConnectionC4391i1.f52691b.isConnected() || serviceConnectionC4391i1.f52691b.isConnecting())) {
            serviceConnectionC4391i1.f52691b.disconnect();
        }
        serviceConnectionC4391i1.f52691b = null;
        try {
            ConnectionTracker.getInstance().unbindService(((C4390i0) this.f50144b).f52668b, serviceConnectionC4391i1);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f52698e = null;
    }

    public final boolean K() {
        B();
        C();
        if (!I()) {
            return true;
        }
        K1 k12 = ((C4390i0) this.f50144b).f52676j;
        C4390i0.k(k12);
        return k12.l0() >= ((Integer) AbstractC4427z.f52912J0.a(null)).intValue();
    }

    public final boolean L() {
        B();
        C();
        if (!I()) {
            return true;
        }
        K1 k12 = ((C4390i0) this.f50144b).f52676j;
        C4390i0.k(k12);
        return k12.l0() >= 241200;
    }

    public final void M(ComponentName componentName) {
        B();
        if (this.f52698e != null) {
            this.f52698e = null;
            S s6 = ((C4390i0) this.f50144b).f52673g;
            C4390i0.m(s6);
            s6.f52434o.c(componentName, "Disconnected from device MeasurementService");
            B();
            H();
        }
    }

    public final void N() {
        ((C4390i0) this.f50144b).getClass();
    }

    public final void O() {
        B();
        N n = this.f52702i;
        n.f52393a = ((Clock) n.f52394b).elapsedRealtime();
        ((C4390i0) this.f50144b).getClass();
        this.f52700g.b(((Long) AbstractC4427z.f52940Y.a(null)).longValue());
    }

    public final void P(Runnable runnable) {
        B();
        if (S()) {
            runnable.run();
            return;
        }
        ArrayList arrayList = this.f52703j;
        long size = arrayList.size();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        c4390i0.getClass();
        if (size >= 1000) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Discarding data. Max runnable queue size reached");
        } else {
            arrayList.add(runnable);
            this.f52704k.b(60000L);
            H();
        }
    }

    public final void Q() {
        B();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        Kl.b bVar = s6.f52434o;
        ArrayList arrayList = this.f52703j;
        bVar.c(Integer.valueOf(arrayList.size()), "Processing queued up service tasks");
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e10) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52428g.c(e10, "Task exception while flushing queue");
            }
        }
        arrayList.clear();
        this.f52704k.c();
    }

    public final zzr R(boolean z5) {
        long abs;
        Pair pair;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        c4390i0.getClass();
        C4360H r5 = c4390i0.r();
        String str = null;
        if (z5) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            C4390i0 c4390i02 = (C4390i0) s6.f50144b;
            Z z6 = c4390i02.f52672f;
            C4390i0.k(z6);
            if (z6.f52538f != null) {
                Z z10 = c4390i02.f52672f;
                C4390i0.k(z10);
                Q4.d dVar = z10.f52538f;
                Z z11 = (Z) dVar.f12785e;
                z11.B();
                z11.B();
                long j10 = ((Z) dVar.f12785e).F().getLong((String) dVar.f12782b, 0L);
                if (j10 == 0) {
                    dVar.c();
                    abs = 0;
                } else {
                    abs = Math.abs(j10 - ((C4390i0) z11.f50144b).f52678l.currentTimeMillis());
                }
                long j11 = dVar.f12781a;
                if (abs >= j11) {
                    if (abs > j11 + j11) {
                        dVar.c();
                    } else {
                        String string = z11.F().getString((String) dVar.f12784d, null);
                        long j12 = z11.F().getLong((String) dVar.f12783c, 0L);
                        dVar.c();
                        pair = (string == null || j12 <= 0) ? Z.f52535A : new Pair(string, Long.valueOf(j12));
                        if (pair != null && pair != Z.f52535A) {
                            String valueOf = String.valueOf(pair.second);
                            String str2 = (String) pair.first;
                            str = Rh.C.u(new StringBuilder(valueOf.length() + 1 + String.valueOf(str2).length()), valueOf, ":", str2);
                        }
                    }
                }
                pair = null;
                if (pair != null) {
                    String valueOf2 = String.valueOf(pair.second);
                    String str22 = (String) pair.first;
                    str = Rh.C.u(new StringBuilder(valueOf2.length() + 1 + String.valueOf(str22).length()), valueOf2, ":", str22);
                }
            }
        }
        return r5.F(str);
    }

    public final boolean S() {
        B();
        C();
        return this.f52698e != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0444 A[Catch: all -> 0x0480, TRY_ENTER, TryCatch #56 {all -> 0x0480, blocks: (B:196:0x0470, B:219:0x0444, B:221:0x044a, B:222:0x044d, B:210:0x0491, B:338:0x037b, B:342:0x0385, B:343:0x0396), top: B:195:0x0470 }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04a6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x063f  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x02da A[Catch: all -> 0x0202, SQLiteException -> 0x02b4, SQLiteDatabaseLockedException -> 0x02b9, SQLiteFullException -> 0x02bd, TryCatch #60 {all -> 0x0202, blocks: (B:166:0x01dd, B:169:0x01f1, B:171:0x01f6, B:180:0x021a, B:181:0x021d, B:178:0x0216, B:229:0x0223, B:232:0x0237, B:234:0x024f, B:239:0x0258, B:240:0x025b, B:237:0x0249, B:243:0x025f, B:246:0x0273, B:248:0x028b, B:253:0x0295, B:254:0x0298, B:251:0x0285, B:264:0x029c, B:272:0x02b0, B:274:0x02da, B:285:0x02e4, B:286:0x02e7, B:283:0x02d4, B:259:0x02f4, B:261:0x0301, B:335:0x0366), top: B:165:0x01dd }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x059d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0620  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(nc.InterfaceC4355C r70, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable r71, com.google.android.gms.measurement.internal.zzr r72) {
        /*
            Method dump skipped, instructions count: 1735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4394j1.T(nc.C, com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable, com.google.android.gms.measurement.internal.zzr):void");
    }

    public final void U(zzah zzahVar) {
        boolean I10;
        Preconditions.checkNotNull(zzahVar);
        B();
        C();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        c4390i0.getClass();
        C4363K o3 = c4390i0.o();
        C4390i0 c4390i02 = (C4390i0) o3.f50144b;
        C4390i0.k(c4390i02.f52676j);
        byte[] j02 = K1.j0(zzahVar);
        if (j02.length > 131072) {
            S s6 = c4390i02.f52673g;
            C4390i0.m(s6);
            s6.f52429h.b("Conditional user property too long for local database. Sending directly to service");
            I10 = false;
        } else {
            I10 = o3.I(2, j02);
        }
        P(new Eb.g(this, R(true), I10, new zzah(zzahVar)));
    }
}
