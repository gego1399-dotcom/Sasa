package F;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: F.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0365x extends Cj.h implements Function2 {

    /* renamed from: A, reason: collision with root package name */
    public final /* synthetic */ Function1 f4746A;

    /* renamed from: k, reason: collision with root package name */
    public Object f4747k;

    /* renamed from: l, reason: collision with root package name */
    public Object f4748l;
    public Object m;
    public kotlin.jvm.internal.v n;

    /* renamed from: o, reason: collision with root package name */
    public S0 f4749o;

    /* renamed from: p, reason: collision with root package name */
    public M0.w f4750p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4751q;

    /* renamed from: r, reason: collision with root package name */
    public float f4752r;

    /* renamed from: s, reason: collision with root package name */
    public int f4753s;

    /* renamed from: t, reason: collision with root package name */
    public /* synthetic */ Object f4754t;
    public final /* synthetic */ Function0 u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.v f4755v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ EnumC0338i0 f4756w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ Kj.n f4757x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Function2 f4758y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ Function0 f4759z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0365x(Function0 function0, kotlin.jvm.internal.v vVar, EnumC0338i0 enumC0338i0, Kj.n nVar, Function2 function2, Function0 function02, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.u = function0;
        this.f4755v = vVar;
        this.f4756w = enumC0338i0;
        this.f4757x = nVar;
        this.f4758y = function2;
        this.f4759z = function02;
        this.f4746A = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C0365x c0365x = new C0365x(this.u, this.f4755v, this.f4756w, this.f4757x, this.f4758y, this.f4759z, this.f4746A, continuation);
        c0365x.f4754t = obj;
        return c0365x;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C0365x) create((M0.N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:148:0x0459, code lost:
    
        if (r5.b(r9, r24) == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01d9, code lost:
    
        if (r14 == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x017c, code lost:
    
        if (r6 == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0159, code lost:
    
        if (r4 == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x04c5, code lost:
    
        if (r7 == r1) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0546, code lost:
    
        if (r8 == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x039f, code lost:
    
        if (r9 != r1) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02ef, code lost:
    
        if (r6 == r1) goto L177;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:35:0x04fb, B:47:0x0523], limit reached: 227 */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02bb  */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v3, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x046c -> B:70:0x02b9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x040f -> B:58:0x043b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x0437 -> B:58:0x043b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:131:0x0459 -> B:56:0x045d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:148:0x0196 -> B:141:0x0197). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:162:0x0219 -> B:141:0x0197). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:182:0x0266 -> B:142:0x02a3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:186:0x0295 -> B:138:0x0299). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x04c5 -> B:7:0x04c8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x031f -> B:76:0x02d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x035d -> B:70:0x02b9). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 1436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.C0365x.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
