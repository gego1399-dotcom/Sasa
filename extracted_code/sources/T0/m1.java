package T0;

import a5.C1127c;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import coil.memory.MemoryCache$Key;
import com.google.android.recaptcha.internal.C2501o1;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2554u1;
import com.google.android.recaptcha.internal.N1;
import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes3.dex */
public final class m1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f15407j;

    /* renamed from: k, reason: collision with root package name */
    public int f15408k;

    /* renamed from: l, reason: collision with root package name */
    public Object f15409l;
    public Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f15410o;

    /* renamed from: p, reason: collision with root package name */
    public Object f15411p;

    /* renamed from: q, reason: collision with root package name */
    public /* synthetic */ Object f15412q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ Object f15413r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public m1(D.f0 f0Var, f0.u uVar, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f15407j = 4;
        this.f15411p = f0Var;
        this.f15412q = uVar;
        this.f15413r = (Cj.i) function1;
    }

    /* JADX WARN: Type inference failed for: r4v9, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f15407j) {
            case 0:
                m1 m1Var = new m1((ContentResolver) this.n, (Uri) this.f15410o, (n1) this.f15411p, (fl.i) this.f15412q, (Context) this.f15413r, continuation, 0);
                m1Var.f15409l = obj;
                return m1Var;
            case 1:
                m1 m1Var2 = new m1((N1) this.n, (B9.q) this.f15410o, (C2501o1) this.f15411p, (String) this.f15412q, (C2554u1) this.f15413r, continuation, 1);
                m1Var2.f15409l = obj;
                return m1Var2;
            case 2:
                return new m1((e5.g) this.m, (Ref.ObjectRef) this.n, (Ref.ObjectRef) this.f15410o, (j5.j) this.f15411p, this.f15409l, (Ref.ObjectRef) this.f15412q, (C1127c) this.f15413r, continuation);
            case 3:
                return new m1((e5.g) this.m, (j5.j) this.n, this.f15409l, (j5.n) this.f15410o, (C1127c) this.f15411p, (MemoryCache$Key) this.f15412q, (e5.i) this.f15413r, continuation);
            case 4:
                m1 m1Var3 = new m1((D.f0) this.f15411p, (f0.u) this.f15412q, (Cj.i) this.f15413r, continuation);
                m1Var3.f15410o = obj;
                return m1Var3;
            default:
                m1 m1Var4 = new m1((Function0) this.f15413r, continuation);
                m1Var4.f15412q = obj;
                return m1Var4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f15407j) {
            case 0:
                return ((m1) create((InterfaceC3448j) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((m1) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((m1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((m1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((m1) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((m1) create((InterfaceC3448j) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x01b7, code lost:
    
        r9 = r23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x010c A[Catch: all -> 0x0038, TryCatch #9 {all -> 0x0038, blocks: (B:10:0x0033, B:12:0x00ee, B:17:0x0107, B:19:0x010c, B:22:0x0117, B:24:0x012c, B:26:0x0136, B:28:0x0140, B:33:0x0169, B:38:0x0178, B:44:0x0192, B:46:0x019b, B:56:0x01c8, B:57:0x01cb, B:60:0x0151, B:68:0x015e, B:75:0x005b, B:78:0x007a, B:85:0x00bd, B:91:0x00d4, B:100:0x01dc, B:101:0x01df, B:40:0x0187, B:43:0x018f, B:52:0x01c4, B:53:0x01c7, B:42:0x018b, B:87:0x00c9, B:90:0x00d1, B:97:0x01d8, B:98:0x01db, B:89:0x00cd), top: B:4:0x0013, inners: #1, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0591 A[Catch: all -> 0x0543, TRY_LEAVE, TryCatch #2 {all -> 0x0543, blocks: (B:306:0x053b, B:308:0x0576, B:313:0x0589, B:315:0x0591, B:325:0x0556, B:328:0x056d), top: B:299:0x052b }] */
    /* JADX WARN: Removed duplicated region for block: B:319:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x01cc A[LOOP:0: B:18:0x010a->B:35:0x01cc, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0176 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0166  */
    /* JADX WARN: Type inference failed for: r0v19, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v42, types: [int, nl.a] */
    /* JADX WARN: Type inference failed for: r3v24, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v45, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v69 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:287:0x05b7 -> B:278:0x0576). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x01b6 -> B:11:0x01b7). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 1494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.m1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(e5.g gVar, j5.j jVar, Object obj, j5.n nVar, C1127c c1127c, MemoryCache$Key memoryCache$Key, e5.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f15407j = 3;
        this.m = gVar;
        this.n = jVar;
        this.f15409l = obj;
        this.f15410o = nVar;
        this.f15411p = c1127c;
        this.f15412q = memoryCache$Key;
        this.f15413r = iVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(e5.g gVar, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, j5.j jVar, Object obj, Ref.ObjectRef objectRef3, C1127c c1127c, Continuation continuation) {
        super(2, continuation);
        this.f15407j = 2;
        this.m = gVar;
        this.n = objectRef;
        this.f15410o = objectRef2;
        this.f15411p = jVar;
        this.f15409l = obj;
        this.f15412q = objectRef3;
        this.f15413r = c1127c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Continuation continuation, int i10) {
        super(2, continuation);
        this.f15407j = i10;
        this.n = obj;
        this.f15410o = obj2;
        this.f15411p = obj3;
        this.f15412q = obj4;
        this.f15413r = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(Function0 function0, Continuation continuation) {
        super(2, continuation);
        this.f15407j = 5;
        this.f15413r = function0;
    }
}
