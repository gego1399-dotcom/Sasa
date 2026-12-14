package F;

import M0.C0596o;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: F.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0364w extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public C0596o f4739k;

    /* renamed from: l, reason: collision with root package name */
    public int f4740l;
    public int m;
    public /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.s f4741o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f4742p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f4743q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0364w(kotlin.jvm.internal.s sVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, Continuation continuation) {
        super(2, continuation);
        this.f4741o = sVar;
        this.f4742p = objectRef;
        this.f4743q = objectRef2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C0364w c0364w = new C0364w(this.f4741o, this.f4742p, this.f4743q, continuation);
        c0364w.n = obj;
        return c0364w;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0364w) create((M0.N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x004e, code lost:
    
        if (r8 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009b, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00db A[EDGE_INSN: B:70:0x00db->B:13:0x00db BREAK  A[LOOP:0: B:7:0x00c8->B:10:0x00d8], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00ca  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00b9 -> B:6:0x00bc). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 327
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0364w.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
