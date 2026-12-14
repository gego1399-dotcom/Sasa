package O9;

import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes3.dex */
public final class p implements o {

    /* renamed from: a, reason: collision with root package name */
    public final yl.k f11258a;

    /* renamed from: b, reason: collision with root package name */
    public final K8.c f11259b;

    public p(yl.k kVar, K8.c cVar) {
        this.f11258a = kVar;
        this.f11259b = cVar;
    }

    public final Object a(Q9.b bVar) {
        String message = bVar.getMessage();
        if (message == null) {
            message = bVar.f12801a.f12800a;
        }
        K8.c.c(this.f11259b, "Respond challenge request failed", "REMEMBER_ME_RESPOND_CHALLENGE_FAILED", message, null, 24);
        Result.Companion companion = Result.INSTANCE;
        return Result.m66constructorimpl(ResultKt.createFailure(bVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r8, java.lang.String r9, Cj.c r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof v9.w
            if (r0 == 0) goto L13
            r0 = r10
            v9.w r0 = (v9.w) r0
            int r1 = r0.f56782l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f56782l = r1
            goto L18
        L13:
            v9.w r0 = new v9.w
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.f56780j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f56782l
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r10)
            kotlin.Result r10 = (kotlin.Result) r10
            java.lang.Object r8 = r10.getValue()
            goto L4a
        L2f:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L37:
            kotlin.ResultKt.a(r10)
            com.checkout.components.rememberme.model.authentication.RespondChallengeRequest r10 = new com.checkout.components.rememberme.model.authentication.RespondChallengeRequest
            r10.<init>(r9)
            r0.f56782l = r3
            yl.k r9 = r7.f11258a
            java.lang.Object r8 = r9.e(r8, r10, r0)
            if (r8 != r1) goto L4a
            return r1
        L4a:
            java.lang.Throwable r9 = kotlin.Result.m69exceptionOrNullimpl(r8)
            if (r9 != 0) goto L9a
            kotlin.Pair r8 = (kotlin.Pair) r8
            java.lang.Object r8 = r8.f50800b
            com.checkout.components.rememberme.model.authentication.RespondChallengeResponse r8 = (com.checkout.components.rememberme.model.authentication.RespondChallengeResponse) r8
            java.lang.String r9 = r8.clientToken
            if (r9 == 0) goto L68
            boolean r9 = kotlin.text.StringsKt.G1(r9)
            if (r9 == 0) goto L61
            goto L68
        L61:
            java.lang.String r8 = r8.clientToken
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)
            return r8
        L68:
            com.checkout.components.rememberme.model.authentication.CreateChallengeResponse r9 = r8.f26428a
            if (r9 == 0) goto L7e
            int r10 = r9.attemptCount
            int r9 = r9.maxAttemptCount
            if (r10 != r9) goto L7e
            Q9.b r8 = new Q9.b
            Q9.a r9 = Q9.a.f12796d
            r8.<init>(r9)
            java.lang.Object r8 = r7.a(r8)
            return r8
        L7e:
            boolean r8 = r8.f26429b
            if (r8 != 0) goto L8e
            Q9.b r8 = new Q9.b
            Q9.a r9 = Q9.a.f12795c
            r8.<init>(r9)
            java.lang.Object r8 = r7.a(r8)
            return r8
        L8e:
            Q9.b r8 = new Q9.b
            Q9.a r9 = Q9.a.f12794b
            r8.<init>(r9)
            java.lang.Object r8 = r7.a(r8)
            return r8
        L9a:
            boolean r8 = r9 instanceof F9.a
            r10 = 0
            if (r8 == 0) goto La3
            r8 = r9
            F9.a r8 = (F9.a) r8
            goto La4
        La3:
            r8 = r10
        La4:
            java.lang.String r0 = r9.getMessage()
            if (r0 != 0) goto Lac
            java.lang.String r0 = "Unknown error"
        Lac:
            r4 = r0
            if (r8 == 0) goto Lb6
            int r8 = r8.f4998a
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r8)
        Lb6:
            java.lang.String r5 = kotlin.jvm.internal.j.A(r9, r10)
            r6 = 16
            K8.c r1 = r7.f11259b
            java.lang.String r2 = "Respond challenge request failed"
            java.lang.String r3 = "REMEMBER_ME_RESPOND_CHALLENGE_FAILED"
            K8.c.c(r1, r2, r3, r4, r5, r6)
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r8 = kotlin.Result.m66constructorimpl(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: O9.p.b(java.lang.String, java.lang.String, Cj.c):java.lang.Object");
    }
}
