package O7;

import Bj.h;
import Cj.i;
import Kj.n;
import gl.InterfaceC3448j;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c extends i implements n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f11175j;

    /* renamed from: k, reason: collision with root package name */
    public int f11176k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ InterfaceC3448j f11177l;
    public /* synthetic */ Object[] m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c(int i10, Continuation continuation, int i11) {
        super(i10, continuation);
        this.f11175j = i11;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f11175j) {
            case 0:
                c cVar = new c(3, (Continuation) obj3, 0);
                cVar.f11177l = (InterfaceC3448j) obj;
                cVar.m = (Object[]) obj2;
                return cVar.invokeSuspend(Unit.INSTANCE);
            default:
                c cVar2 = new c(3, (Continuation) obj3, 1);
                cVar2.f11177l = (InterfaceC3448j) obj;
                cVar2.m = (Object[]) obj2;
                return cVar2.invokeSuspend(Unit.INSTANCE);
        }
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f11175j) {
            case 0:
                Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
                int i10 = this.f11176k;
                if (i10 == 0) {
                    ResultKt.a(obj);
                    InterfaceC3448j interfaceC3448j = this.f11177l;
                    Boolean[] boolArr = (Boolean[]) this.m;
                    int length = boolArr.length;
                    boolean z5 = false;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            z5 = true;
                        } else if (boolArr[i11].booleanValue()) {
                            i11++;
                        }
                    }
                    Boolean valueOf = Boolean.valueOf(z5);
                    this.f11177l = null;
                    this.m = null;
                    this.f11176k = 1;
                    if (interfaceC3448j.emit(valueOf, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
            default:
                Object coroutine_suspended2 = h.getCOROUTINE_SUSPENDED();
                int i12 = this.f11176k;
                if (i12 == 0) {
                    ResultKt.a(obj);
                    InterfaceC3448j interfaceC3448j2 = this.f11177l;
                    Boolean[] boolArr2 = (Boolean[]) this.m;
                    int length2 = boolArr2.length;
                    boolean z6 = false;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= length2) {
                            z6 = true;
                        } else if (boolArr2[i13].booleanValue()) {
                            i13++;
                        }
                    }
                    Boolean valueOf2 = Boolean.valueOf(z6);
                    this.f11177l = null;
                    this.m = null;
                    this.f11176k = 1;
                    if (interfaceC3448j2.emit(valueOf2, this) == coroutine_suspended2) {
                        return coroutine_suspended2;
                    }
                } else {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.a(obj);
                }
                return Unit.INSTANCE;
        }
    }
}
