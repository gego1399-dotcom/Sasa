package hl;

import dl.G;
import gl.InterfaceC3447i;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class q extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public fl.m f46468j;

    /* renamed from: k, reason: collision with root package name */
    public byte[] f46469k;

    /* renamed from: l, reason: collision with root package name */
    public int f46470l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f46471o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3447i[] f46472p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Function0 f46473q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Cj.i f46474r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3448j f46475s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q(Kj.n nVar, InterfaceC3448j interfaceC3448j, Continuation continuation, Function0 function0, InterfaceC3447i[] interfaceC3447iArr) {
        super(2, continuation);
        this.f46472p = interfaceC3447iArr;
        this.f46473q = function0;
        this.f46474r = (Cj.i) nVar;
        this.f46475s = interfaceC3448j;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [Cj.i, Kj.n] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        q qVar = new q(this.f46474r, this.f46475s, continuation, this.f46473q, this.f46472p);
        qVar.f46471o = obj;
        return qVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((q) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0099, code lost:
    
        if (r12 == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e6, code lost:
    
        if (r14.invoke(r13, r9, r19) == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00fe, code lost:
    
        if (r14.invoke(r13, r12, r19) == r2) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0087, code lost:
    
        if (r8 != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0100, code lost:
    
        return r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00a7 A[LOOP_START, PHI: r8 r12
      0x00a7: PHI (r8v3 int) = (r8v2 int), (r8v4 int) binds: [B:13:0x00a2, B:31:?] A[DONT_GENERATE, DONT_INLINE]
      0x00a7: PHI (r12v4 kotlin.collections.v) = (r12v3 kotlin.collections.v), (r12v10 kotlin.collections.v) binds: [B:13:0x00a2, B:31:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r14v4, types: [Cj.i, Kj.n] */
    /* JADX WARN: Type inference failed for: r3v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00e6 -> B:10:0x0087). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00fe -> B:10:0x0087). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hl.q.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
