package I4;

import Gl.q;
import O4.C0638e;
import O4.x;
import P4.K;
import android.app.Activity;
import androidx.room.d0;
import b2.C1432E;
import dl.C3067t;
import dl.G;
import gi.C3380C;
import gl.C3454p;
import gl.InterfaceC3448j;
import java.io.File;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public final class j extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f7496j;

    /* renamed from: k, reason: collision with root package name */
    public int f7497k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f7498l;
    public Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(C1432E c1432e, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f7496j = 7;
        this.m = c1432e;
        this.n = (Cj.i) function2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r1v9, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v7, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f7496j) {
            case 0:
                j jVar = new j((C3.c) this.m, (Activity) this.n, continuation, 0);
                jVar.f7498l = obj;
                return jVar;
            case 1:
                j jVar2 = new j((Function2) this.m, (v1.i) this.n, continuation);
                jVar2.f7498l = obj;
                return jVar2;
            case 2:
                return new j((K) this.f7498l, (x) this.m, (X4.p) this.n, continuation, 2);
            case 3:
                j jVar3 = new j((C0638e) this.m, (S4.d) this.n, continuation, 3);
                jVar3.f7498l = obj;
                return jVar3;
            case 4:
                return new j((q) this.f7498l, (W4.o) this.m, (S4.f) this.n, continuation, 4);
            case 5:
                j jVar4 = new j((d0) this.n, continuation, 5);
                jVar4.f7498l = obj;
                return jVar4;
            case 6:
                j jVar5 = new j((C1432E) this.n, continuation, 6);
                jVar5.f7498l = obj;
                return jVar5;
            case 7:
                j jVar6 = new j((C1432E) this.m, (Function2) this.n, continuation);
                jVar6.f7498l = obj;
                return jVar6;
            case 8:
                j jVar7 = new j((File) this.n, continuation, 8);
                jVar7.f7498l = obj;
                return jVar7;
            case 9:
                return new j((C3380C) this.f7498l, (String) this.m, (String) this.n, continuation, 9);
            case 10:
                j jVar8 = new j((InterfaceC3448j) this.m, (hl.e) this.n, continuation, 10);
                jVar8.f7498l = obj;
                return jVar8;
            case 11:
                j jVar9 = new j((C3454p) this.m, (InterfaceC3448j) this.n, continuation, 11);
                jVar9.f7498l = obj;
                return jVar9;
            default:
                j jVar10 = new j((C3067t) this.m, (Function2) this.n, continuation);
                jVar10.f7498l = obj;
                return jVar10;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7496j) {
        }
        return ((j) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x03c1, code lost:
    
        if (r14 != false) goto L203;
     */
    /* JADX WARN: Code restructure failed: missing block: B:351:0x0635, code lost:
    
        if (r0 == r2) goto L330;
     */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Type inference failed for: r10v27, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v23, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r5v3, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instructions count: 1810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: I4.j.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(C3067t c3067t, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f7496j = 12;
        this.m = c3067t;
        this.n = (Cj.i) function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, Object obj2, Object obj3, Continuation continuation, int i10) {
        super(2, continuation);
        this.f7496j = i10;
        this.f7498l = obj;
        this.m = obj2;
        this.n = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f7496j = i10;
        this.m = obj;
        this.n = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f7496j = i10;
        this.n = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public j(Function2 function2, v1.i iVar, Continuation continuation) {
        super(2, continuation);
        this.f7496j = 1;
        this.m = (Cj.i) function2;
        this.n = iVar;
    }
}
