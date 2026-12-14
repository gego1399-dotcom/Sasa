package T0;

import android.view.View;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes3.dex */
public final class U implements dl.G {

    /* renamed from: a, reason: collision with root package name */
    public final View f15318a;

    /* renamed from: b, reason: collision with root package name */
    public final i1.x f15319b;

    /* renamed from: c, reason: collision with root package name */
    public final dl.G f15320c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicReference f15321d = new AtomicReference(null);

    public U(View view, i1.x xVar, dl.G g8) {
        this.f15318a = view;
        this.f15319b = xVar;
        this.f15320c = g8;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Y.n r6, Cj.c r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof T0.T
            if (r0 == 0) goto L13
            r0 = r7
            T0.T r0 = (T0.T) r0
            int r1 = r0.f15316l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f15316l = r1
            goto L18
        L13:
            T0.T r0 = new T0.T
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f15314j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f15316l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2d:
            kotlin.ResultKt.a(r7)
            goto L53
        L31:
            kotlin.ResultKt.a(r7)
            A.g r7 = new A.g
            r2 = 8
            r7.<init>(r2, r6, r5)
            D.b r6 = new D.b
            r2 = 10
            r4 = 0
            r6.<init>(r5, r4, r2)
            r0.f15316l = r3
            B.f r2 = new B.f
            java.util.concurrent.atomic.AtomicReference r3 = r5.f15321d
            r2.<init>(r7, r3, r6, r4)
            java.lang.Object r6 = dl.J.k(r2, r0)
            if (r6 != r1) goto L53
            return r1
        L53:
            kotlin.g r6 = new kotlin.g
            r6.<init>()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.U.a(Y.n, Cj.c):java.lang.Object");
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f15320c.getCoroutineContext();
    }
}
