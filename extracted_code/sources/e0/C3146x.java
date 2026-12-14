package e0;

import B.C0128c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: e0.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3146x extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f43797j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0128c f43798k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ float f43799l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ C3148y n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ G.i f43800o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3146x(C0128c c0128c, float f6, boolean z5, C3148y c3148y, G.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f43798k = c0128c;
        this.f43799l = f6;
        this.m = z5;
        this.n = c3148y;
        this.f43800o = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C3146x(this.f43798k, this.f43799l, this.m, this.n, this.f43800o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3146x) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r10.e(r1, r9) == r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00e7, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00e5, code lost:
    
        if (r10 == r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b9, code lost:
    
        if ((r1 instanceof G.d) != false) goto L44;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.C3146x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
