package F;

import B.C0124a;
import com.checkout.components.interfaces.api.PaymentMethodComponent;
import com.checkout.components.interfaces.api.TokenizableComponent;
import io.ktor.utils.io.C3790m;
import io.ktor.utils.io.InterfaceC3796t;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class C extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4487j;

    /* renamed from: k, reason: collision with root package name */
    public Object f4488k;

    /* renamed from: l, reason: collision with root package name */
    public int f4489l;
    public Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f4490o;

    /* renamed from: p, reason: collision with root package name */
    public Object f4491p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f4492q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f4493r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f4494s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C(Ve.a aVar, Object obj, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f4487j = 3;
        this.f4492q = aVar;
        this.f4493r = obj;
        this.f4494s = (Cj.i) function1;
    }

    /* JADX WARN: Type inference failed for: r3v7, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f4487j) {
            case 0:
                C c2 = new C((M0.A) this.m, (I) this.n, (A) this.f4490o, (C0124a) this.f4491p, (B) this.f4492q, (B) this.f4493r, (D9.i) this.f4494s, continuation, 0);
                c2.f4488k = obj;
                return c2;
            case 1:
                return new C((InterfaceC3796t) this.f4492q, (io.ktor.utils.io.G) this.f4493r, (C3790m) this.f4494s, continuation);
            case 2:
                return new C((TokenizableComponent) this.m, (W7.z) this.n, (G8.o) this.f4490o, (PaymentMethodComponent) this.f4491p, (String) this.f4492q, (String) this.f4493r, (String) this.f4494s, continuation, 2);
            default:
                C c4 = new C((Ve.a) this.f4492q, this.f4493r, (Function1) this.f4494s, continuation);
                c4.f4491p = obj;
                return c4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f4487j) {
        }
        return ((C) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:104|(2:106|107)|108|109|110|111|(1:118)(9:113|114|(1:116)|96|97|98|(2:100|102)|143|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x025f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0260, code lost:
    
        r12 = r6;
        r13 = r7;
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0081, code lost:
    
        if (r11 != false) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0201 A[Catch: all -> 0x01f5, TryCatch #3 {all -> 0x01f5, blocks: (B:97:0x026e, B:98:0x01fb, B:100:0x0201, B:102:0x020a, B:104:0x0210, B:108:0x0226, B:130:0x0276, B:131:0x0279, B:143:0x027a, B:148:0x029f, B:154:0x01ef, B:96:0x026c, B:109:0x0229, B:123:0x0263, B:127:0x0274), top: B:153:0x01ef, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x029f A[Catch: all -> 0x01f5, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01f5, blocks: (B:97:0x026e, B:98:0x01fb, B:100:0x0201, B:102:0x020a, B:104:0x0210, B:108:0x0226, B:130:0x0276, B:131:0x0279, B:143:0x027a, B:148:0x029f, B:154:0x01ef, B:96:0x026c, B:109:0x0229, B:123:0x0263, B:127:0x0274), top: B:153:0x01ef, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r3v1, types: [dl.G, int] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2, types: [io.ktor.utils.io.t] */
    /* JADX WARN: Type inference failed for: r9v27, types: [dl.M] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:102:0x025b -> B:84:0x026c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0263 -> B:84:0x026c). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 906
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(InterfaceC3796t interfaceC3796t, io.ktor.utils.io.G g8, C3790m c3790m, Continuation continuation) {
        super(2, continuation);
        this.f4487j = 1;
        this.f4492q = interfaceC3796t;
        this.f4493r = g8;
        this.f4494s = c3790m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Continuation continuation, int i10) {
        super(2, continuation);
        this.f4487j = i10;
        this.m = obj;
        this.n = obj2;
        this.f4490o = obj3;
        this.f4491p = obj4;
        this.f4492q = obj5;
        this.f4493r = obj6;
        this.f4494s = obj7;
    }
}
