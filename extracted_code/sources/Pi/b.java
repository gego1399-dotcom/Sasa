package Pi;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class b extends f {

    /* renamed from: b, reason: collision with root package name */
    public final List f12458b;

    /* renamed from: c, reason: collision with root package name */
    public final Aj.k f12459c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12460d;

    /* renamed from: e, reason: collision with root package name */
    public int f12461e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Object context, List interceptors, Object subject, Aj.k kVar) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(interceptors, "interceptors");
        Intrinsics.d(subject, "subject");
        this.f12458b = interceptors;
        this.f12459c = kVar;
        this.f12460d = subject;
    }

    @Override // Pi.f
    public final Object a(Object obj, Cj.c cVar) {
        this.f12461e = 0;
        Intrinsics.d(obj, "<set-?>");
        this.f12460d = obj;
        return c(cVar);
    }

    @Override // Pi.f
    public final Object b() {
        return this.f12460d;
    }

    @Override // Pi.f
    public final Object c(Continuation continuation) {
        int i10 = this.f12461e;
        if (i10 < 0) {
            return this.f12460d;
        }
        if (i10 < this.f12458b.size()) {
            return e(continuation);
        }
        this.f12461e = -1;
        return this.f12460d;
    }

    @Override // Pi.f
    public final Object d(Object obj, Continuation continuation) {
        Intrinsics.d(obj, "<set-?>");
        this.f12460d = obj;
        return c(continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0041 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof Pi.a
            if (r0 == 0) goto L13
            r0 = r7
            Pi.a r0 = (Pi.a) r0
            int r1 = r0.f12457l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f12457l = r1
            goto L18
        L13:
            Pi.a r0 = new Pi.a
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f12455j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f12457l
            r3 = 1
            if (r2 == 0) goto L2e
            if (r2 != r3) goto L26
            goto L2e
        L26:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L2e:
            kotlin.ResultKt.a(r7)
        L31:
            int r7 = r6.f12461e
            r2 = -1
            if (r7 != r2) goto L37
            goto L41
        L37:
            java.util.List r4 = r6.f12458b
            int r5 = r4.size()
            if (r7 < r5) goto L44
            r6.f12461e = r2
        L41:
            java.lang.Object r7 = r6.f12460d
            return r7
        L44:
            java.lang.Object r2 = r4.get(r7)
            Kj.n r2 = (Kj.n) r2
            int r7 = r7 + 1
            r6.f12461e = r7
            java.lang.Object r7 = r6.f12460d
            r0.f12457l = r3
            java.lang.Object r7 = r2.invoke(r6, r7, r0)
            if (r7 != r1) goto L31
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: Pi.b.e(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f12459c;
    }
}
