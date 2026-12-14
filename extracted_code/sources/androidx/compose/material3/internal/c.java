package androidx.compose.material3.internal;

import dl.G;
import gl.InterfaceC3448j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class c implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f20856a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f20857b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f20858c;

    public c(Ref.ObjectRef objectRef, G g8, Function2 function2) {
        this.f20856a = objectRef;
        this.f20857b = g8;
        this.f20858c = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof f0.C3237e
            if (r0 == 0) goto L13
            r0 = r8
            f0.e r0 = (f0.C3237e) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            f0.e r0 = new f0.e
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f44340l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r7 = r0.f44339k
            androidx.compose.material3.internal.c r0 = r0.f44338j
            kotlin.ResultKt.a(r8)
            goto L56
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            kotlin.ResultKt.a(r8)
            kotlin.jvm.internal.Ref$ObjectRef r8 = r6.f20856a
            java.lang.Object r8 = r8.f50892a
            dl.p0 r8 = (dl.InterfaceC3061p0) r8
            if (r8 == 0) goto L55
            androidx.compose.material3.internal.a r2 = new androidx.compose.material3.internal.a
            r2.<init>()
            r8.b(r2)
            r0.f44338j = r6
            r0.f44339k = r7
            r0.n = r3
            java.lang.Object r8 = r8.p(r0)
            if (r8 != r1) goto L55
            return r1
        L55:
            r0 = r6
        L56:
            kotlin.jvm.internal.Ref$ObjectRef r8 = r0.f20856a
            dl.G r1 = r0.f20857b
            dl.H r2 = dl.H.f42935d
            androidx.compose.material3.internal.b r4 = new androidx.compose.material3.internal.b
            kotlin.jvm.functions.Function2 r0 = r0.f20858c
            r5 = 0
            r4.<init>(r0, r7, r1, r5)
            dl.E0 r7 = dl.J.x(r1, r5, r2, r4, r3)
            r8.f50892a = r7
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.internal.c.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
