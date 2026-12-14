package androidx.room;

import android.database.SQLException;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class Y extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f22407j;

    /* renamed from: k, reason: collision with root package name */
    public int f22408k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f22409l;
    public final /* synthetic */ d0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Y(d0 d0Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f22407j = i10;
        this.m = d0Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f22407j) {
            case 0:
                Y y6 = new Y(this.m, continuation, 0);
                y6.f22409l = obj;
                return y6;
            default:
                Y y10 = new Y(this.m, continuation, 1);
                y10.f22409l = obj;
                return y10;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f22407j) {
            case 0:
                return ((Y) create((P) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((Y) create((S) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        S s6;
        switch (this.f22407j) {
            case 0:
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f22408k;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                    return obj;
                }
                ResultKt.a(obj);
                P p10 = (P) this.f22409l;
                this.f22408k = 1;
                Object a2 = d0.a(this.m, p10, this);
                return a2 == coroutine_suspended ? coroutine_suspended : a2;
            default:
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f22408k;
                try {
                    if (i11 == 0) {
                        ResultKt.a(obj);
                        s6 = (S) this.f22409l;
                        this.f22409l = s6;
                        this.f22408k = 1;
                        obj = s6.a(this);
                        if (obj == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                    } else {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.a(obj);
                            return (Set) obj;
                        }
                        s6 = (S) this.f22409l;
                        ResultKt.a(obj);
                    }
                    if (!((Boolean) obj).booleanValue()) {
                        Q q5 = Q.f22389b;
                        Y y6 = new Y(this.m, null, 0);
                        this.f22409l = null;
                        this.f22408k = 2;
                        obj = s6.d(q5, y6, this);
                        if (obj == coroutine_suspended2) {
                            return coroutine_suspended2;
                        }
                        return (Set) obj;
                    }
                } catch (SQLException unused) {
                }
                return kotlin.collections.u.f50854a;
        }
    }
}
