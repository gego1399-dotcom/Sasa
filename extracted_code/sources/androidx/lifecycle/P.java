package androidx.lifecycle;

import com.google.android.recaptcha.internal.C2565v3;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class P extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f21673j;

    /* renamed from: k, reason: collision with root package name */
    public Ref.ObjectRef f21674k;

    /* renamed from: l, reason: collision with root package name */
    public int f21675l;
    public final /* synthetic */ r m;
    public final /* synthetic */ EnumC1343q n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ dl.G f21676o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C2565v3 f21677p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P(r rVar, EnumC1343q enumC1343q, dl.G g8, C2565v3 c2565v3, Continuation continuation) {
        super(2, continuation);
        this.m = rVar;
        this.n = enumC1343q;
        this.f21676o = g8;
        this.f21677p = c2565v3;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new P(this.m, this.n, this.f21676o, this.f21677p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((P) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r12.f21675l
            r2 = 0
            androidx.lifecycle.r r3 = r12.m
            r4 = 1
            if (r1 == 0) goto L23
            if (r1 != r4) goto L1b
            kotlin.jvm.internal.Ref$ObjectRef r1 = r12.f21674k
            kotlin.jvm.internal.Ref$ObjectRef r4 = r12.f21673j
            kotlin.ResultKt.a(r13)     // Catch: java.lang.Throwable -> L17
            goto L93
        L17:
            r0 = move-exception
            r13 = r0
            goto Lab
        L1b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L23:
            kotlin.ResultKt.a(r13)
            androidx.lifecycle.q r13 = r3.b()
            androidx.lifecycle.q r1 = androidx.lifecycle.EnumC1343q.f21740a
            if (r13 != r1) goto L31
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L31:
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r1 = new kotlin.jvm.internal.Ref$ObjectRef
            r1.<init>()
            androidx.lifecycle.q r13 = r12.n     // Catch: java.lang.Throwable -> La8
            dl.G r7 = r12.f21676o     // Catch: java.lang.Throwable -> La8
            com.google.android.recaptcha.internal.v3 r11 = r12.f21677p     // Catch: java.lang.Throwable -> La8
            r12.f21673j = r6     // Catch: java.lang.Throwable -> La8
            r12.f21674k = r1     // Catch: java.lang.Throwable -> La8
            r12.f21675l = r4     // Catch: java.lang.Throwable -> La8
            dl.n r9 = new dl.n     // Catch: java.lang.Throwable -> La8
            kotlin.coroutines.Continuation r5 = Bj.g.intercepted(r12)     // Catch: java.lang.Throwable -> La8
            r9.<init>(r4, r5)     // Catch: java.lang.Throwable -> La8
            r9.s()     // Catch: java.lang.Throwable -> La8
            androidx.lifecycle.n r4 = androidx.lifecycle.EnumC1342p.Companion     // Catch: java.lang.Throwable -> La8
            r4.getClass()     // Catch: java.lang.Throwable -> La8
            java.lang.String r4 = "state"
            kotlin.jvm.internal.Intrinsics.d(r13, r4)     // Catch: java.lang.Throwable -> La8
            int r4 = r13.ordinal()     // Catch: java.lang.Throwable -> La8
            r5 = 2
            if (r4 == r5) goto L73
            r5 = 3
            if (r4 == r5) goto L70
            r5 = 4
            if (r4 == r5) goto L6c
            r5 = r2
            goto L76
        L6c:
            androidx.lifecycle.p r4 = androidx.lifecycle.EnumC1342p.ON_RESUME     // Catch: java.lang.Throwable -> La8
        L6e:
            r5 = r4
            goto L76
        L70:
            androidx.lifecycle.p r4 = androidx.lifecycle.EnumC1342p.ON_START     // Catch: java.lang.Throwable -> La8
            goto L6e
        L73:
            androidx.lifecycle.p r4 = androidx.lifecycle.EnumC1342p.ON_CREATE     // Catch: java.lang.Throwable -> La8
            goto L6e
        L76:
            androidx.lifecycle.p r8 = androidx.lifecycle.C1340n.a(r13)     // Catch: java.lang.Throwable -> La8
            nl.c r10 = nl.AbstractC4453d.a()     // Catch: java.lang.Throwable -> La8
            androidx.lifecycle.O r4 = new androidx.lifecycle.O     // Catch: java.lang.Throwable -> La8
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La8
            r1.f50892a = r4     // Catch: java.lang.Throwable -> La8
            r3.a(r4)     // Catch: java.lang.Throwable -> La8
            java.lang.Object r13 = r9.r()     // Catch: java.lang.Throwable -> La8
            Bj.h.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> La8
            if (r13 != r0) goto L92
            return r0
        L92:
            r4 = r6
        L93:
            java.lang.Object r13 = r4.f50892a
            dl.p0 r13 = (dl.InterfaceC3061p0) r13
            if (r13 == 0) goto L9c
            r13.b(r2)
        L9c:
            java.lang.Object r13 = r1.f50892a
            androidx.lifecycle.v r13 = (androidx.lifecycle.InterfaceC1347v) r13
            if (r13 == 0) goto La5
            r3.c(r13)
        La5:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        La8:
            r0 = move-exception
            r13 = r0
            r4 = r6
        Lab:
            java.lang.Object r0 = r4.f50892a
            dl.p0 r0 = (dl.InterfaceC3061p0) r0
            if (r0 == 0) goto Lb4
            r0.b(r2)
        Lb4:
            java.lang.Object r0 = r1.f50892a
            androidx.lifecycle.v r0 = (androidx.lifecycle.InterfaceC1347v) r0
            if (r0 == 0) goto Lbd
            r3.c(r0)
        Lbd:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.P.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
