package P4;

import com.adjust.sdk.Constants;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: P4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0694m extends Cj.i implements Kj.o {

    /* renamed from: j, reason: collision with root package name */
    public int f12303j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Throwable f12304k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ long f12305l;

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        long longValue = ((Number) obj3).longValue();
        C0694m c0694m = new C0694m(4, (Continuation) obj4);
        c0694m.f12304k = (Throwable) obj2;
        c0694m.f12305l = longValue;
        return c0694m.invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f12303j;
        if (i10 == 0) {
            ResultKt.a(obj);
            Throwable th2 = this.f12304k;
            long j10 = this.f12305l;
            O4.y.c().b(o.f12308a, "Cannot check for unfinished work", th2);
            long min = Math.min(j10 * Constants.CONNECTION_TIMEOUT_VERIFY, o.f12309b);
            this.f12303j = 1;
            if (dl.J.l(min, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
        }
        return Boolean.TRUE;
    }
}
