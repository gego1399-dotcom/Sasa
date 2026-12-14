package dc;

import Na.ServiceConnectionC0606b;
import com.google.android.gms.internal.measurement.InterfaceC2168f3;
import com.google.android.gms.internal.measurement.U2;
import java.util.Objects;
import nc.E1;

/* renamed from: dc.o0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2926o0 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42191a;

    /* renamed from: b, reason: collision with root package name */
    public Object f42192b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f42193c;

    public /* synthetic */ RunnableC2926o0(int i10, Object obj, Object obj2) {
        this.f42191a = i10;
        this.f42193c = obj;
        this.f42192b = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f42192b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        md.Y.f51816f.a().log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f42192b), (java.lang.Throwable) r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007e, code lost:
    
        r10.f42192b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r1 == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f42193c     // Catch: java.lang.Throwable -> L58
            md.Y r2 = (md.Y) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayDeque r2 = r2.f51818b     // Catch: java.lang.Throwable -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f42193c     // Catch: java.lang.Throwable -> L20
            md.Y r0 = (md.Y) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f51819c     // Catch: java.lang.Throwable -> L20
            r5 = 4
            if (r4 != r5) goto L22
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
        L18:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            r0.interrupt()
            goto L46
        L20:
            r0 = move-exception
            goto L81
        L22:
            long r6 = r0.f51820d     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f51820d = r6     // Catch: java.lang.Throwable -> L20
            r0.f51819c = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f42193c     // Catch: java.lang.Throwable -> L20
            md.Y r4 = (md.Y) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f51818b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f42192b = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L47
            java.lang.Object r0 = r10.f42193c     // Catch: java.lang.Throwable -> L20
            md.Y r0 = (md.Y) r0     // Catch: java.lang.Throwable -> L20
            r0.f51819c = r3     // Catch: java.lang.Throwable -> L20
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            if (r1 == 0) goto L46
            goto L18
        L46:
            return
        L47:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            boolean r2 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L58
            r1 = r1 | r2
            r2 = 0
            java.lang.Object r3 = r10.f42192b     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
            r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5c
        L55:
            r10.f42192b = r2     // Catch: java.lang.Throwable -> L58
            goto L2
        L58:
            r0 = move-exception
            goto L83
        L5a:
            r0 = move-exception
            goto L7e
        L5c:
            r3 = move-exception
            md.T r4 = md.Y.f51816f     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Logger r4 = r4.a()     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r6.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r7 = r10.f42192b     // Catch: java.lang.Throwable -> L5a
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L5a
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L7e:
            r10.f42192b = r2     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L81:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L58
        L83:
            if (r1 == 0) goto L8c
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L8c:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.RunnableC2926o0.a():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:94:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02e1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 1986
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.RunnableC2926o0.run():void");
    }

    public String toString() {
        switch (this.f42191a) {
            case 11:
                Runnable runnable = (Runnable) this.f42192b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb2 = new StringBuilder("SequentialExecutorWorker{state=");
                int i10 = ((md.Y) this.f42193c).f51819c;
                sb2.append(i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE");
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ RunnableC2926o0(int i10, Object obj, Object obj2, boolean z5) {
        this.f42191a = i10;
        this.f42192b = obj;
        this.f42193c = obj2;
    }

    public RunnableC2926o0(ServiceConnectionC0606b serviceConnectionC0606b, U2 u22, ServiceConnectionC0606b serviceConnectionC0606b2) {
        this.f42191a = 12;
        this.f42192b = u22;
        this.f42193c = serviceConnectionC0606b;
    }

    public RunnableC2926o0(io.flutter.plugin.platform.y yVar, E1 e12, Runnable runnable) {
        this.f42191a = 21;
        this.f42192b = e12;
        this.f42193c = runnable;
    }

    public RunnableC2926o0(nc.O0 o02, InterfaceC2168f3 interfaceC2168f3) {
        this.f42191a = 14;
        this.f42192b = interfaceC2168f3;
        Objects.requireNonNull(o02);
        this.f42193c = o02;
    }

    public RunnableC2926o0(md.Y y6) {
        this.f42191a = 11;
        this.f42193c = y6;
    }

    public RunnableC2926o0(ge.j jVar, Yd.c cVar, Yd.f fVar) {
        this.f42191a = 5;
        this.f42192b = jVar;
        this.f42193c = cVar;
    }
}
