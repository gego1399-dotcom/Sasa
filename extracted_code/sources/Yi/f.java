package yi;

import Cj.i;
import Kj.n;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oi.C4526b;
import vi.C5065b;

/* loaded from: classes4.dex */
public final class f extends i implements n {

    /* renamed from: j, reason: collision with root package name */
    public Ci.c f58541j;

    /* renamed from: k, reason: collision with root package name */
    public C4526b f58542k;

    /* renamed from: l, reason: collision with root package name */
    public int f58543l;
    public /* synthetic */ C5349a m;
    public /* synthetic */ Ci.c n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Function1 f58544o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C5065b f58545p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Function2 f58546q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(Function1 function1, C5065b c5065b, Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.f58544o = function1;
        this.f58545p = c5065b;
        this.f58546q = function2;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        C5065b c5065b = this.f58545p;
        Function2 function2 = this.f58546q;
        f fVar = new f(this.f58544o, c5065b, function2, (Continuation) obj3);
        fVar.m = (C5349a) obj;
        fVar.n = (Ci.c) obj2;
        return fVar.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0131, code lost:
    
        if (r10.f58533a.d(r6, r17) != r1) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b7, code lost:
    
        if (r3.f58533a.d(r2, r17) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00aa  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yi.f.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
