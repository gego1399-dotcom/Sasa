package O9;

import B.C0132e;
import com.checkout.components.interfaces.error.CheckoutError;
import com.checkout.components.interfaces.error.CheckoutErrorCode;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class q implements P8.a {

    /* renamed from: a, reason: collision with root package name */
    public final F9.g f11260a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicBoolean f11261b = new AtomicBoolean(false);

    public q(F9.g gVar) {
        this.f11260a = gVar;
    }

    public static void d(q qVar, String str, C0132e c0132e, int i10) {
        boolean z5 = (i10 & 4) == 0;
        F9.g gVar = qVar.f11260a;
        CheckoutError.Validation validation = new CheckoutError.Validation(str, CheckoutErrorCode.VALIDATION_FAILED, com.checkout.components.interfaces.error.a.e(gVar.m, null));
        Function1 function1 = gVar.f5027l;
        if (function1 != null) {
            function1.invoke(validation);
        }
        if (z5) {
            K8.c.b(gVar.f5029p, validation, null, 4);
        }
        c0132e.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Gl.r r28, com.checkout.components.interfaces.model.TokenDetailsResponse r29, java.lang.String r30, java.lang.String r31, java.lang.String r32, kotlin.jvm.functions.Function0 r33, Cj.c r34) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O9.q.b(Gl.r, com.checkout.components.interfaces.model.TokenDetailsResponse, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x02ee, code lost:
    
        if (b(r6, r5, r4, r10, r7, r17, r8) == r9) goto L117;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x014c  */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v27, types: [F9.g, Gl.r, com.checkout.components.interfaces.api.TokenizableComponent, com.checkout.components.interfaces.model.TokenDetailsResponse, java.lang.String, kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r12v33 */
    /* JADX WARN: Type inference failed for: r14v8, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r29v0, types: [O9.q] */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(kotlin.jvm.functions.Function0 r30, Cj.c r31) {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: O9.q.c(kotlin.jvm.functions.Function0, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Override // P8.a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.jvm.functions.Function0 r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof v9.C5033A
            if (r0 == 0) goto L13
            r0 = r8
            v9.A r0 = (v9.C5033A) r0
            int r1 = r0.f56690l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56690l = r1
            goto L18
        L13:
            v9.A r0 = new v9.A
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f56688j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56690l
            r3 = 0
            java.util.concurrent.atomic.AtomicBoolean r4 = r6.f11261b
            r5 = 1
            if (r2 == 0) goto L36
            if (r2 != r5) goto L2e
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L2c
            goto L4b
        L2c:
            r7 = move-exception
            goto L51
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L36:
            kotlin.ResultKt.a(r8)
            boolean r8 = r4.compareAndSet(r3, r5)
            if (r8 != 0) goto L42
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L42:
            r0.f56690l = r5     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r7 = r6.c(r7, r0)     // Catch: java.lang.Throwable -> L2c
            if (r7 != r1) goto L4b
            return r1
        L4b:
            r4.set(r3)
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L51:
            r4.set(r3)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: O9.q.a(kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
