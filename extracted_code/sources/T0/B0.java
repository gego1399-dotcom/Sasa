package T0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class B0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f15181j;

    /* renamed from: k, reason: collision with root package name */
    public fl.y f15182k;

    /* renamed from: l, reason: collision with root package name */
    public fl.c f15183l;
    public int m;
    public final /* synthetic */ fl.i n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B0(fl.i iVar, Continuation continuation, int i10) {
        super(2, continuation);
        this.f15181j = i10;
        this.n = iVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f15181j) {
            case 0:
                return new B0(this.n, continuation, 0);
            default:
                return new B0(this.n, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f15181j) {
        }
        return ((B0) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0052 A[Catch: all -> 0x0068, TRY_LEAVE, TryCatch #2 {all -> 0x0068, blocks: (B:9:0x001a, B:10:0x003a, B:15:0x004a, B:17:0x0052, B:26:0x002c, B:28:0x0035), top: B:4:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b7 A[Catch: all -> 0x008a, TryCatch #4 {all -> 0x008a, blocks: (B:41:0x0086, B:42:0x00af, B:44:0x00b7, B:45:0x00c5, B:52:0x00d3, B:54:0x009f, B:58:0x00d6, B:61:0x00db, B:62:0x00dc, B:63:0x00dd, B:69:0x0099, B:47:0x00c6, B:49:0x00cc), top: B:37:0x007c, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00dd A[Catch: all -> 0x008a, TRY_LEAVE, TryCatch #4 {all -> 0x008a, blocks: (B:41:0x0086, B:42:0x00af, B:44:0x00b7, B:45:0x00c5, B:52:0x00d3, B:54:0x009f, B:58:0x00d6, B:61:0x00db, B:62:0x00dc, B:63:0x00dd, B:69:0x0099, B:47:0x00c6, B:49:0x00cc), top: B:37:0x007c, inners: #3 }] */
    /* JADX WARN: Type inference failed for: r4v5, types: [fl.y] */
    /* JADX WARN: Type inference failed for: r5v10, types: [fl.y] */
    /* JADX WARN: Type inference failed for: r5v8, types: [fl.y] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0065 -> B:10:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x00ac -> B:40:0x00af). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: T0.B0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
