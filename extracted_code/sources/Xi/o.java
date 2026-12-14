package xi;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import pi.C4595f;

/* loaded from: classes4.dex */
public final class o extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public int f57614j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f57615k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f57616l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ EnumC5214e n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(boolean z5, EnumC5214e enumC5214e, Continuation continuation) {
        super(3, continuation);
        this.m = z5;
        this.n = enumC5214e;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        o oVar = new o(this.m, this.n, (Continuation) obj3);
        oVar.f57615k = (C) obj;
        oVar.f57616l = (C4595f) obj2;
        return oVar.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [pi.f] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        C5213d c5213d;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        ?? r12 = this.f57614j;
        EnumC5214e enumC5214e = this.n;
        try {
        } catch (Throwable th2) {
            th = th2;
            StringBuilder sb2 = new StringBuilder();
            C5213d c5213d2 = (C5213d) r12.getAttributes().c(w.f57646a);
            w.i(enumC5214e, sb2, r12.c(), th);
            String sb3 = sb2.toString();
            Intrinsics.c(sb3, "toString(...)");
            this.f57615k = th;
            this.f57616l = c5213d2;
            this.f57614j = 2;
            if (c5213d2.e(sb3, this) != coroutine_suspended) {
                c5213d = c5213d2;
            }
        }
        if (r12 == 0) {
            ResultKt.a(obj);
            C c2 = (C) this.f57615k;
            C4595f c4595f = (C4595f) this.f57616l;
            if (this.m) {
                return Unit.INSTANCE;
            }
            if (enumC5214e == EnumC5214e.f57579h || c4595f.getAttributes().b(w.f57647b)) {
                return Unit.INSTANCE;
            }
            this.f57615k = c4595f;
            this.f57614j = 1;
            obj = c2.f57550a.c(this);
            r12 = c4595f;
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (r12 != 1) {
                if (r12 != 2) {
                    if (r12 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th3 = (Throwable) this.f57615k;
                    ResultKt.a(obj);
                    throw th3;
                }
                c5213d = (C5213d) this.f57616l;
                Throwable th4 = (Throwable) this.f57615k;
                ResultKt.a(obj);
                th = th4;
                this.f57615k = th;
                this.f57616l = null;
                this.f57614j = 3;
                if (c5213d.b(this) != coroutine_suspended) {
                    throw th;
                }
                return coroutine_suspended;
            }
            C4595f c4595f2 = (C4595f) this.f57615k;
            ResultKt.a(obj);
            r12 = c4595f2;
        }
        return Unit.INSTANCE;
    }
}
