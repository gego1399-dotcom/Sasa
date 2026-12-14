package androidx.room;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class F extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public String[] f22370j;

    /* renamed from: k, reason: collision with root package name */
    public int f22371k;

    /* renamed from: l, reason: collision with root package name */
    public int f22372l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ boolean f22373o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String[] f22374p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(boolean z5, String[] strArr, Continuation continuation) {
        super(2, continuation);
        this.f22373o = z5;
        this.f22374p = strArr;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        F f6 = new F(this.f22373o, this.f22374p, continuation);
        f6.n = obj;
        return f6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((F) create((P) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0069, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0042, code lost:
    
        if (androidx.room.I.W0(r1, "PRAGMA defer_foreign_keys = TRUE", r9) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0067, code lost:
    
        if (androidx.room.I.W0(r6, r10, r9) == r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0067 -> B:6:0x006a). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r9.m
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2c
            if (r1 == r3) goto L24
            if (r1 != r2) goto L1c
            int r1 = r9.f22372l
            int r4 = r9.f22371k
            java.lang.String[] r5 = r9.f22370j
            java.lang.Object r6 = r9.n
            androidx.room.P r6 = (androidx.room.P) r6
            kotlin.ResultKt.a(r10)
            goto L6a
        L1c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L24:
            java.lang.Object r1 = r9.n
            androidx.room.P r1 = (androidx.room.P) r1
            kotlin.ResultKt.a(r10)
            goto L45
        L2c:
            kotlin.ResultKt.a(r10)
            java.lang.Object r10 = r9.n
            r1 = r10
            androidx.room.P r1 = (androidx.room.P) r1
            boolean r10 = r9.f22373o
            if (r10 == 0) goto L45
            r9.n = r1
            r9.m = r3
            java.lang.String r10 = "PRAGMA defer_foreign_keys = TRUE"
            java.lang.Object r10 = androidx.room.I.W0(r1, r10, r9)
            if (r10 != r0) goto L45
            goto L69
        L45:
            java.lang.String[] r10 = r9.f22374p
            int r4 = r10.length
            r5 = 0
            r6 = r1
            r1 = r4
            r4 = r5
            r5 = r10
        L4d:
            if (r4 >= r1) goto L6c
            r10 = r5[r4]
            java.lang.String r7 = "DELETE FROM `"
            r8 = 96
            java.lang.String r10 = Rh.C.i(r8, r7, r10)
            r9.n = r6
            r9.f22370j = r5
            r9.f22371k = r4
            r9.f22372l = r1
            r9.m = r2
            java.lang.Object r10 = androidx.room.I.W0(r6, r10, r9)
            if (r10 != r0) goto L6a
        L69:
            return r0
        L6a:
            int r4 = r4 + r3
            goto L4d
        L6c:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.F.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
