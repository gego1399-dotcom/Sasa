package y7;

import K8.c;
import com.checkout.components.card.operations.network.model.ErrorResponse;
import java.io.IOException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.k;
import u8.C4910c;
import v7.C5028a;
import x7.C5191a;
import x7.b;
import x7.d;

/* renamed from: y7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5324a {

    /* renamed from: a, reason: collision with root package name */
    public final C5028a f58359a;

    /* renamed from: b, reason: collision with root package name */
    public final L8.a f58360b;

    /* renamed from: c, reason: collision with root package name */
    public final c f58361c;

    /* renamed from: d, reason: collision with root package name */
    public d f58362d;

    public C5324a(C5028a c5028a, L8.a aVar, c cVar) {
        this.f58359a = c5028a;
        this.f58360b = aVar;
        this.f58361c = cVar;
    }

    public static final Throwable a(C5324a c5324a, d dVar) {
        if (dVar instanceof x7.c) {
            ErrorResponse errorResponse = ((x7.c) dVar).f57468a;
            return new IOException(String.valueOf(errorResponse != null ? errorResponse.errorType : null), new Throwable(String.valueOf(errorResponse != null ? errorResponse.errorCodes : null)));
        }
        if (dVar instanceof b) {
            u7.b[] bVarArr = u7.b.f55390a;
            Throwable th2 = ((b) dVar).f57467a;
            c(c5324a, th2);
            return th2;
        }
        if (!(dVar instanceof C5191a)) {
            throw new NoWhenBranchMatchedException();
        }
        Exception exc = ((C5191a) dVar).f57466a;
        u7.b[] bVarArr2 = u7.b.f55390a;
        c(c5324a, exc);
        return exc;
    }

    public static void c(C5324a c5324a, Throwable th2) {
        u7.b[] bVarArr = u7.b.f55390a;
        ((C4910c) c5324a.f58361c).h("internal_error", "CARD_METADATA_RESPONSE_ERROR", "Card metadata request failed due to unexpected error", k.X(th2));
    }

    public final boolean b() {
        d dVar = this.f58362d;
        if (dVar == null) {
            return false;
        }
        if (!(dVar instanceof x7.c)) {
            if (dVar instanceof b) {
                return true;
            }
            if (dVar instanceof C5191a) {
                return false;
            }
            throw new NoWhenBranchMatchedException();
        }
        int i10 = ((x7.c) dVar).f57469b;
        if (i10 == 408 || i10 == 413 || i10 == 429 || i10 == 500) {
            return true;
        }
        return 502 <= i10 && i10 < 600;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(com.checkout.components.card.operations.network.model.CardMetaDataRequest r7, Cj.c r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof m7.s
            if (r0 == 0) goto L13
            r0 = r8
            m7.s r0 = (m7.s) r0
            int r1 = r0.f51697l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f51697l = r1
            goto L18
        L13:
            m7.s r0 = new m7.s
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f51695j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f51697l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r8)
            goto L49
        L29:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L31:
            kotlin.ResultKt.a(r8)
            kl.e r8 = dl.W.f42970a
            kl.d r8 = kl.ExecutorC4060d.f50774b
            com.shakebugs.shake.internal.V r2 = new com.shakebugs.shake.internal.V
            r4 = 19
            r5 = 0
            r2.<init>(r6, r7, r5, r4)
            r0.f51697l = r3
            java.lang.Object r8 = dl.J.C(r8, r2, r0)
            if (r8 != r1) goto L49
            return r1
        L49:
            kotlin.Result r8 = (kotlin.Result) r8
            java.lang.Object r7 = r8.getValue()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y7.C5324a.d(com.checkout.components.card.operations.network.model.CardMetaDataRequest, Cj.c):java.lang.Object");
    }
}
