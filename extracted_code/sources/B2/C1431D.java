package b2;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: b2.D, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1431D extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public kotlin.jvm.internal.u f22638j;

    /* renamed from: k, reason: collision with root package name */
    public int f22639k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22640l;
    public final /* synthetic */ kotlin.jvm.internal.u m;
    public final /* synthetic */ C1432E n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f22641o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f22642p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1431D(kotlin.jvm.internal.u uVar, C1432E c1432e, Object obj, boolean z5, Continuation continuation) {
        super(2, continuation);
        this.m = uVar;
        this.n = c1432e;
        this.f22641o = obj;
        this.f22642p = z5;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C1431D c1431d = new C1431D(this.m, this.n, this.f22641o, this.f22642p, continuation);
        c1431d.f22640l = obj;
        return c1431d;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C1431D) create((N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
    
        if (r6.b(r2, r7) == r0) goto L16;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.f22639k
            java.lang.Object r2 = r7.f22641o
            b2.E r3 = r7.n
            kotlin.jvm.internal.u r4 = r7.m
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L2a
            if (r1 == r6) goto L20
            if (r1 != r5) goto L18
            kotlin.ResultKt.a(r8)
            goto L5b
        L18:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L20:
            kotlin.jvm.internal.u r1 = r7.f22638j
            java.lang.Object r6 = r7.f22640l
            b2.N r6 = (b2.N) r6
            kotlin.ResultKt.a(r8)
            goto L45
        L2a:
            kotlin.ResultKt.a(r8)
            java.lang.Object r8 = r7.f22640l
            b2.N r8 = (b2.N) r8
            b2.Q r1 = r3.g()
            r7.f22640l = r8
            r7.f22638j = r4
            r7.f22639k = r6
            java.lang.Object r1 = r1.c(r7)
            if (r1 != r0) goto L42
            goto L5a
        L42:
            r6 = r8
            r8 = r1
            r1 = r4
        L45:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            r1.f50900a = r8
            r8 = 0
            r7.f22640l = r8
            r7.f22638j = r8
            r7.f22639k = r5
            java.lang.Object r8 = r6.b(r2, r7)
            if (r8 != r0) goto L5b
        L5a:
            return r0
        L5b:
            boolean r8 = r7.f22642p
            if (r8 == 0) goto L73
            androidx.room.u r8 = r3.f22650h
            b2.d r0 = new b2.d
            if (r2 == 0) goto L6a
            int r1 = r2.hashCode()
            goto L6b
        L6a:
            r1 = 0
        L6b:
            int r3 = r4.f50900a
            r0.<init>(r1, r3, r2)
            r8.d(r0)
        L73:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1431D.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
