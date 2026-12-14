package f;

import Bj.h;
import Cj.i;
import Kj.n;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.s;
import ui.AbstractC4960c;

/* renamed from: f.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3226b extends i implements n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f44251j = 1;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f44252k;

    public /* synthetic */ C3226b(int i10, Continuation continuation) {
        super(i10, continuation);
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f44251j) {
            case 0:
                return new C3226b((s) this.f44252k, (Continuation) obj3).invokeSuspend(Unit.INSTANCE);
            default:
                C3226b c3226b = new C3226b(3, (Continuation) obj3);
                c3226b.f44252k = (Bi.c) obj;
                c3226b.invokeSuspend(Unit.INSTANCE);
                return null;
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        int i10 = this.f44251j;
        h.getCOROUTINE_SUSPENDED();
        switch (i10) {
            case 0:
                ResultKt.a(obj);
                ((s) this.f44252k).f50898a = true;
                return Unit.INSTANCE;
            default:
                ResultKt.a(obj);
                if (((Bi.c) this.f44252k).f2042f.e(AbstractC4960c.f55892a) == null) {
                    return null;
                }
                throw new ClassCastException();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3226b(s sVar, Continuation continuation) {
        super(3, continuation);
        this.f44252k = sVar;
    }
}
