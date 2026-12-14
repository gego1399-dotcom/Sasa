package wi;

import Kj.p;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import vi.C5065b;

/* renamed from: wi.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5118e extends Cj.i implements p {

    /* renamed from: j, reason: collision with root package name */
    public int f57060j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Bi.c f57061k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f57062l;
    public final /* synthetic */ List m;
    public final /* synthetic */ Set n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C5065b f57063o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5118e(List list, Set set, Continuation continuation, C5065b c5065b) {
        super(5, continuation);
        this.m = list;
        this.n = set;
        this.f57063o = c5065b;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f57060j;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.a(obj);
            return obj;
        }
        ResultKt.a(obj);
        Bi.c cVar = this.f57061k;
        Object obj2 = this.f57062l;
        this.f57061k = null;
        this.f57060j = 1;
        Object a2 = i.a(this.m, this.n, this.f57063o, cVar, obj2, this);
        return a2 == coroutine_suspended ? coroutine_suspended : a2;
    }

    @Override // Kj.p
    public final Object k(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Set set = this.n;
        C5065b c5065b = this.f57063o;
        C5118e c5118e = new C5118e(this.m, set, (Continuation) obj5, c5065b);
        c5118e.f57061k = (Bi.c) obj2;
        c5118e.f57062l = obj3;
        return c5118e.invokeSuspend(Unit.INSTANCE);
    }
}
