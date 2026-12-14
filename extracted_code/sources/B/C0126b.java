package B;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* renamed from: B.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0126b extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public C0150n f1121j;

    /* renamed from: k, reason: collision with root package name */
    public kotlin.jvm.internal.s f1122k;

    /* renamed from: l, reason: collision with root package name */
    public int f1123l;
    public final /* synthetic */ C0128c m;
    public final /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C0170x0 f1124o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ long f1125p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0126b(C0128c c0128c, Object obj, C0170x0 c0170x0, long j10, Continuation continuation) {
        super(1, continuation);
        this.m = c0128c;
        this.n = obj;
        this.f1124o = c0170x0;
        this.f1125p = j10;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C0126b(this.m, this.n, this.f1124o, this.f1125p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C0126b) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C0150n c0150n;
        kotlin.jvm.internal.s sVar;
        C0170x0 c0170x0 = this.f1124o;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f1123l;
        C0128c c0128c = this.m;
        try {
            if (i10 == 0) {
                ResultKt.a(obj);
                c0128c.f1134c.f1236c = (AbstractC0159s) c0128c.f1132a.f1066a.invoke(this.n);
                ((h0.H0) c0128c.f1136e).setValue(c0170x0.f1310c);
                ((h0.H0) c0128c.f1135d).setValue(Boolean.TRUE);
                C0150n c0150n2 = c0128c.f1134c;
                C0150n c0150n3 = new C0150n(c0150n2.f1234a, ((h0.H0) c0150n2.f1235b).getValue(), AbstractC0130d.e(c0150n2.f1236c), c0150n2.f1237d, Long.MIN_VALUE, c0150n2.f1239f);
                kotlin.jvm.internal.s sVar2 = new kotlin.jvm.internal.s();
                long j10 = this.f1125p;
                C0124a c0124a = new C0124a(c0128c, c0150n3, sVar2, 0);
                this.f1121j = c0150n3;
                this.f1122k = sVar2;
                this.f1123l = 1;
                if (AbstractC0168w0.b(c0150n3, c0170x0, j10, c0124a, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                c0150n = c0150n3;
                sVar = sVar2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sVar = this.f1122k;
                c0150n = this.f1121j;
                ResultKt.a(obj);
            }
            EnumC0142j enumC0142j = sVar.f50898a ? EnumC0142j.f1197a : EnumC0142j.f1198b;
            C0128c.b(c0128c);
            return new C0144k(c0150n, enumC0142j);
        } catch (CancellationException e10) {
            C0128c.b(c0128c);
            throw e10;
        }
    }
}
