package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class c0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public r[] f22445j;

    /* renamed from: k, reason: collision with root package name */
    public d0 f22446k;

    /* renamed from: l, reason: collision with root package name */
    public S f22447l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public int f22448o;

    /* renamed from: p, reason: collision with root package name */
    public int f22449p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ r[] f22450q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ d0 f22451r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ S f22452s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(r[] rVarArr, d0 d0Var, S s6, Continuation continuation) {
        super(2, continuation);
        this.f22450q = rVarArr;
        this.f22451r = d0Var;
        this.f22452s = s6;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f22450q, this.f22451r, this.f22452s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((c0) create((P) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (androidx.room.d0.c(r7, r6, r11, r10) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005a, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0077 -> B:10:0x0078). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.f22449p
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L26
            if (r1 == r3) goto Le
            if (r1 != r2) goto L1e
        Le:
            int r1 = r10.f22448o
            int r4 = r10.n
            int r5 = r10.m
            androidx.room.S r6 = r10.f22447l
            androidx.room.d0 r7 = r10.f22446k
            androidx.room.r[] r8 = r10.f22445j
            kotlin.ResultKt.a(r11)
            goto L5a
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            kotlin.ResultKt.a(r11)
            androidx.room.r[] r11 = r10.f22450q
            int r1 = r11.length
            r4 = 0
            androidx.room.d0 r5 = r10.f22451r
            androidx.room.S r6 = r10.f22452s
            r8 = r11
            r11 = r4
            r7 = r5
        L34:
            if (r4 >= r1) goto L7a
            r5 = r8[r4]
            int r9 = r11 + 1
            int r5 = r5.ordinal()
            if (r5 == 0) goto L77
            if (r5 == r3) goto L62
            if (r5 != r2) goto L5c
            r10.f22445j = r8
            r10.f22446k = r7
            r10.f22447l = r6
            r10.m = r9
            r10.n = r4
            r10.f22448o = r1
            r10.f22449p = r2
            java.lang.Object r11 = androidx.room.d0.d(r7, r6, r11, r10)
            if (r11 != r0) goto L59
            goto L76
        L59:
            r5 = r9
        L5a:
            r11 = r5
            goto L78
        L5c:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        L62:
            r10.f22445j = r8
            r10.f22446k = r7
            r10.f22447l = r6
            r10.m = r9
            r10.n = r4
            r10.f22448o = r1
            r10.f22449p = r3
            java.lang.Object r11 = androidx.room.d0.c(r7, r6, r11, r10)
            if (r11 != r0) goto L59
        L76:
            return r0
        L77:
            r11 = r9
        L78:
            int r4 = r4 + r3
            goto L34
        L7a:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.c0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
