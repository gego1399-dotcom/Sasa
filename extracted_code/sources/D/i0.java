package D;

import Vl.InterfaceC1021l;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class i0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2936j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f2937k;

    /* renamed from: l, reason: collision with root package name */
    public Object f2938l;
    public Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f2939o;

    /* renamed from: p, reason: collision with root package name */
    public Object f2940p;

    /* renamed from: q, reason: collision with root package name */
    public Object f2941q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f2942r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ Object f2943s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Object f2944t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public i0(f0 f0Var, j0 j0Var, Function2 function2, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f2943s = f0Var;
        this.f2942r = j0Var;
        this.f2944t = (Cj.i) function2;
        this.f2940p = obj;
    }

    /* JADX WARN: Type inference failed for: r7v1, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f2936j) {
            case 0:
                i0 i0Var = new i0((f0) this.f2943s, (j0) this.f2942r, (Cj.i) this.f2944t, this.f2940p, continuation);
                i0Var.f2939o = obj;
                return i0Var;
            default:
                i0 i0Var2 = new i0((InterfaceC1021l) this.f2942r, (Aj.k) this.f2943s, (Bi.d) this.f2944t, continuation);
                i0Var2.f2938l = obj;
                return i0Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2936j) {
            case 0:
                return ((i0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((i0) create((io.ktor.utils.io.W) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0086 A[Catch: all -> 0x0041, TryCatch #1 {all -> 0x0041, blocks: (B:9:0x0038, B:11:0x0080, B:13:0x0086, B:15:0x008c, B:17:0x0090, B:23:0x00b5, B:27:0x00d1, B:42:0x0065, B:44:0x0077), top: B:4:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, nl.a] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00ce -> B:10:0x003b). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.i0.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(InterfaceC1021l interfaceC1021l, Aj.k kVar, Bi.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f2942r = interfaceC1021l;
        this.f2943s = kVar;
        this.f2944t = dVar;
    }
}
