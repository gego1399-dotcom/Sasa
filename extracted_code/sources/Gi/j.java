package Gi;

import dl.InterfaceC3065s;
import fl.w;
import io.ktor.utils.io.C3790m;
import io.ktor.utils.io.InterfaceC3796t;
import io.ktor.utils.io.S;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import ql.C4673a;

/* loaded from: classes4.dex */
public final class j extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public S f5760j;

    /* renamed from: k, reason: collision with root package name */
    public C4673a f5761k;

    /* renamed from: l, reason: collision with root package name */
    public C3790m f5762l;
    public InterfaceC3065s m;
    public d n;

    /* renamed from: o, reason: collision with root package name */
    public long f5763o;

    /* renamed from: p, reason: collision with root package name */
    public int f5764p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f5765q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3796t f5766r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ C4673a f5767s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ Long f5768t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(InterfaceC3796t interfaceC3796t, C4673a c4673a, Long l10, Continuation continuation) {
        super(2, continuation);
        this.f5766r = interfaceC3796t;
        this.f5767s = c4673a;
        this.f5768t = l10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        j jVar = new j(this.f5766r, this.f5767s, this.f5768t, continuation);
        jVar.f5765q = obj;
        return jVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((j) create((w) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x033a, code lost:
    
        if (((fl.v) r0).f44847d.t(r1, r20) == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0174, code lost:
    
        if (((fl.v) r5).f44847d.t(r12, r20) == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0305, code lost:
    
        if (((fl.v) r0).f44847d.t(r2, r20) == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x02e8, code lost:
    
        if (r1 == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x031c, code lost:
    
        if (r1 == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x02bd, code lost:
    
        if (io.ktor.utils.io.J.p(r2, r4, r20) != r7) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0194, code lost:
    
        if (r12 == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01b1, code lost:
    
        if (io.ktor.utils.io.J.p(r4, r12, r20) == r7) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01c4, code lost:
    
        if (r12 == r7) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x022c A[Catch: all -> 0x0269, TRY_LEAVE, TryCatch #3 {all -> 0x0269, blocks: (B:66:0x0223, B:68:0x022c), top: B:65:0x0223 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ab  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x01ce -> B:42:0x0178). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0250 -> B:39:0x025a). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Gi.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
