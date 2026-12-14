package O9;

import com.checkout.components.interfaces.data.PrimitiveSharedFlowRepository;
import com.checkout.components.interfaces.data.PrimitiveStateFlowRepository;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import dl.AbstractC3026C;
import dl.W;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a implements P8.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11212a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final d f11213b;

    /* renamed from: c, reason: collision with root package name */
    public final CheckoutKMPRememberMe f11214c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f11215d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC3026C f11216e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f11217f;

    public a(d dVar, CheckoutKMPRememberMe checkoutKMPRememberMe, PrimitiveSharedFlowRepository primitiveSharedFlowRepository, boolean z5) {
        C4061e c4061e = W.f42970a;
        ExecutorC4060d dispatcher = ExecutorC4060d.f50774b;
        Intrinsics.d(dispatcher, "dispatcher");
        this.f11213b = dVar;
        this.f11214c = checkoutKMPRememberMe;
        this.f11217f = primitiveSharedFlowRepository;
        this.f11215d = z5;
        this.f11216e = dispatcher;
    }

    @Override // P8.a
    public final /* bridge */ /* synthetic */ Object a(Object obj, Cj.c cVar) {
        switch (this.f11212a) {
        }
        return b((String) obj, cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r6, Cj.c r7) {
        /*
            r5 = this;
            int r0 = r5.f11212a
            switch(r0) {
                case 0: goto L4e;
                default: goto L5;
            }
        L5:
            boolean r0 = r7 instanceof v9.C5037E
            if (r0 == 0) goto L18
            r0 = r7
            v9.E r0 = (v9.C5037E) r0
            int r1 = r0.f56716l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L18
            int r1 = r1 - r2
            r0.f56716l = r1
            goto L1d
        L18:
            v9.E r0 = new v9.E
            r0.<init>(r5, r7)
        L1d:
            java.lang.Object r7 = r0.f56714j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56716l
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.a(r7)
            goto L4b
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L36:
            kotlin.ResultKt.a(r7)
            v9.y r7 = new v9.y
            r2 = 5
            r4 = 0
            r7.<init>(r6, r5, r4, r2)
            r0.f56716l = r3
            dl.C r6 = r5.f11216e
            java.lang.Object r6 = dl.J.C(r6, r7, r0)
            if (r6 != r1) goto L4b
            goto L4d
        L4b:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L4d:
            return r1
        L4e:
            boolean r0 = r7 instanceof v9.C5034B
            if (r0 == 0) goto L61
            r0 = r7
            v9.B r0 = (v9.C5034B) r0
            int r1 = r0.f56693l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L61
            int r1 = r1 - r2
            r0.f56693l = r1
            goto L66
        L61:
            v9.B r0 = new v9.B
            r0.<init>(r5, r7)
        L66:
            java.lang.Object r7 = r0.f56691j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56693l
            r3 = 1
            if (r2 == 0) goto L7f
            if (r2 != r3) goto L77
            kotlin.ResultKt.a(r7)
            goto L94
        L77:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L7f:
            kotlin.ResultKt.a(r7)
            v9.y r7 = new v9.y
            r2 = 3
            r4 = 0
            r7.<init>(r6, r5, r4, r2)
            r0.f56693l = r3
            dl.C r6 = r5.f11216e
            java.lang.Object r6 = dl.J.C(r6, r7, r0)
            if (r6 != r1) goto L94
            goto L96
        L94:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L96:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: O9.a.b(java.lang.String, Cj.c):java.lang.Object");
    }

    public a(d dVar, CheckoutKMPRememberMe checkoutKMPRememberMe, PrimitiveStateFlowRepository primitiveStateFlowRepository, boolean z5) {
        C4061e c4061e = W.f42970a;
        ExecutorC4060d dispatcher = ExecutorC4060d.f50774b;
        Intrinsics.d(dispatcher, "dispatcher");
        this.f11213b = dVar;
        this.f11214c = checkoutKMPRememberMe;
        this.f11217f = primitiveStateFlowRepository;
        this.f11215d = z5;
        this.f11216e = dispatcher;
    }
}
