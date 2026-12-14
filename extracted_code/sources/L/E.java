package L;

import androidx.lifecycle.f0;
import i9.C3710e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class E extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f9405j;

    /* renamed from: k, reason: collision with root package name */
    public int f9406k;

    /* renamed from: l, reason: collision with root package name */
    public int f9407l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(f0 f0Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f9405j = i10;
        this.m = f0Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f9405j) {
            case 0:
                return new E((F) this.m, this.f9407l, continuation, 0);
            case 1:
                return new E((com.google.android.gms.auth.api.signin.internal.i) this.m, this.f9407l, continuation, 1);
            case 2:
                return new E((C3710e) this.m, continuation, 2);
            default:
                return new E((H9.l) this.m, continuation, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f9405j) {
            case 0:
                return ((E) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((E) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((E) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
            default:
                return new E((H9.l) this.m, continuation, 3).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x004f -> B:7:0x0050). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a0 -> B:25:0x00a1). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: L.E.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ E(Object obj, int i10, Continuation continuation, int i11) {
        super(2, continuation);
        this.f9405j = i11;
        this.m = obj;
        this.f9407l = i10;
    }
}
