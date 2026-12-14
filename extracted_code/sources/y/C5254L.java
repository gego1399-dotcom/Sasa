package y;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import n0.C4335c;

/* renamed from: y.L, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5254L extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public C4335c f57881k;

    /* renamed from: l, reason: collision with root package name */
    public C5255M f57882l;
    public long[] m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f57883o;

    /* renamed from: p, reason: collision with root package name */
    public int f57884p;

    /* renamed from: q, reason: collision with root package name */
    public int f57885q;

    /* renamed from: r, reason: collision with root package name */
    public long f57886r;

    /* renamed from: s, reason: collision with root package name */
    public int f57887s;

    /* renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f57888t;
    public final /* synthetic */ C5255M u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ C4335c f57889v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5254L(C5255M c5255m, C4335c c4335c, Continuation continuation) {
        super(2, continuation);
        this.u = c5255m;
        this.f57889v = c4335c;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C5254L c5254l = new C5254L(this.u, this.f57889v, continuation);
        c5254l.f57888t = obj;
        return c5254l;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C5254L) create((al.l) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x006a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0096 -> B:5:0x0099). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0053 -> B:15:0x00a4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0055 -> B:6:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x0071 -> B:5:0x0099). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f57887s
            r4 = 8
            r5 = 1
            if (r2 == 0) goto L30
            if (r2 != r5) goto L28
            int r2 = r0.f57885q
            int r6 = r0.f57884p
            long r7 = r0.f57886r
            int r9 = r0.f57883o
            int r10 = r0.n
            long[] r11 = r0.m
            y.M r12 = r0.f57882l
            n0.c r13 = r0.f57881k
            java.lang.Object r14 = r0.f57888t
            al.l r14 = (al.l) r14
            kotlin.ResultKt.a(r22)
            goto L99
        L28:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L30:
            kotlin.ResultKt.a(r22)
            java.lang.Object r2 = r0.f57888t
            al.l r2 = (al.l) r2
            y.M r6 = r0.u
            y.K r7 = r6.f57891b
            long[] r7 = r7.f57876a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La9
            n0.c r9 = r0.f57889v
            r10 = 0
        L45:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto La4
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = 0
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L68:
            if (r2 >= r6) goto L9c
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.32E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L99
            int r15 = r9 << 3
            int r15 = r15 + r2
            r13.f52132b = r15
            y.K r3 = r12.f57891b
            java.lang.Object[] r3 = r3.f57877b
            r3 = r3[r15]
            r0.f57888t = r14
            r0.f57881k = r13
            r0.f57882l = r12
            r0.m = r11
            r0.n = r10
            r0.f57883o = r9
            r0.f57886r = r7
            r0.f57884p = r6
            r0.f57885q = r2
            r0.f57887s = r5
            java.lang.Object r3 = r14.d(r3, r0)
            if (r3 != r1) goto L99
            return r1
        L99:
            long r7 = r7 >> r4
            int r2 = r2 + r5
            goto L68
        L9c:
            if (r6 != r4) goto La9
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        La4:
            if (r10 == r8) goto La9
            int r10 = r10 + 1
            goto L45
        La9:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y.C5254L.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
