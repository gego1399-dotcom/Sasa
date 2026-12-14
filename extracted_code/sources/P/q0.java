package P;

import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class q0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f11932j;

    /* renamed from: k, reason: collision with root package name */
    public int f11933k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f11934l;
    public Object m;
    public final /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f11935o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q0(Object obj, boolean z5, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f11932j = i10;
        this.n = obj;
        this.f11934l = z5;
        this.f11935o = obj2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f11932j) {
            case 0:
                return new q0((InterfaceC3475b0) this.n, this.f11934l, (G.j) this.f11935o, continuation, 0);
            default:
                q0 q0Var = new q0((androidx.room.H) this.n, this.f11934l, (String[]) this.f11935o, continuation, 1);
                q0Var.m = obj;
                return q0Var;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f11932j) {
            case 0:
                return ((q0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((q0) create((androidx.room.S) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P.q0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
