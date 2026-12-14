package xi;

import dl.C3064r0;
import dl.J;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: xi.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5213d {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f57568f = AtomicIntegerFieldUpdater.newUpdater(C5213d.class, "requestLogged");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f57569g = AtomicIntegerFieldUpdater.newUpdater(C5213d.class, "responseLogged");

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC5216g f57570a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f57571b = new StringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public final StringBuilder f57572c = new StringBuilder();

    /* renamed from: d, reason: collision with root package name */
    public final C3064r0 f57573d = J.c();

    /* renamed from: e, reason: collision with root package name */
    public final C3064r0 f57574e = J.c();
    private volatile /* synthetic */ int requestLogged = 0;
    private volatile /* synthetic */ int responseLogged = 0;

    public C5213d(InterfaceC5216g interfaceC5216g) {
        this.f57570a = interfaceC5216g;
    }

    public final void a() {
        C3064r0 c3064r0 = this.f57573d;
        if (f57568f.compareAndSet(this, 0, 1)) {
            try {
                String obj = StringsKt.g2(this.f57571b).toString();
                if (obj.length() > 0) {
                    this.f57570a.log(obj);
                }
            } finally {
                c3064r0.h0();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Cj.c r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof xi.C5210a
            if (r0 == 0) goto L13
            r0 = r5
            xi.a r0 = (xi.C5210a) r0
            int r1 = r0.f57561l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f57561l = r1
            goto L18
        L13:
            xi.a r0 = new xi.a
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f57559j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f57561l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r5)
            goto L4b
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.a(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r5 = xi.C5213d.f57569g
            r2 = 0
            boolean r5 = r5.compareAndSet(r4, r2, r3)
            if (r5 != 0) goto L40
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L40:
            r0.f57561l = r3
            dl.r0 r5 = r4.f57573d
            java.lang.Object r5 = r5.p(r0)
            if (r5 != r1) goto L4b
            return r1
        L4b:
            java.lang.StringBuilder r5 = r4.f57572c
            java.lang.CharSequence r5 = kotlin.text.StringsKt.g2(r5)
            java.lang.String r5 = r5.toString()
            int r0 = r5.length()
            if (r0 <= 0) goto L60
            xi.g r0 = r4.f57570a
            r0.log(r5)
        L60:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xi.C5213d.b(Cj.c):java.lang.Object");
    }

    public final void c(String message) {
        Intrinsics.d(message, "message");
        String obj = StringsKt.g2(message).toString();
        StringBuilder sb2 = this.f57571b;
        sb2.append(obj);
        sb2.append('\n');
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof xi.C5211b
            if (r0 == 0) goto L13
            r0 = r6
            xi.b r0 = (xi.C5211b) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            xi.b r0 = new xi.b
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f57563k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.String r5 = r0.f57562j
            kotlin.ResultKt.a(r6)
            goto L43
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.a(r6)
            r0.f57562j = r5
            r0.m = r3
            dl.r0 r6 = r4.f57574e
            java.lang.Object r6 = r6.p(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.lang.StringBuilder r6 = r4.f57572c
            r6.append(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xi.C5213d.d(java.lang.String, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof xi.C5212c
            if (r0 == 0) goto L13
            r0 = r6
            xi.c r0 = (xi.C5212c) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            xi.c r0 = new xi.c
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f57566k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.String r5 = r0.f57565j
            kotlin.ResultKt.a(r6)
            goto L43
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.a(r6)
            r0.f57565j = r5
            r0.m = r3
            dl.r0 r6 = r4.f57573d
            java.lang.Object r6 = r6.p(r0)
            if (r6 != r1) goto L43
            return r1
        L43:
            java.lang.CharSequence r5 = kotlin.text.StringsKt.g2(r5)
            java.lang.String r5 = r5.toString()
            xi.g r6 = r4.f57570a
            r6.log(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: xi.C5213d.e(java.lang.String, Cj.c):java.lang.Object");
    }

    public final void f(String str) {
        String obj = StringsKt.g2(str).toString();
        StringBuilder sb2 = this.f57572c;
        sb2.append(obj);
        sb2.append('\n');
        this.f57574e.h0();
    }
}
