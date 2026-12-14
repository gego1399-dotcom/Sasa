package Li;

import gl.InterfaceC3448j;
import io.ktor.utils.io.G;
import java.nio.charset.Charset;
import kotlinx.serialization.KSerializer;

/* loaded from: classes4.dex */
public final class g implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public int f9867a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f9868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f9869c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f9870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ KSerializer f9871e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Charset f9872f;

    public g(G g8, a aVar, i iVar, KSerializer kSerializer, Charset charset) {
        this.f9868b = g8;
        this.f9869c = aVar;
        this.f9870d = iVar;
        this.f9871e = kSerializer;
        this.f9872f = charset;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0087, code lost:
    
        if (((io.ktor.utils.io.C3790m) r3).h(r0) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0089, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x007c, code lost:
    
        if (io.ktor.utils.io.J.s(r3, r8, r8.length, r0) != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        if (io.ktor.utils.io.J.s(r3, r9, r9.length, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof Li.f
            if (r0 == 0) goto L13
            r0 = r9
            Li.f r0 = (Li.f) r0
            int r1 = r0.f9865k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9865k = r1
            goto L18
        L13:
            Li.f r0 = new Li.f
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f9864j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9865k
            io.ktor.utils.io.G r3 = r7.f9868b
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3d
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            kotlin.ResultKt.a(r9)
            goto L8a
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            kotlin.ResultKt.a(r9)
            goto L7f
        L3d:
            java.lang.Object r8 = r0.m
            kotlin.ResultKt.a(r9)
            goto L60
        L43:
            kotlin.ResultKt.a(r9)
            int r9 = r7.f9867a
            int r2 = r9 + 1
            r7.f9867a = r2
            if (r9 < 0) goto L8d
            if (r9 <= 0) goto L60
            Li.a r9 = r7.f9869c
            byte[] r9 = r9.f9856c
            r0.m = r8
            r0.f9865k = r6
            int r2 = r9.length
            java.lang.Object r9 = io.ktor.utils.io.J.s(r3, r9, r2, r0)
            if (r9 != r1) goto L60
            goto L89
        L60:
            Li.i r9 = r7.f9870d
            xl.d r9 = r9.f9879a
            kotlinx.serialization.KSerializer r2 = r7.f9871e
            sl.i r2 = (sl.i) r2
            java.lang.String r8 = r9.b(r8, r2)
            java.nio.charset.Charset r9 = r7.f9872f
            byte[] r8 = x8.AbstractC5192a.N(r8, r9)
            r9 = 0
            r0.m = r9
            r0.f9865k = r5
            int r9 = r8.length
            java.lang.Object r8 = io.ktor.utils.io.J.s(r3, r8, r9, r0)
            if (r8 != r1) goto L7f
            goto L89
        L7f:
            r0.f9865k = r4
            io.ktor.utils.io.m r3 = (io.ktor.utils.io.C3790m) r3
            java.lang.Object r8 = r3.h(r0)
            if (r8 != r1) goto L8a
        L89:
            return r1
        L8a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L8d:
            java.lang.ArithmeticException r8 = new java.lang.ArithmeticException
            java.lang.String r9 = "Index overflow has happened"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: Li.g.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
