package ui;

import Fi.C0382g;
import io.ktor.utils.io.InterfaceC3796t;
import java.nio.charset.Charset;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import pi.C4595f;
import pl.InterfaceC4609i;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public final class x extends Cj.i implements Kj.p {

    /* renamed from: j, reason: collision with root package name */
    public int f55943j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Ci.c f55944k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ InterfaceC3796t f55945l;
    public /* synthetic */ Qi.a m;
    public final /* synthetic */ Charset n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Charset charset, Continuation continuation) {
        super(5, continuation);
        this.n = charset;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ci.c cVar;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f55943j;
        if (i10 == 0) {
            ResultKt.a(obj);
            Ci.c cVar2 = this.f55944k;
            InterfaceC3796t interfaceC3796t = this.f55945l;
            if (!Intrinsics.areEqual(this.m.f12948a, kotlin.jvm.internal.w.f50902a.b(String.class))) {
                return null;
            }
            this.f55944k = cVar2;
            this.f55945l = null;
            this.f55943j = 1;
            Object m = io.ktor.utils.io.J.m(interfaceC3796t, this);
            if (m == coroutine_suspended) {
                return coroutine_suspended;
            }
            cVar = cVar2;
            obj = m;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cVar = this.f55944k;
            ResultKt.a(obj);
        }
        InterfaceC4609i interfaceC4609i = (InterfaceC4609i) obj;
        C4595f b7 = cVar.b();
        Am.b bVar = z.f55947a;
        C0382g p10 = jc.g.p(b7.d());
        Charset j10 = p10 != null ? im.c.j(p10) : null;
        if (j10 == null) {
            j10 = this.n;
        }
        z.f55947a.r("Reading response body for " + b7.c().getUrl() + " as String with charset " + j10);
        return AbstractC5192a.K(interfaceC4609i, j10, 2);
    }

    @Override // Kj.p
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        x xVar = new x(this.n, (Continuation) obj5);
        xVar.f55944k = (Ci.c) obj2;
        xVar.f55945l = (InterfaceC3796t) obj3;
        xVar.m = (Qi.a) obj4;
        return xVar.invokeSuspend(Unit.INSTANCE);
    }
}
