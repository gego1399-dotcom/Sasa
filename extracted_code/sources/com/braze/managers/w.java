package com.braze.managers;

import B5.Y;
import M5.A;
import M5.B;
import M5.C0599c;
import Rh.C;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.SessionStateChangedEvent;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.IntentUtils;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import dl.InterfaceC3061p0;
import dl.J;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class w {
    public static final String n = BrazeLogger.getBrazeLogTag((Class<?>) w.class);

    /* renamed from: o, reason: collision with root package name */
    public static final long f24781o;

    /* renamed from: p, reason: collision with root package name */
    public static final long f24782p;

    /* renamed from: a, reason: collision with root package name */
    public final Context f24783a;

    /* renamed from: b, reason: collision with root package name */
    public final com.braze.storage.y0 f24784b;

    /* renamed from: c, reason: collision with root package name */
    public final com.braze.events.d f24785c;

    /* renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f24786d;

    /* renamed from: e, reason: collision with root package name */
    public final AlarmManager f24787e;

    /* renamed from: f, reason: collision with root package name */
    public final int f24788f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f24789g;

    /* renamed from: h, reason: collision with root package name */
    public final ReentrantLock f24790h;

    /* renamed from: i, reason: collision with root package name */
    public final String f24791i;

    /* renamed from: j, reason: collision with root package name */
    public final u f24792j;

    /* renamed from: k, reason: collision with root package name */
    public InterfaceC3061p0 f24793k;

    /* renamed from: l, reason: collision with root package name */
    public com.braze.models.n f24794l;
    public final LinkedHashMap m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f24781o = timeUnit.toMillis(10L);
        f24782p = timeUnit.toMillis(10L);
    }

    public w(Context applicationContext, com.braze.storage.y0 sessionStorageManager, com.braze.events.d internalEventPublisher, com.braze.events.e externalEventPublisher, AlarmManager alarmManager, int i10, boolean z5) {
        Intrinsics.d(applicationContext, "applicationContext");
        Intrinsics.d(sessionStorageManager, "sessionStorageManager");
        Intrinsics.d(internalEventPublisher, "internalEventPublisher");
        Intrinsics.d(externalEventPublisher, "externalEventPublisher");
        Intrinsics.d(alarmManager, "alarmManager");
        this.f24783a = applicationContext;
        this.f24784b = sessionStorageManager;
        this.f24785c = internalEventPublisher;
        this.f24786d = externalEventPublisher;
        this.f24787e = alarmManager;
        this.f24788f = i10;
        this.f24789g = z5;
        this.f24790h = new ReentrantLock();
        this.f24793k = J.c();
        this.m = new LinkedHashMap();
        u uVar = new u(this);
        this.f24792j = uVar;
        String h6 = j0.f.h(applicationContext.getPackageName(), ".intent.BRAZE_SESSION_SHOULD_SEAL");
        this.f24791i = h6;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                applicationContext.registerReceiver(uVar, new IntentFilter(h6), 2);
            } else {
                applicationContext.registerReceiver(uVar, new IntentFilter(h6));
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new Y(8, this), 4, (Object) null);
            this.f24792j = null;
        }
    }

    public static final String a(w wVar) {
        return C.p("Failed to register dynamic receiver for ", wVar.f24791i);
    }

    public static final String b(String str) {
        return C.p("Attempting to close session with context: ", str);
    }

    public static final String d(String str) {
        return C.p("Attempting to open session with context: ", str);
    }

    public static final String e(w wVar) {
        return "Completed the stopSession call. Current session: " + wVar.h();
    }

    public static final String f(com.braze.models.n nVar) {
        return "Closed session with id " + nVar.f();
    }

    public static final String k() {
        return "Getting the stored open session";
    }

    public static final String n() {
        return "Failed to unregister session seal receiver.";
    }

    public static final String q() {
        return "At least one session context is open. Calling startSession.";
    }

    public static final String r() {
        return "No session contexts are open. Calling stopSession.";
    }

    public final void c(String str) {
        if (str != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.m(str, 13), 6, (Object) null);
            a(str, true);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new M5.v(23), 6, (Object) null);
            a("$/! global session context sentinel", true);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new B(3, this), 6, (Object) null);
    }

    public final boolean g() {
        ReentrantLock reentrantLock = this.f24790h;
        reentrantLock.lock();
        try {
            j();
            com.braze.models.n nVar = this.f24794l;
            boolean z5 = true;
            if (nVar != null && !nVar.f24886d) {
                if (nVar.f24885c != null) {
                    nVar.f24885c = null;
                } else {
                    z5 = false;
                }
                reentrantLock.unlock();
                return z5;
            }
            i();
            if (nVar != null && nVar.f24886d) {
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new A(nVar, 2), 7, (Object) null);
                    this.f24784b.a(nVar.f24883a.f24888b);
                    reentrantLock.unlock();
                    return z5;
                } catch (Throwable th2) {
                    th = th2;
                    reentrantLock.unlock();
                    throw th;
                }
            }
            reentrantLock.unlock();
            return z5;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final com.braze.models.q h() {
        ReentrantLock reentrantLock = this.f24790h;
        reentrantLock.lock();
        try {
            j();
            com.braze.models.n nVar = this.f24794l;
            return nVar != null ? nVar.f24883a : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void i() {
        com.braze.models.n nVar = new com.braze.models.n();
        this.f24794l = nVar;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25327I, (Throwable) null, false, (Function0) new A(nVar, 3), 6, (Object) null);
        this.f24785c.b(new com.braze.events.internal.y(nVar), com.braze.events.internal.y.class);
        ((com.braze.events.d) this.f24786d).b(new SessionStateChangedEvent(nVar.f24883a.f24888b, SessionStateChangedEvent.ChangeType.SESSION_STARTED), SessionStateChangedEvent.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if ((r13.toMillis((long) r5) + r14) <= r11) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j() {
        /*
            r16 = this;
            r1 = r16
            java.util.concurrent.locks.ReentrantLock r8 = r1.f24790h
            r8.lock()
            com.braze.models.n r0 = r1.f24794l     // Catch: java.lang.Throwable -> L35
            r9 = 0
            if (r0 != 0) goto L3b
            com.braze.support.BrazeLogger r0 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Throwable -> L35
            M5.s r5 = new M5.s     // Catch: java.lang.Throwable -> L35
            r2 = 8
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L35
            r6 = 7
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            com.braze.support.BrazeLogger.brazelog$default(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L35
            com.braze.storage.y0 r0 = r1.f24784b     // Catch: java.lang.Throwable -> L35
            com.braze.models.p r0 = r0.c()     // Catch: java.lang.Throwable -> L35
            if (r0 == 0) goto L38
            com.braze.models.n r2 = new com.braze.models.n     // Catch: java.lang.Throwable -> L35
            com.braze.models.q r3 = r0.f24883a     // Catch: java.lang.Throwable -> L35
            double r4 = r0.f24884b     // Catch: java.lang.Throwable -> L35
            java.lang.Double r6 = r0.e()     // Catch: java.lang.Throwable -> L35
            boolean r7 = r0.f24886d     // Catch: java.lang.Throwable -> L35
            r2.<init>(r3, r4, r6, r7)     // Catch: java.lang.Throwable -> L35
            goto L39
        L35:
            r0 = move-exception
            goto Lb1
        L38:
            r2 = r9
        L39:
            r1.f24794l = r2     // Catch: java.lang.Throwable -> L35
        L3b:
            com.braze.models.n r10 = r1.f24794l     // Catch: java.lang.Throwable -> L35
            if (r10 == 0) goto Lad
            com.braze.support.BrazeLogger r0 = com.braze.support.BrazeLogger.INSTANCE     // Catch: java.lang.Throwable -> L35
            M5.z r5 = new M5.z     // Catch: java.lang.Throwable -> L35
            r2 = 0
            r5.<init>()     // Catch: java.lang.Throwable -> L35
            r6 = 7
            r7 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            com.braze.support.BrazeLogger.brazelog$default(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L35
            java.lang.Double r2 = r10.f24885c     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto Lab
            boolean r3 = r10.f24886d     // Catch: java.lang.Throwable -> L35
            if (r3 != 0) goto Lab
            double r3 = r10.f24884b     // Catch: java.lang.Throwable -> L35
            double r5 = r2.doubleValue()     // Catch: java.lang.Throwable -> L35
            int r2 = r1.f24788f     // Catch: java.lang.Throwable -> L35
            boolean r7 = r1.f24789g     // Catch: java.lang.Throwable -> L35
            long r11 = com.braze.support.DateTimeUtils.nowInMilliseconds()     // Catch: java.lang.Throwable -> L35
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> L35
            long r14 = (long) r2     // Catch: java.lang.Throwable -> L35
            long r14 = r13.toMillis(r14)     // Catch: java.lang.Throwable -> L35
            if (r7 == 0) goto L7c
            long r2 = (long) r3     // Catch: java.lang.Throwable -> L35
            long r2 = r13.toMillis(r2)     // Catch: java.lang.Throwable -> L35
            long r2 = r2 + r14
            long r4 = com.braze.managers.w.f24782p     // Catch: java.lang.Throwable -> L35
            long r2 = r2 + r4
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 > 0) goto Lab
            goto L86
        L7c:
            long r2 = (long) r5     // Catch: java.lang.Throwable -> L35
            long r2 = r13.toMillis(r2)     // Catch: java.lang.Throwable -> L35
            long r2 = r2 + r14
            int r2 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r2 > 0) goto Lab
        L86:
            com.braze.support.BrazeLogger$Priority r2 = com.braze.support.BrazeLogger.Priority.f25327I     // Catch: java.lang.Throwable -> L35
            M5.z r5 = new M5.z     // Catch: java.lang.Throwable -> L35
            r3 = 1
            r5.<init>()     // Catch: java.lang.Throwable -> L35
            r6 = 6
            r7 = 0
            r3 = 0
            r4 = 0
            com.braze.support.BrazeLogger.brazelog$default(r0, r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L35
            r1.l()     // Catch: java.lang.Throwable -> L35
            com.braze.storage.y0 r0 = r1.f24784b     // Catch: java.lang.Throwable -> L35
            com.braze.models.n r2 = r1.f24794l     // Catch: java.lang.Throwable -> L35
            if (r2 == 0) goto La1
            com.braze.models.q r2 = r2.f24883a     // Catch: java.lang.Throwable -> L35
            goto La2
        La1:
            r2 = r9
        La2:
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.Throwable -> L35
            r0.a(r2)     // Catch: java.lang.Throwable -> L35
            r1.f24794l = r9     // Catch: java.lang.Throwable -> L35
        Lab:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L35
        Lad:
            r8.unlock()
            return
        Lb1:
            r8.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.managers.w.j():void");
    }

    public final void l() {
        com.braze.models.n nVar = this.f24794l;
        if (nVar != null) {
            ReentrantLock reentrantLock = this.f24790h;
            reentrantLock.lock();
            try {
                nVar.f24886d = true;
                nVar.f24885c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.f24784b.a(nVar);
                this.f24785c.b(new com.braze.events.internal.z(nVar), com.braze.events.internal.z.class);
                ((com.braze.events.d) this.f24786d).b(new SessionStateChangedEvent(nVar.f24883a.f24888b, SessionStateChangedEvent.ChangeType.SESSION_ENDED), SessionStateChangedEvent.class);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new A(nVar, 0), 6, (Object) null);
                Unit unit = Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void m() {
        try {
            u uVar = this.f24792j;
            if (uVar != null) {
                this.f24783a.unregisterReceiver(uVar);
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.v(24), 4, (Object) null);
        }
    }

    public final void o() {
        com.braze.models.n nVar;
        ReentrantLock reentrantLock = this.f24790h;
        reentrantLock.lock();
        try {
            if (g() && (nVar = this.f24794l) != null) {
                this.f24784b.a(nVar);
            }
            this.f24793k.b(null);
            b();
            this.f24785c.b(com.braze.events.internal.a0.f24497a, com.braze.events.internal.a0.class);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new B(0, this), 6, (Object) null);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final void p() {
        ReentrantLock reentrantLock = this.f24790h;
        reentrantLock.lock();
        try {
            g();
            com.braze.models.n nVar = this.f24794l;
            if (nVar != null) {
                nVar.f24885c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.f24784b.a(nVar);
                this.f24793k.b(null);
                this.f24793k = J.x(BrazeCoroutineScope.INSTANCE, null, null, new v(this, null), 3);
                e();
                this.f24785c.b(com.braze.events.internal.b0.f24498a, com.braze.events.internal.b0.class);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new A(nVar, 1), 7, (Object) null);
                Unit unit = Unit.INSTANCE;
            }
            reentrantLock.unlock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new B(1, this), 6, (Object) null);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String e(com.braze.models.n nVar) {
        return "Sealed session with id " + nVar.f();
    }

    public static final String f() {
        return "Failed to create session seal alarm";
    }

    public final void e() {
        com.braze.models.n nVar = this.f24794l;
        if (nVar != null) {
            int i10 = this.f24788f;
            boolean z5 = this.f24789g;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long millis = timeUnit.toMillis(i10);
            if (z5) {
                millis = Math.max(f24782p, (timeUnit.toMillis((long) nVar.f24884b) + millis) - DateTimeUtils.nowInMilliseconds());
            }
            long j10 = millis;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new C0599c(j10, 8), 7, (Object) null);
            try {
                Intent intent = new Intent(this.f24791i);
                intent.putExtra(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, nVar.toString());
                this.f24787e.set(1, DateTimeUtils.nowInMilliseconds() + j10, PendingIntent.getBroadcast(this.f24783a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.v(20), 4, (Object) null);
            }
        }
    }

    public static final String c(w wVar) {
        return "Completed the attemptToOpenSession call. Current session: " + wVar.h();
    }

    public static final String a() {
        return "Opening a session with a global context identifier.";
    }

    public static final String b(w wVar) {
        return "Completed the attemptToCloseSession call. Current session: " + wVar.h();
    }

    public static final String c(com.braze.models.n nVar) {
        return "Checking if this session needs to be sealed: " + nVar.f();
    }

    public static final String d(w wVar) {
        return "Completed the startSession call. Current session: " + wVar.h();
    }

    public static final String b(com.braze.models.n nVar) {
        return "New session created with ID: " + nVar.f();
    }

    public static final String c() {
        return "Cancelling session seal alarm";
    }

    public static final String d(com.braze.models.n nVar) {
        return "Session [" + nVar.f() + "] being sealed because its end time is over the grace period. Session: " + nVar;
    }

    public final void a(String sessionContextId) {
        Intrinsics.d(sessionContextId, "sessionContextId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new M5.m(sessionContextId, 12), 6, (Object) null);
        a(sessionContextId, false);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new B(2, this), 6, (Object) null);
    }

    public final void b() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new M5.v(21), 7, (Object) null);
        try {
            Intent intent = new Intent(this.f24791i);
            intent.putExtra(PerseusUserLocalDataStoreImpl.SESSION_ID_KEY, String.valueOf(this.f24794l));
            this.f24787e.cancel(PendingIntent.getBroadcast(this.f24783a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new M5.v(22), 4, (Object) null);
        }
    }

    public static final String d() {
        return "Failed to cancel session seal alarm";
    }

    public final void a(String sessionContextId, boolean z5) {
        Intrinsics.d(sessionContextId, "sessionContextId");
        ReentrantLock reentrantLock = this.f24790h;
        reentrantLock.lock();
        int i10 = z5 ? 1 : -1;
        try {
            Object obj = this.m.get(sessionContextId);
            if (obj == null) {
                obj = 0;
            }
            this.m.put(sessionContextId, Integer.valueOf(((Number) obj).intValue() + i10));
            int y02 = CollectionsKt.y0(this.m.values());
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.f25328V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new M5.C(y02, 0, this), 6, (Object) null);
            if (y02 > 0) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new M5.v(25), 6, (Object) null);
                o();
            } else {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, (Function0) new M5.v(26), 6, (Object) null);
                p();
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public static final String a(int i10, w wVar) {
        return "Session context identifier map updated. sum: " + i10 + " map: " + wVar.m;
    }

    public static final String a(com.braze.models.n nVar) {
        return "Clearing completely dispatched sealed session " + nVar.f();
    }

    public static final String a(long j10) {
        return A.B.l("Creating a session seal alarm with a delay of ", j10, " ms");
    }
}
