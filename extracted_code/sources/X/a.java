package X;

import Cj.h;
import E6.m;
import M0.N;
import P.i0;
import R6.p;
import al.l;
import dl.w0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class a extends h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f18143k;

    /* renamed from: l, reason: collision with root package name */
    public int f18144l;
    public /* synthetic */ Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f18145o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f18146p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p pVar, m mVar, i0 i0Var, Continuation continuation) {
        super(2, continuation);
        this.f18143k = 1;
        this.n = pVar;
        this.f18145o = mVar;
        this.f18146p = i0Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f18143k) {
            case 0:
                a aVar = new a((b) this.f18146p, continuation, 0);
                aVar.m = obj;
                return aVar;
            case 1:
                a aVar2 = new a((p) this.n, (m) this.f18145o, (i0) this.f18146p, continuation);
                aVar2.m = obj;
                return aVar2;
            default:
                a aVar3 = new a((w0) this.f18146p, continuation, 2);
                aVar3.m = obj;
                return aVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f18143k) {
            case 0:
                return ((a) create((N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((a) create((N) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((a) create((l) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:219:0x02e8, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:229:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0229 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x03ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0207  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0079 -> B:8:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x008c -> B:8:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x01f5 -> B:84:0x01f9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x037b -> B:64:0x037e). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.a.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f18143k = i10;
        this.f18146p = obj;
    }
}
