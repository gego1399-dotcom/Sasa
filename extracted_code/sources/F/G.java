package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class G extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f4527j;

    /* renamed from: k, reason: collision with root package name */
    public int f4528k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f4529l;
    public final /* synthetic */ Ref.ObjectRef m;
    public final /* synthetic */ I n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G(Ref.ObjectRef objectRef, I i10, Continuation continuation) {
        super(2, continuation);
        this.m = objectRef;
        this.n = i10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        G g8 = new G(this.m, this.n, continuation);
        g8.f4529l = obj;
        return g8;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((G) create((Function1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0043 -> B:6:0x0055). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004f -> B:5:0x0052). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f4528k
            r2 = 1
            if (r1 == 0) goto L1d
            if (r1 != r2) goto L15
            kotlin.jvm.internal.Ref$ObjectRef r1 = r6.f4527j
            java.lang.Object r3 = r6.f4529l
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            kotlin.ResultKt.a(r7)
            goto L52
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            kotlin.ResultKt.a(r7)
            java.lang.Object r7 = r6.f4529l
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            r3 = r7
        L25:
            kotlin.jvm.internal.Ref$ObjectRef r1 = r6.m
            java.lang.Object r7 = r1.f50892a
            boolean r4 = r7 instanceof F.r
            if (r4 != 0) goto L58
            boolean r4 = r7 instanceof F.C0349o
            if (r4 != 0) goto L58
            boolean r4 = r7 instanceof F.C0351p
            r5 = 0
            if (r4 == 0) goto L39
            F.p r7 = (F.C0351p) r7
            goto L3a
        L39:
            r7 = r5
        L3a:
            if (r7 == 0) goto L3f
            r3.invoke(r7)
        L3f:
            F.I r7 = r6.n
            fl.i r7 = r7.u
            if (r7 == 0) goto L55
            r6.f4529l = r3
            r6.f4527j = r1
            r6.f4528k = r2
            java.lang.Object r7 = r7.s(r6)
            if (r7 != r0) goto L52
            return r0
        L52:
            r5 = r7
            F.s r5 = (F.AbstractC0356s) r5
        L55:
            r1.f50892a = r5
            goto L25
        L58:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: F.G.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
