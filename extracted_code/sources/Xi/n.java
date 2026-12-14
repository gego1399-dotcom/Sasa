package xi;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class n extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public StringBuilder f57609j;

    /* renamed from: k, reason: collision with root package name */
    public int f57610k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f57611l;
    public /* synthetic */ Object m;
    public final /* synthetic */ boolean n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ EnumC5214e f57612o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ List f57613p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(boolean z5, EnumC5214e enumC5214e, List list, Continuation continuation) {
        super(3, continuation);
        this.n = z5;
        this.f57612o = enumC5214e;
        this.f57613p = list;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        EnumC5214e enumC5214e = this.f57612o;
        List list = this.f57613p;
        n nVar = new n(this.n, enumC5214e, list, (Continuation) obj3);
        nVar.f57611l = (F) obj;
        nVar.m = (Ci.c) obj2;
        return nVar.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0141, code lost:
    
        if (r2.b(r11) != r0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0144, code lost:
    
        r0 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00f0, code lost:
    
        if (r1.b(r11) == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ca, code lost:
    
        if (r1.b(r11) == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00e3, code lost:
    
        if (q1.w.j(r1, r7, r11) == r0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0154, code lost:
    
        if (r6.b(r11) == r0) goto L73;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ce  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xi.n.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
