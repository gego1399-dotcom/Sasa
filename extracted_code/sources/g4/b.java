package G4;

import Cj.i;
import Em.X;
import He.C0435p;
import He.J;
import He.Z;
import He.f0;
import Ke.d;
import androidx.room.d0;
import b2.C1432E;
import b2.C1441d;
import dh.f;
import dl.G;
import f2.C3255e;
import fl.w;
import gl.C3438Z;
import gl.InterfaceC3447i;
import hl.e;
import i4.C3697p;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class b extends i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f5554j;

    /* renamed from: k, reason: collision with root package name */
    public int f5555k;

    /* renamed from: l, reason: collision with root package name */
    public Object f5556l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f5554j = i10;
        this.f5556l = obj;
        this.m = obj2;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f5554j) {
            case 0:
                return new b((InterfaceC3447i) this.f5556l, (Q1.a) this.m, continuation, 0);
            case 1:
                return new b((C0435p) this.f5556l, (Z) this.m, continuation, 1);
            case 2:
                return new b((f0) this.f5556l, (J) this.m, continuation, 2);
            case 3:
                b bVar = new b((d) this.m, continuation, 3);
                bVar.f5556l = obj;
                return bVar;
            case 4:
                return new b((S4.d) this.f5556l, (w) this.m, continuation, 4);
            case 5:
                return new b((d0) this.f5556l, (Function0) this.m, continuation, 5);
            case 6:
                b bVar2 = new b((List) this.m, continuation, 6);
                bVar2.f5556l = obj;
                return bVar2;
            case 7:
                return new b((Function2) this.f5556l, (C1441d) this.m, continuation);
            case 8:
                b bVar3 = new b((C1432E) this.m, continuation, 8);
                bVar3.f5556l = obj;
                return bVar3;
            case 9:
                return new b((X) this.m, continuation, 9);
            case 10:
                b bVar4 = new b((f) this.m, continuation, 10);
                bVar4.f5556l = obj;
                return bVar4;
            case 11:
                b bVar5 = new b((C3438Z) this.m, continuation, 11);
                bVar5.f5556l = obj;
                return bVar5;
            case 12:
                b bVar6 = new b((e) this.m, continuation, 12);
                bVar6.f5556l = obj;
                return bVar6;
            case 13:
                return new b((Function2) this.f5556l, (C3697p) this.m, continuation, 13);
            case 14:
                return new b((oe.b) this.f5556l, (Function1) this.m, continuation, 14);
            default:
                return new b((oe.b) this.f5556l, (C3255e) this.m, continuation, 15);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f5554j) {
        }
        return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0544  */
    /* JADX WARN: Type inference failed for: r2v33, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x0282 -> B:120:0x0285). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 1484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G4.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f5554j = i10;
        this.m = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b(Function2 function2, C1441d c1441d, Continuation continuation) {
        super(2, continuation);
        this.f5554j = 7;
        this.f5556l = (i) function2;
        this.m = c1441d;
    }
}
