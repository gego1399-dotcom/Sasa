package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: F.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0328d0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public kotlin.jvm.internal.s f4643j;

    /* renamed from: k, reason: collision with root package name */
    public kotlin.jvm.internal.s f4644k;

    /* renamed from: l, reason: collision with root package name */
    public int f4645l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.t f4646o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f4647p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f4648q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ float f4649r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C0336h0 f4650s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ float f4651t;
    public final /* synthetic */ F0 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0328d0(kotlin.jvm.internal.t tVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, float f6, C0336h0 c0336h0, float f10, F0 f02, Continuation continuation) {
        super(2, continuation);
        this.f4646o = tVar;
        this.f4647p = objectRef;
        this.f4648q = objectRef2;
        this.f4649r = f6;
        this.f4650s = c0336h0;
        this.f4651t = f10;
        this.u = f02;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C0328d0 c0328d0 = new C0328d0(this.f4646o, this.f4647p, this.f4648q, this.f4649r, this.f4650s, this.f4651t, this.u, continuation);
        c0328d0.n = obj;
        return c0328d0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0328d0) create((D0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01cf  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x018a -> B:7:0x018b). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0328d0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
