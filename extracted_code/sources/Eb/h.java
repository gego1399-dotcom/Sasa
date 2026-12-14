package Eb;

import A.AbstractC0032a;
import com.adjust.sdk.scheduler.SingleThreadCachedScheduler;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import dl.C3056n;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ScheduledExecutorService;
import nc.C4390i0;
import nc.C4394j1;
import nc.InterfaceC4355C;
import nc.S;
import nc.ServiceConnectionC4391i1;
import nc.V0;
import tc.AbstractC4875k;
import tc.C4872h;
import tc.C4878n;
import tc.C4879o;
import tc.InterfaceC4870f;
import tc.InterfaceC4873i;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4180a;

    /* renamed from: b, reason: collision with root package name */
    public Object f4181b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4182c;

    public /* synthetic */ h(int i10, Object obj, Object obj2) {
        this.f4180a = i10;
        this.f4181b = obj;
        this.f4182c = obj2;
    }

    private final void a() {
        try {
            ((Runnable) this.f4182c).run();
            synchronized (((X4.k) this.f4181b).f18285e) {
                ((X4.k) this.f4181b).a();
            }
        } catch (Throwable th2) {
            synchronized (((X4.k) this.f4181b).f18285e) {
                ((X4.k) this.f4181b).a();
                throw th2;
            }
        }
    }

    private final void b() {
        ServiceConnectionC4391i1 serviceConnectionC4391i1 = (ServiceConnectionC4391i1) this.f4182c;
        synchronized (serviceConnectionC4391i1) {
            try {
                serviceConnectionC4391i1.f52690a = false;
                C4394j1 c4394j1 = serviceConnectionC4391i1.f52692c;
                if (!c4394j1.S()) {
                    S s6 = ((C4390i0) c4394j1.f50144b).f52673g;
                    C4390i0.m(s6);
                    s6.n.b("Connected to remote service");
                    InterfaceC4355C interfaceC4355C = (InterfaceC4355C) this.f4181b;
                    c4394j1.B();
                    Preconditions.checkNotNull(interfaceC4355C);
                    c4394j1.f52698e = interfaceC4355C;
                    c4394j1.O();
                    c4394j1.Q();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        C4394j1 c4394j12 = ((ServiceConnectionC4391i1) this.f4182c).f52692c;
        ScheduledExecutorService scheduledExecutorService = c4394j12.f52701h;
        if (scheduledExecutorService != null) {
            scheduledExecutorService.shutdownNow();
            c4394j12.f52701h = null;
        }
    }

    private final void c() {
        List list;
        boolean z5;
        List list2;
        List list3;
        Runnable runnable;
        List list4;
        ((SingleThreadCachedScheduler) this.f4182c).tryExecuteRunnable((Runnable) this.f4181b);
        while (true) {
            list = ((SingleThreadCachedScheduler) this.f4182c).queue;
            synchronized (list) {
                try {
                    z5 = ((SingleThreadCachedScheduler) this.f4182c).isTeardown;
                    if (z5) {
                        return;
                    }
                    list2 = ((SingleThreadCachedScheduler) this.f4182c).queue;
                    if (list2.isEmpty()) {
                        ((SingleThreadCachedScheduler) this.f4182c).isThreadProcessing = false;
                        return;
                    }
                    list3 = ((SingleThreadCachedScheduler) this.f4182c).queue;
                    runnable = (Runnable) list3.get(0);
                    list4 = ((SingleThreadCachedScheduler) this.f4182c).queue;
                    list4.remove(0);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            ((SingleThreadCachedScheduler) this.f4182c).tryExecuteRunnable(runnable);
        }
    }

    private final void d() {
        C4878n c4878n = (C4878n) this.f4182c;
        try {
            Task task = (Task) c4878n.f55161c.e((Task) this.f4181b);
            if (task == null) {
                c4878n.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Ib.k kVar = AbstractC4875k.f55149b;
            task.f(kVar, c4878n);
            task.e(kVar, c4878n);
            task.a(kVar, c4878n);
        } catch (C4872h e10) {
            if (!(e10.getCause() instanceof Exception)) {
                c4878n.f55162d.r(e10);
            } else {
                c4878n.f55162d.r((Exception) e10.getCause());
            }
        } catch (Exception e11) {
            c4878n.f55162d.r(e11);
        }
    }

    private final void e() {
        C4879o c4879o = (C4879o) this.f4182c;
        synchronized (c4879o.f55165c) {
            try {
                InterfaceC4870f interfaceC4870f = (InterfaceC4870f) c4879o.f55166d;
                if (interfaceC4870f != null) {
                    interfaceC4870f.onComplete((Task) this.f4181b);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void f() {
        C4879o c4879o = (C4879o) this.f4182c;
        synchronized (c4879o.f55165c) {
            try {
                OnFailureListener onFailureListener = (OnFailureListener) c4879o.f55166d;
                if (onFailureListener != null) {
                    onFailureListener.onFailure((Exception) Preconditions.checkNotNull(((Task) this.f4181b).i()));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void g() {
        C4879o c4879o = (C4879o) this.f4182c;
        synchronized (c4879o.f55165c) {
            try {
                OnSuccessListener onSuccessListener = (OnSuccessListener) c4879o.f55166d;
                if (onSuccessListener != null) {
                    onSuccessListener.onSuccess(((Task) this.f4181b).j());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void h() {
        C4879o c4879o = (C4879o) this.f4182c;
        try {
            Task r5 = ((InterfaceC4873i) c4879o.f55165c).r(((Task) this.f4181b).j());
            if (r5 == null) {
                c4879o.onFailure(new NullPointerException("Continuation returned null"));
                return;
            }
            Ib.k kVar = AbstractC4875k.f55149b;
            r5.f(kVar, c4879o);
            r5.e(kVar, c4879o);
            r5.a(kVar, c4879o);
        } catch (CancellationException unused) {
            c4879o.b();
        } catch (C4872h e10) {
            if (e10.getCause() instanceof Exception) {
                c4879o.onFailure((Exception) e10.getCause());
            } else {
                c4879o.onFailure(e10);
            }
        } catch (Exception e11) {
            c4879o.onFailure(e11);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        ((java.lang.Runnable) r10.f4181b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        r10.f4181b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007c, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005d, code lost:
    
        Jd.k.f8474f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r10.f4181b), (java.lang.Throwable) r3);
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
    public void i() {
        /*
            r10 = this;
            r0 = 0
            r1 = r0
        L2:
            java.lang.Object r2 = r10.f4182c     // Catch: java.lang.Throwable -> L58
            Jd.k r2 = (Jd.k) r2     // Catch: java.lang.Throwable -> L58
            java.util.ArrayDeque r2 = r2.f8476b     // Catch: java.lang.Throwable -> L58
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L58
            r3 = 1
            if (r0 != 0) goto L2c
            java.lang.Object r0 = r10.f4182c     // Catch: java.lang.Throwable -> L20
            Jd.k r0 = (Jd.k) r0     // Catch: java.lang.Throwable -> L20
            int r4 = r0.f8477c     // Catch: java.lang.Throwable -> L20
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
            goto L7d
        L22:
            long r6 = r0.f8478d     // Catch: java.lang.Throwable -> L20
            r8 = 1
            long r6 = r6 + r8
            r0.f8478d = r6     // Catch: java.lang.Throwable -> L20
            r0.f8477c = r5     // Catch: java.lang.Throwable -> L20
            r0 = r3
        L2c:
            java.lang.Object r4 = r10.f4182c     // Catch: java.lang.Throwable -> L20
            Jd.k r4 = (Jd.k) r4     // Catch: java.lang.Throwable -> L20
            java.util.ArrayDeque r4 = r4.f8476b     // Catch: java.lang.Throwable -> L20
            java.lang.Object r4 = r4.poll()     // Catch: java.lang.Throwable -> L20
            java.lang.Runnable r4 = (java.lang.Runnable) r4     // Catch: java.lang.Throwable -> L20
            r10.f4181b = r4     // Catch: java.lang.Throwable -> L20
            if (r4 != 0) goto L47
            java.lang.Object r0 = r10.f4182c     // Catch: java.lang.Throwable -> L20
            Jd.k r0 = (Jd.k) r0     // Catch: java.lang.Throwable -> L20
            r0.f8477c = r3     // Catch: java.lang.Throwable -> L20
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
            java.lang.Object r3 = r10.f4181b     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
            r3.run()     // Catch: java.lang.Throwable -> L5a java.lang.RuntimeException -> L5c
        L55:
            r10.f4181b = r2     // Catch: java.lang.Throwable -> L58
            goto L2
        L58:
            r0 = move-exception
            goto L7f
        L5a:
            r0 = move-exception
            goto L7a
        L5c:
            r3 = move-exception
            java.util.logging.Logger r4 = Jd.k.f8474f     // Catch: java.lang.Throwable -> L5a
            java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L5a
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5a
            r6.<init>()     // Catch: java.lang.Throwable -> L5a
            java.lang.String r7 = "Exception while executing runnable "
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r7 = r10.f4181b     // Catch: java.lang.Throwable -> L5a
            java.lang.Runnable r7 = (java.lang.Runnable) r7     // Catch: java.lang.Throwable -> L5a
            r6.append(r7)     // Catch: java.lang.Throwable -> L5a
            java.lang.String r6 = r6.toString()     // Catch: java.lang.Throwable -> L5a
            r4.log(r5, r6, r3)     // Catch: java.lang.Throwable -> L5a
            goto L55
        L7a:
            r10.f4181b = r2     // Catch: java.lang.Throwable -> L58
            throw r0     // Catch: java.lang.Throwable -> L58
        L7d:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            throw r0     // Catch: java.lang.Throwable -> L58
        L7f:
            if (r1 == 0) goto L88
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            r1.interrupt()
        L88:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Eb.h.i():void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:110|(1:112)(8:351|352|353|(1:355)(2:379|(4:381|357|358|(28:360|(2:362|363)(1:376)|364|365|367|368|369|114|(2:116|(2:118|(1:(2:121|(2:123|(2:125|(1:127)(1:344))(1:345))(1:346))(1:347))(1:348))(1:349))(1:350)|128|129|130|(1:132)(1:341)|133|(1:135)(1:340)|136|(1:138)|140|141|(1:143)(2:337|(8:339|(3:330|331|(6:333|(5:148|(1:150)(3:321|(3:324|(1:326)(1:327)|322)|328)|(1:152)(1:320)|153|(39:155|(1:157)(1:317)|158|(1:160)|161|(1:163)(1:316)|164|(1:166)|(3:315|168|(28:170|171|(2:310|(18:312|(1:187)(1:309)|188|(1:190)|191|(2:303|(1:308))(1:195)|196|(3:299|(1:301)|302)|200|(1:202)|203|(1:207)|208|(3:210|(7:212|(1:214)(1:255)|215|(1:217)|218|(7:222|(1:224)|225|226|227|(1:233)|230)|237)(1:256)|238)(10:257|(4:259|(2:262|(6:264|(1:266)(1:296)|267|(1:269)|270|271))|297|271)(1:298)|272|(1:274)|275|276|277|278|279|(5:281|(1:283)(1:291)|(1:287)|(1:289)|290))|239|(3:241|(1:243)(1:252)|(5:245|(1:247)|248|(1:250)|251))|253|254))(1:174)|175|(1:184)|185|(0)(0)|188|(0)|191|(1:193)|303|(1:308)|196|(1:198)|299|(0)|302|200|(0)|203|(2:205|207)|208|(0)(0)|239|(0)|253|254))|313|171|(0)|310|(0)|175|(1:184)|185|(0)(0)|188|(0)|191|(0)|303|(0)|196|(0)|299|(0)|302|200|(0)|203|(0)|208|(0)(0)|239|(0)|253|254)(2:318|319))|329|(0)(0)|153|(0)(0)))|146|(0)|329|(0)(0)|153|(0)(0)))|144|(0)|146|(0)|329|(0)(0)|153|(0)(0))(1:377)))|356|357|358|(0)(0))|113|114|(0)(0)|128|129|130|(0)(0)|133|(0)(0)|136|(0)|140|141|(0)(0)|144|(0)|146|(0)|329|(0)(0)|153|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(8:351|352|353|(1:355)(2:379|(4:381|357|358|(28:360|(2:362|363)(1:376)|364|365|367|368|369|114|(2:116|(2:118|(1:(2:121|(2:123|(2:125|(1:127)(1:344))(1:345))(1:346))(1:347))(1:348))(1:349))(1:350)|128|129|130|(1:132)(1:341)|133|(1:135)(1:340)|136|(1:138)|140|141|(1:143)(2:337|(8:339|(3:330|331|(6:333|(5:148|(1:150)(3:321|(3:324|(1:326)(1:327)|322)|328)|(1:152)(1:320)|153|(39:155|(1:157)(1:317)|158|(1:160)|161|(1:163)(1:316)|164|(1:166)|(3:315|168|(28:170|171|(2:310|(18:312|(1:187)(1:309)|188|(1:190)|191|(2:303|(1:308))(1:195)|196|(3:299|(1:301)|302)|200|(1:202)|203|(1:207)|208|(3:210|(7:212|(1:214)(1:255)|215|(1:217)|218|(7:222|(1:224)|225|226|227|(1:233)|230)|237)(1:256)|238)(10:257|(4:259|(2:262|(6:264|(1:266)(1:296)|267|(1:269)|270|271))|297|271)(1:298)|272|(1:274)|275|276|277|278|279|(5:281|(1:283)(1:291)|(1:287)|(1:289)|290))|239|(3:241|(1:243)(1:252)|(5:245|(1:247)|248|(1:250)|251))|253|254))(1:174)|175|(1:184)|185|(0)(0)|188|(0)|191|(1:193)|303|(1:308)|196|(1:198)|299|(0)|302|200|(0)|203|(2:205|207)|208|(0)(0)|239|(0)|253|254))|313|171|(0)|310|(0)|175|(1:184)|185|(0)(0)|188|(0)|191|(0)|303|(0)|196|(0)|299|(0)|302|200|(0)|203|(0)|208|(0)(0)|239|(0)|253|254)(2:318|319))|329|(0)(0)|153|(0)(0)))|146|(0)|329|(0)(0)|153|(0)(0)))|144|(0)|146|(0)|329|(0)(0)|153|(0)(0))(1:377)))|356|357|358|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x05a0, code lost:
    
        if (r15.X() == 1) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x07ec, code lost:
    
        if (r0.enabled != false) goto L302;
     */
    /* JADX WARN: Code restructure failed: missing block: B:342:0x040b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:343:0x040c, code lost:
    
        nc.C4390i0.m(r14);
        r14.f52428g.d(nc.S.J(r6), r0, "Fetching Google App Id failed with exception. appId");
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x033b, code lost:
    
        r10 = r27;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x03fb A[Catch: IllegalStateException -> 0x040b, TRY_LEAVE, TryCatch #21 {IllegalStateException -> 0x040b, blocks: (B:130:0x03e0, B:133:0x03ef, B:136:0x03f7, B:138:0x03fb, B:341:0x03e9), top: B:129:0x03e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x06b4  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x076a  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0783  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x06e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x09d9  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x044d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x043c  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x03f6  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x03e9 A[Catch: IllegalStateException -> 0x040b, TryCatch #21 {IllegalStateException -> 0x040b, blocks: (B:130:0x03e0, B:133:0x03ef, B:136:0x03f7, B:138:0x03fb, B:341:0x03e9), top: B:129:0x03e0 }] */
    /* JADX WARN: Removed duplicated region for block: B:350:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x030f A[Catch: NameNotFoundException -> 0x033b, TryCatch #22 {NameNotFoundException -> 0x033b, blocks: (B:358:0x0303, B:360:0x030f, B:362:0x031b), top: B:357:0x0303 }] */
    /* JADX WARN: Removed duplicated region for block: B:377:0x0335  */
    /* JADX WARN: Type inference failed for: r0v101, types: [nc.N0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 2948
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Eb.h.run():void");
    }

    public String toString() {
        switch (this.f4180a) {
            case 2:
                Runnable runnable = (Runnable) this.f4181b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                return "SequentialExecutorWorker{state=" + AbstractC0032a.t(((Jd.k) this.f4182c).f8477c) + "}";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ h(int i10, Object obj, Object obj2, boolean z5) {
        this.f4180a = i10;
        this.f4182c = obj;
        this.f4181b = obj2;
    }

    public h(C3056n c3056n, Mg.n nVar, v1.m mVar) {
        this.f4180a = 3;
        this.f4181b = c3056n;
        this.f4182c = mVar;
    }

    public h(C4394j1 c4394j1, V0 v02) {
        this.f4180a = 11;
        this.f4181b = v02;
        Objects.requireNonNull(c4394j1);
        this.f4182c = c4394j1;
    }

    public h(Jd.k kVar) {
        this.f4180a = 2;
        this.f4182c = kVar;
    }
}
