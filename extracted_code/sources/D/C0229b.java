package D;

import B.C0134f;
import F.C0336h0;
import F.C0339j;
import F.C0344l0;
import F.F0;
import T0.J0;
import a0.C1067V;
import android.view.View;
import android.view.textclassifier.TextClassifier;
import com.checkout.components.interfaces.model.paymentsession.StoredCardInstrument;
import com.google.android.recaptcha.internal.C2504o4;
import com.google.android.recaptcha.internal.C2574w3;
import com.google.android.recaptcha.internal.C2584x4;
import com.google.android.recaptcha.internal.R4;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import de.C2959j;
import dl.InterfaceC3061p0;
import h0.C3505q0;
import h0.InterfaceC3475b0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: D.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0229b extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f2878j;

    /* renamed from: k, reason: collision with root package name */
    public int f2879k;

    /* renamed from: l, reason: collision with root package name */
    public Object f2880l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0229b(C0339j c0339j, A.F f6, Continuation continuation) {
        super(2, continuation);
        this.f2878j = 2;
        f0 f0Var = f0.f2907a;
        this.f2880l = c0339j;
        this.m = f6;
    }

    /* JADX WARN: Type inference failed for: r1v26, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        int i10 = this.f2878j;
        Object obj2 = this.m;
        switch (i10) {
            case 0:
                return new C0229b((G.j) this.f2880l, (G.g) obj2, continuation, 0);
            case 1:
                return new C0229b((G.j) this.f2880l, (G.h) obj2, continuation, 1);
            case 2:
                C0339j c0339j = (C0339j) this.f2880l;
                f0 f0Var = f0.f2907a;
                return new C0229b(c0339j, (A.F) obj2, continuation);
            case 3:
                C0229b c0229b = new C0229b((fl.m) obj2, continuation, 3);
                c0229b.f2880l = obj;
                return c0229b;
            case 4:
                C0229b c0229b2 = new C0229b((C0336h0) obj2, continuation, 4);
                c0229b2.f2880l = obj;
                return c0229b2;
            case 5:
                return new C0229b((F0) this.f2880l, (Function2) obj2, continuation, 5);
            case 6:
                return new C0229b((InterfaceC3061p0) this.f2880l, (C0344l0) obj2, continuation, 6);
            case 7:
                return new C0229b((G.j) this.f2880l, (InterfaceC3475b0) obj2, continuation, 7);
            case 8:
                return new C0229b((M.f) this.f2880l, (B5.A) obj2, continuation, 8);
            case 9:
                return new C0229b((M0.A) this.f2880l, (C1067V) obj2, continuation, 9);
            case 10:
                C0229b c0229b3 = new C0229b((T0.U) obj2, continuation, 10);
                c0229b3.f2880l = obj;
                return c0229b3;
            case 11:
                return new C0229b((C3505q0) this.f2880l, (View) obj2, continuation, 11);
            case 12:
                return new C0229b((gl.j0) this.f2880l, (J0) obj2, continuation, 12);
            case 13:
                C0229b c0229b4 = new C0229b((T4.b) obj2, continuation, 13);
                c0229b4.f2880l = obj;
                return c0229b4;
            case 14:
                return new C0229b((W7.k) this.f2880l, (StoredCardInstrument) obj2, continuation, 14);
            case 15:
                C0229b c0229b5 = new C0229b((W7.k) obj2, continuation, 15);
                c0229b5.f2880l = obj;
                return c0229b5;
            case 16:
                return new C0229b((C2959j) this.f2880l, (String) obj2, continuation, 16);
            case 17:
                C0229b c0229b6 = new C0229b((W7.x) obj2, continuation, 17);
                c0229b6.f2880l = obj;
                return c0229b6;
            case 18:
                return new C0229b((W7.x) this.f2880l, (StoredCardInstrument) obj2, continuation, 18);
            case 19:
                C0229b c0229b7 = new C0229b((n8.k) obj2, continuation, 19);
                c0229b7.f2880l = obj;
                return c0229b7;
            case 20:
                return new C0229b((W7.z) this.f2880l, (Function1) obj2, continuation, 20);
            case 21:
                return new C0229b((Y.b) this.f2880l, (Y.i) obj2, continuation, 21);
            case 22:
                return new C0229b((InterfaceC3061p0) this.f2880l, (Y.f) obj2, continuation, 22);
            case 23:
                return new C0229b((Y.j) this.f2880l, (C0134f) obj2, continuation, 23);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return new C0229b((Z0.d) this.f2880l, (Runnable) obj2, continuation, 24);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return new C0229b((TextClassifier) this.f2880l, (Function2) obj2, continuation);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return new C0229b((a5.g) this.f2880l, (j5.j) obj2, continuation, 26);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                C0229b c0229b8 = new C0229b((Function1) obj2, continuation, 27);
                c0229b8.f2880l = obj;
                return c0229b8;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return new C0229b((C2574w3) obj2, continuation, 28);
            default:
                C0229b c0229b9 = new C0229b((R4) obj2, continuation, 29);
                c0229b9.f2880l = obj;
                return c0229b9;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2878j) {
            case 0:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 1:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 2:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 3:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 4:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 5:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 6:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 7:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 8:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 9:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 10:
                return ((C0229b) create((T0.F0) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 11:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 12:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 13:
                return ((C0229b) create((fl.w) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 14:
                return new C0229b((W7.k) this.f2880l, (StoredCardInstrument) this.m, (Continuation) obj2, 14).invokeSuspend(Unit.INSTANCE);
            case 15:
                C0229b c0229b = new C0229b((W7.k) this.m, (Continuation) obj2, 15);
                c0229b.f2880l = (StoredCardInstrument) obj;
                return c0229b.invokeSuspend(Unit.INSTANCE);
            case 16:
                return new C0229b((C2959j) this.f2880l, (String) this.m, (Continuation) obj2, 16).invokeSuspend(Unit.INSTANCE);
            case 17:
                C0229b c0229b2 = new C0229b((W7.x) this.m, (Continuation) obj2, 17);
                c0229b2.f2880l = (dl.G) obj;
                return c0229b2.invokeSuspend(Unit.INSTANCE);
            case 18:
                return new C0229b((W7.x) this.f2880l, (StoredCardInstrument) this.m, (Continuation) obj2, 18).invokeSuspend(Unit.INSTANCE);
            case 19:
                C0229b c0229b3 = new C0229b((n8.k) this.m, (Continuation) obj2, 19);
                c0229b3.f2880l = (String) obj;
                return c0229b3.invokeSuspend(Unit.INSTANCE);
            case 20:
                return new C0229b((W7.z) this.f2880l, (Function1) this.m, (Continuation) obj2, 20).invokeSuspend(Unit.INSTANCE);
            case 21:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 22:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case 23:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return ((C0229b) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return ((C0229b) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((C0229b) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0227, code lost:
    
        if (dl.J.l(500, r16) == r0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x01f8, code lost:
    
        if (dl.J.i(r4, r16) == r0) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r2 != r0) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x07a8  */
    /* JADX WARN: Removed duplicated region for block: B:455:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v171 */
    /* JADX WARN: Type inference failed for: r1v172 */
    /* JADX WARN: Type inference failed for: r1v18, types: [dl.p0] */
    /* JADX WARN: Type inference failed for: r1v22, types: [dl.p0] */
    /* JADX WARN: Type inference failed for: r2v71, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x0227 -> B:104:0x022a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:420:0x07a8 -> B:413:0x0772). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 2256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: D.C0229b.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0229b(TextClassifier textClassifier, Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f2878j = 25;
        this.f2880l = textClassifier;
        this.m = (Cj.i) function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0229b(Object obj, Object obj2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2878j = i10;
        this.f2880l = obj;
        this.m = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0229b(Object obj, Continuation continuation, int i10) {
        super(2, continuation);
        this.f2878j = i10;
        this.m = obj;
    }
}
