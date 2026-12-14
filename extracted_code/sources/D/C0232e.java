package D;

import F.C0344l0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: D.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0232e extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public boolean f2898j;

    /* renamed from: k, reason: collision with root package name */
    public int f2899k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f2900l;
    public final /* synthetic */ C0344l0 m;
    public final /* synthetic */ long n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ G.j f2901o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ AbstractC0236i f2902p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0232e(C0344l0 c0344l0, long j10, G.j jVar, AbstractC0236i abstractC0236i, Continuation continuation) {
        super(2, continuation);
        this.m = c0344l0;
        this.n = j10;
        this.f2901o = jVar;
        this.f2902p = abstractC0236i;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C0232e c0232e = new C0232e(this.m, this.n, this.f2901o, this.f2902p, continuation);
        c0232e.f2900l = obj;
        return c0232e;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0232e) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ae, code lost:
    
        if (r15.a(r2, r17) != r1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cb, code lost:
    
        if (r15.a(r3, r17) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        if (r3 == r1) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008e  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.C0232e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
