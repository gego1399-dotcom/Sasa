package fl;

/* loaded from: classes.dex */
public final /* synthetic */ class e extends kotlin.jvm.internal.i implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public static final e f44798a = new e(3, i.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0075, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    @Override // Kj.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            r8 = this;
            r0 = r9
            fl.i r0 = (fl.i) r0
            r5 = r10
            ll.f r5 = (ll.InterfaceC4177f) r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r9 = fl.i.f44806d
            r0.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r9 = fl.i.f44811i
            java.lang.Object r9 = r9.get(r0)
            fl.q r9 = (fl.q) r9
        L13:
            boolean r10 = r0.y()
            if (r10 == 0) goto L20
            Od.w r9 = fl.k.f44830l
            ll.e r5 = (ll.C4176e) r5
            r5.f51553e = r9
            goto L73
        L20:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r10 = fl.i.f44807e
            long r3 = r10.getAndIncrement(r0)
            int r10 = fl.k.f44820b
            long r10 = (long) r10
            long r1 = r3 / r10
            long r10 = r3 % r10
            int r10 = (int) r10
            long r6 = r9.f47253c
            int r11 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r11 == 0) goto L3e
            fl.q r11 = r0.l(r1, r9)
            if (r11 != 0) goto L3b
            goto L13
        L3b:
            r1 = r11
        L3c:
            r2 = r10
            goto L40
        L3e:
            r1 = r9
            goto L3c
        L40:
            java.lang.Object r9 = r0.J(r1, r2, r3, r5)
            r11 = r1
            Od.w r10 = fl.k.m
            if (r9 != r10) goto L57
            boolean r9 = r5 instanceof dl.R0
            if (r9 == 0) goto L50
            dl.R0 r5 = (dl.R0) r5
            goto L51
        L50:
            r5 = 0
        L51:
            if (r5 == 0) goto L73
            r5.b(r11, r2)
            goto L73
        L57:
            Od.w r10 = fl.k.f44831o
            if (r9 != r10) goto L68
            long r9 = r0.u()
            int r9 = (r3 > r9 ? 1 : (r3 == r9 ? 0 : -1))
            if (r9 >= 0) goto L66
            r11.b()
        L66:
            r9 = r11
            goto L13
        L68:
            Od.w r10 = fl.k.n
            if (r9 == r10) goto L76
            r11.b()
            ll.e r5 = (ll.C4176e) r5
            r5.f51553e = r9
        L73:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L76:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "unexpected"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: fl.e.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
