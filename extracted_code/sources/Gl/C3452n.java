package gl;

import hl.AbstractC3613c;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3452n extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f45638j;

    /* renamed from: k, reason: collision with root package name */
    public int f45639k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f45640l;
    public final /* synthetic */ Ref.ObjectRef m;
    public final /* synthetic */ InterfaceC3448j n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3452n(InterfaceC3448j interfaceC3448j, Continuation continuation, Ref.ObjectRef objectRef) {
        super(2, continuation);
        this.m = objectRef;
        this.n = interfaceC3448j;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3452n c3452n = new C3452n(this.n, continuation, this.m);
        c3452n.f45640l = obj;
        return c3452n;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3452n) create(new fl.p(((fl.p) obj).f44841a), (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f45639k;
        if (i10 == 0) {
            ResultKt.a(obj);
            Object obj2 = ((fl.p) this.f45640l).f44841a;
            boolean z5 = obj2 instanceof fl.o;
            objectRef = this.m;
            if (!z5) {
                objectRef.f50892a = obj2;
            }
            if (z5) {
                fl.n nVar = obj2 instanceof fl.n ? (fl.n) obj2 : null;
                Throwable th2 = nVar != null ? nVar.f44839a : null;
                if (th2 != null) {
                    throw th2;
                }
                Object obj3 = objectRef.f50892a;
                if (obj3 != null) {
                    Object obj4 = obj3 != AbstractC3613c.f46441b ? obj3 : null;
                    this.f45640l = obj2;
                    this.f45638j = objectRef;
                    this.f45639k = 1;
                    if (this.n.emit(obj4, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    objectRef2 = objectRef;
                }
                objectRef.f50892a = AbstractC3613c.f46443d;
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        objectRef2 = this.f45638j;
        ResultKt.a(obj);
        objectRef = objectRef2;
        objectRef.f50892a = AbstractC3613c.f46443d;
        return Unit.INSTANCE;
    }
}
