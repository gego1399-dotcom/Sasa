package Aj;

import B.C0124a;
import B5.b0;
import Rj.InterfaceC0851g;
import Rj.J;
import U.o;
import W7.x;
import W9.p;
import a0.AbstractC1090s;
import a0.C1067V;
import a0.C1088q;
import a0.InterfaceC1084m;
import aa.C1138d;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import b9.y;
import com.checkout.address.model.AddressEditState;
import com.checkout.address.ui.edit.AddressEditActivity;
import com.checkout.address.utils.Utils;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.contact.ContactData;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontWeight;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.shakebugs.shake.internal.O2;
import com.talabat.R;
import d1.C2836g;
import d1.D;
import d1.L;
import d9.C2874f;
import dl.G;
import h0.A0;
import h0.AbstractC3508t;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3504q;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3490j;
import h0.InterfaceC3500o;
import h0.P0;
import h0.t0;
import i1.q;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import p9.C4574h;
import q1.t;
import rh.InterfaceC4725d;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f832a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f833b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f834c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f832a = i10;
        this.f833b = obj;
        this.f834c = obj2;
    }

    private final Object a(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        AbstractC2093y.d((t) this.f833b, (C4557b) this.f834c, (InterfaceC3500o) obj, C3474b.t(49));
        return Unit.INSTANCE;
    }

    private final Object b(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        kotlin.jvm.internal.j.b((String) this.f833b, (Function0) this.f834c, (InterfaceC3500o) obj, C3474b.t(1));
        return Unit.INSTANCE;
    }

    private final Object d(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        o.a((S.g) this.f833b, (S.c) this.f834c, (InterfaceC3500o) obj, C3474b.t(1));
        return Unit.INSTANCE;
    }

    private final Object e(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        ((U.t) this.f833b).a((Drawable) this.f834c, (InterfaceC3500o) obj, C3474b.t(49));
        return Unit.INSTANCE;
    }

    private final Object f(Object obj, Object obj2) {
        x xVar = (x) this.f833b;
        Function2 function2 = (Function2) this.f834c;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            if (((W7.l) androidx.compose.runtime.d.b(xVar.f17742l, c3507s, 0).getValue()) == W7.l.f17695c) {
                c3507s.W(-1766690079);
                function2.invoke(c3507s, 0);
            } else {
                c3507s.W(1060872010);
            }
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }

    private final Object i(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        J.d((InterfaceC4837r) this.f833b, (C4557b) this.f834c, (InterfaceC3500o) obj, C3474b.t(49));
        return Unit.INSTANCE;
    }

    private final Object j(Object obj, Object obj2) {
        L l10;
        C1067V c1067v = (C1067V) this.f833b;
        G g8 = (G) this.f834c;
        R.a aVar = (R.a) obj;
        Context context = (Context) obj2;
        boolean booleanValue = ((Boolean) ((H0) c1067v.f19492l).getValue()).booleanValue();
        C2836g n = c1067v.n();
        String str = n != null ? n.f41673b : null;
        L l11 = c1067v.f19499v;
        if (l11 != null) {
            long j10 = l11.f41647a;
            q qVar = c1067v.f19482b;
            l10 = new L(D.b(qVar.r((int) (j10 >> 32)), qVar.r((int) (j10 & 4294967295L))));
        } else {
            l10 = null;
        }
        InterfaceC1084m interfaceC1084m = c1067v.f19489i;
        C0124a c0124a = new C0124a(c1067v, g8, context, 14);
        P0 p02 = AbstractC1090s.f19582a;
        if (Build.VERSION.SDK_INT < 28 || str == null || l10 == null || interfaceC1084m == null || !(interfaceC1084m instanceof C1088q)) {
            c0124a.invoke(aVar);
            if (str != null && l10 != null) {
                Q.b.a(aVar, context, booleanValue, str, l10.f41647a);
            }
        } else {
            String str2 = str;
            ((C1088q) interfaceC1084m).b(aVar, str2, l10.f41647a, c0124a);
            Q.b.a(aVar, context, booleanValue, str2, l10.f41647a);
        }
        return Unit.INSTANCE;
    }

    private final Object l(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        io.sentry.config.a.i((p) this.f833b, (p) this.f834c, (InterfaceC3500o) obj, C3474b.t(1));
        return Unit.INSTANCE;
    }

    private final Object m(Object obj, Object obj2) {
        AddressEditActivity addressEditActivity = (AddressEditActivity) this.f833b;
        AddressEditState addressEditState = (AddressEditState) this.f834c;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        int i10 = AddressEditActivity.f25637v;
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            B9.q qVar = addressEditActivity.u;
            if (qVar == null) {
                Intrinsics.k("diComponent");
                throw null;
            }
            Utils utils = Utils.INSTANCE;
            O8.a aVar = (O8.a) ((InterfaceC4725d) qVar.f1752a).get();
            ContactData prefilledData = addressEditState.getPrefilledData();
            String formTitle$address_standardRelease = utils.getFormTitle$address_standardRelease(aVar, prefilledData != null ? prefilledData.getAddress() : null);
            boolean h6 = c3507s.h(addressEditActivity);
            Object K5 = c3507s.K();
            if (h6 || K5 == C3498n.f45850a) {
                O2 o22 = new O2(1, addressEditActivity, AddressEditActivity.class, "setResultAndFinish", "setResultAndFinish(Lcom/checkout/components/interfaces/model/contact/ContactData;)V", 0, 17);
                c3507s.g0(o22);
                K5 = o22;
            }
            com.checkout.address.ui.navigation.a.a(addressEditState, qVar, (Function1) ((InterfaceC0851g) K5), formTitle$address_standardRelease, c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }

    private final Object n(Object obj, Object obj2) {
        p0.i iVar = (p0.i) this.f833b;
        A0 a02 = (A0) this.f834c;
        int intValue = ((Integer) obj).intValue();
        if (obj2 instanceof InterfaceC3490j) {
            iVar.f53799f.b((InterfaceC3490j) obj2);
        } else if (obj2 instanceof t0) {
            t0 t0Var = (t0) obj2;
            if (!(t0Var.f45957a instanceof C3504q)) {
                AbstractC3508t.f(a02, intValue, obj2);
                iVar.e(t0Var);
            }
        } else if (obj2 instanceof C3497m0) {
            AbstractC3508t.f(a02, intValue, obj2);
            ((C3497m0) obj2).d();
        }
        return Unit.INSTANCE;
    }

    private final Object o(Object obj, Object obj2) {
        C2874f c2874f = (C2874f) this.f833b;
        C4557b c4557b = (C4557b) this.f834c;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            c3507s.U(-947171132, (y) ((H0) c2874f.f41867a).getValue());
            c4557b.invoke(c3507s, 0);
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }

    private final Object p(Object obj, Object obj2) {
        k9.b bVar = (k9.b) this.f833b;
        Function1 function1 = (Function1) this.f834c;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            bVar.e(bVar.f50554a.f50584b.q() instanceof C4574h, (PaymentState) function1.invoke("stored_card_new_card"), c3507s, PaymentState.$stable << 3);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }

    private final Object q(Object obj, Object obj2) {
        m9.l lVar = (m9.l) this.f833b;
        Function0 function0 = (Function0) this.f834c;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Integer) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            String a2 = lVar.f51735a.a(R.string.cko_change);
            com.checkout.components.ui.utils.extensions.Utils utils = com.checkout.components.ui.utils.extensions.Utils.INSTANCE;
            DesignTokens designTokens = lVar.f51736b;
            p a10 = lVar.a(a2, utils.actionColor(designTokens), Font.copy$default(utils.buttonFont(designTokens), null, null, FontWeight.SemiBold, 0, null, null, 59, null));
            C1138d c1138d = a10.f17848a;
            boolean f6 = c3507s.f(function0);
            Object K5 = c3507s.K();
            if (f6 || K5 == C3498n.f45850a) {
                K5 = new b0(10, function0);
                c3507s.g0(K5);
            }
            Ol.d.c(C1138d.a(c1138d, androidx.compose.foundation.layout.b.e(androidx.compose.foundation.a.e(C4834o.f54997a, null, null, (Function0) K5, 15), 6), null, 126), a10.f17849b, c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x037e  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x07c8  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x07f7 A[LOOP:15: B:309:0x07f5->B:310:0x07f7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0810  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0821  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0843  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0848 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0a03  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x0a0f  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0a1c  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0b65  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0b87  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0ba9  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x0bd2  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x0bda  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0be6  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x0c15  */
    /* JADX WARN: Removed duplicated region for block: B:488:0x0c1a  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x0bed  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x0bdf  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x0bd7  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0b98  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0b77  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0a12  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x0a06  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0923  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0845  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x083a  */
    /* JADX WARN: Removed duplicated region for block: B:545:0x0825  */
    /* JADX WARN: Removed duplicated region for block: B:595:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x032d A[LOOP:33: B:637:0x032d->B:639:0x0336, LOOP_START, PHI: r2
      0x032d: PHI (r2v22 int) = (r2v21 int), (r2v23 int) binds: [B:636:0x032b, B:639:0x0336] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:646:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0373  */
    /* JADX WARN: Type inference failed for: r0v57, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r13v82 */
    /* JADX WARN: Type inference failed for: r13v83 */
    /* JADX WARN: Type inference failed for: r13v84, types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object r65, java.lang.Object r66) {
        /*
            Method dump skipped, instructions count: 3554
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Aj.b.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ b(Object obj, Object obj2, int i10, int i11) {
        this.f832a = i11;
        this.f833b = obj;
        this.f834c = obj2;
    }
}
