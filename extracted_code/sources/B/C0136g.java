package B;

import com.checkout.components.interfaces.model.PayRequestPayload;
import com.google.android.recaptcha.internal.AbstractC2552u;
import com.google.android.recaptcha.internal.C2501o1;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2554u1;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.L6;
import com.google.android.recaptcha.internal.R4;
import com.google.android.recaptcha.internal.Y2;
import h0.InterfaceC3475b0;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: B.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0136g extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f1180j;

    /* renamed from: k, reason: collision with root package name */
    public Object f1181k;

    /* renamed from: l, reason: collision with root package name */
    public int f1182l;
    public Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public Object f1183o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f1184p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ Object f1185q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0136g(W w6, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f1180j = 1;
        T t9 = T.f1073a;
        this.f1184p = w6;
        this.f1185q = (Cj.i) function1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [Cj.i, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [Cj.i, kotlin.jvm.functions.Function1] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        int i10 = this.f1180j;
        Object obj2 = this.f1185q;
        Object obj3 = this.f1184p;
        switch (i10) {
            case 0:
                C0136g c0136g = new C0136g((fl.m) this.n, (C0128c) this.f1183o, (InterfaceC3475b0) obj3, (InterfaceC3475b0) obj2, continuation);
                c0136g.f1181k = obj;
                return c0136g;
            case 1:
                T t9 = T.f1073a;
                C0136g c0136g2 = new C0136g((W) obj3, (Function1) obj2, continuation);
                c0136g2.f1183o = obj;
                return c0136g2;
            case 2:
                D.f0 f0Var = D.f0.f2907a;
                C0136g c0136g3 = new C0136g((D.j0) obj3, (Function1) obj2, continuation);
                c0136g3.f1183o = obj;
                return c0136g3;
            case 3:
                C0136g c0136g4 = new C0136g((M0.A) this.m, (Kj.n) this.n, (Function1) this.f1183o, (Function1) obj3, (Function1) obj2, continuation);
                c0136g4.f1181k = obj;
                return c0136g4;
            case 4:
                return new C0136g((W7.k) obj3, (PayRequestPayload.RememberMe) obj2, continuation, 4);
            case 5:
                return new C0136g((C2504o4) this.f1181k, (L6) this.n, (String) this.f1183o, (String) obj3, (D0.a) obj2, continuation, 5);
            case 6:
                return new C0136g((C2584x4) this.f1181k, (L6) this.n, (String) this.f1183o, (String) obj3, (D0.a) obj2, continuation, 6);
            case 7:
                return new C0136g((C2584x4) this.f1181k, (Y2) this.n, (String) this.f1183o, (C2501o1) obj3, (ArrayList) obj2, continuation, 7);
            case 8:
                C0136g c0136g5 = new C0136g((R4) obj3, (Ck.k) obj2, continuation, 8);
                c0136g5.f1181k = obj;
                return c0136g5;
            case 9:
                C0136g c0136g6 = new C0136g((R4) obj3, (C2501o1) obj2, continuation, 9);
                c0136g6.f1183o = obj;
                return c0136g6;
            case 10:
                C0136g c0136g7 = new C0136g((R4) obj3, (AbstractC2552u) obj2, continuation, 10);
                c0136g7.f1181k = obj;
                return c0136g7;
            default:
                C0136g c0136g8 = new C0136g((com.google.android.gms.auth.api.signin.internal.i) this.f1183o, (C2554u1) obj3, (C2584x4) obj2, continuation);
                c0136g8.n = obj;
                return c0136g8;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1180j) {
            case 4:
                break;
        }
        return ((C0136g) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:85|86|(1:(1:(4:90|91|92|93)(8:94|95|96|97|98|99|(2:101|92)|93))(1:111))(3:115|(1:117)|93)|112|113) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:120|(1:(1:(6:124|125|126|127|128|129)(9:131|132|133|134|135|136|(1:138)(2:139|(1:141)(3:142|(3:144|126|127)|129))|128|129))(1:156))(3:163|(1:165)|129)|157|158|(5:160|135|136|(0)(0)|128)|129) */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0395, code lost:
    
        r5 = r2;
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0390, code lost:
    
        if (r5 != r0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0452, code lost:
    
        r5 = r2;
        r2 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x045a A[Catch: all -> 0x044b, TRY_ENTER, TryCatch #10 {all -> 0x044b, blocks: (B:136:0x0448, B:138:0x045a, B:139:0x045d, B:141:0x0465, B:142:0x0468), top: B:135:0x0448 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x045d A[Catch: all -> 0x044b, TryCatch #10 {all -> 0x044b, blocks: (B:136:0x0448, B:138:0x045a, B:139:0x045d, B:141:0x0465, B:142:0x0468), top: B:135:0x0448 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0871  */
    /* JADX WARN: Removed duplicated region for block: B:368:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:370:0x089b  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v75, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r2v100 */
    /* JADX WARN: Type inference failed for: r2v103, types: [int] */
    /* JADX WARN: Type inference failed for: r2v104, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v109 */
    /* JADX WARN: Type inference failed for: r2v112 */
    /* JADX WARN: Type inference failed for: r2v117, types: [com.google.android.recaptcha.internal.u] */
    /* JADX WARN: Type inference failed for: r2v120, types: [com.google.android.recaptcha.internal.u] */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v125, types: [int] */
    /* JADX WARN: Type inference failed for: r2v126, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v131, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v139 */
    /* JADX WARN: Type inference failed for: r2v140 */
    /* JADX WARN: Type inference failed for: r2v141 */
    /* JADX WARN: Type inference failed for: r2v142 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v75, types: [int] */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v89 */
    /* JADX WARN: Type inference failed for: r2v91 */
    /* JADX WARN: Type inference failed for: r2v92 */
    /* JADX WARN: Type inference failed for: r2v95, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String, nl.a] */
    /* JADX WARN: Type inference failed for: r3v155 */
    /* JADX WARN: Type inference failed for: r3v19, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r3v24, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v54, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v62, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r3v69, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v52, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r4v61, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v28, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r7v19, types: [nl.a] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:325:0x0866 -> B:318:0x0869). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r21) {
        /*
            Method dump skipped, instructions count: 2260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: B.C0136g.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0136g(D.j0 j0Var, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f1180j = 2;
        D.f0 f0Var = D.f0.f2907a;
        this.f1184p = j0Var;
        this.f1185q = (Cj.i) function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0136g(M0.A a2, Kj.n nVar, Function1 function1, Function1 function12, Function1 function13, Continuation continuation) {
        super(2, continuation);
        this.f1180j = 3;
        this.m = a2;
        this.n = nVar;
        this.f1183o = function1;
        this.f1184p = function12;
        this.f1185q = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0136g(com.google.android.gms.auth.api.signin.internal.i iVar, C2554u1 c2554u1, C2584x4 c2584x4, Continuation continuation) {
        super(2, continuation);
        this.f1180j = 11;
        this.f1183o = iVar;
        this.f1184p = c2554u1;
        this.f1185q = c2584x4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0136g(fl.m mVar, C0128c c0128c, InterfaceC3475b0 interfaceC3475b0, InterfaceC3475b0 interfaceC3475b02, Continuation continuation) {
        super(2, continuation);
        this.f1180j = 0;
        this.n = mVar;
        this.f1183o = c0128c;
        this.f1184p = interfaceC3475b0;
        this.f1185q = interfaceC3475b02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0136g(Object obj, Object obj2, String str, Object obj3, Object obj4, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1180j = i10;
        this.f1181k = obj;
        this.n = obj2;
        this.f1183o = str;
        this.f1184p = obj3;
        this.f1185q = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0136g(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f1180j = i10;
        this.f1184p = obj;
        this.f1185q = obj2;
    }
}
