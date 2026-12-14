package J9;

import B.C0132e;
import B.M;
import B5.b0;
import F.C0358t;
import I.C0476t;
import I.c0;
import V3.C0983m;
import V3.L;
import android.content.Context;
import com.checkout.address.model.State;
import com.checkout.address.model.StatePickerViewState;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.model.CountryPickerType;
import com.checkout.components.ui.utils.extensions.Utils;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e0.AbstractC3106f1;
import e0.AbstractC3144w;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.O0;
import h0.W;
import h7.C3553a;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8344a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8345b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8346c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8348e;

    public /* synthetic */ m(C3553a c3553a, State state, Function1 function1, InterfaceC3475b0 interfaceC3475b0) {
        this.f8344a = 4;
        this.f8346c = c3553a;
        this.f8347d = state;
        this.f8348e = function1;
        this.f8345b = interfaceC3475b0;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i10 = this.f8344a;
        W w6 = C3498n.f45850a;
        Object obj4 = this.f8345b;
        Object obj5 = this.f8348e;
        Object obj6 = this.f8347d;
        Object obj7 = this.f8346c;
        switch (i10) {
            case 0:
                T9.d dVar = (T9.d) obj7;
                L l10 = (L) obj6;
                DiComponent diComponent = (DiComponent) obj5;
                C0983m it = (C0983m) obj;
                ((Integer) obj3).getClass();
                Intrinsics.d(it, "it");
                CountryPickerType countryPickerType = CountryPickerType.Phone;
                Country country = ((u) ((O0) obj4).getValue()).f8403o;
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
                boolean h6 = c3507s.h(diComponent) | c3507s.h(l10);
                Object K5 = c3507s.K();
                if (h6 || K5 == w6) {
                    K5 = new M(17, diComponent, l10);
                    c3507s.g0(K5);
                }
                Lazy lazy = T9.d.f15713D;
                Ol.d.a(dVar, l10, countryPickerType, country, (Function1) K5, c3507s, 392);
                break;
            case 1:
                DesignTokens designTokens = (DesignTokens) obj4;
                Function0 function0 = (Function0) obj7;
                O.f fVar = (O.f) obj6;
                W9.p pVar = (W9.p) obj5;
                K.d item = (K.d) obj;
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
                int intValue = ((Integer) obj3).intValue();
                Intrinsics.d(item, "$this$item");
                C3507s c3507s2 = (C3507s) interfaceC3500o;
                if (c3507s2.N(intValue & 1, (intValue & 17) != 16)) {
                    InterfaceC4837r i11 = androidx.compose.foundation.layout.b.i(androidx.compose.foundation.layout.c.f20740a, BitmapDescriptorFactory.HUE_RED, 48, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
                    float f6 = 16;
                    float f10 = 12;
                    c0 c0Var = new c0(f6, f10, f6, f10);
                    c0 c0Var2 = AbstractC3144w.f43781a;
                    Utils utils = Utils.INSTANCE;
                    AbstractC3106f1.a(function0, i11, false, fVar, AbstractC3144w.a(A0.M.d(utils.actionColor(designTokens)), A0.M.d(utils.inverseColor(designTokens)), A0.M.d(utils.disabledColor(designTokens)), A0.M.d(utils.disabledColor(designTokens)), c3507s2), null, c0Var, p0.h.d(-25542944, new C0358t(6, pVar), c3507s2), c3507s2, 817889328, 356);
                } else {
                    c3507s2.Q();
                }
                break;
            case 2:
                String str = (String) obj4;
                Function0 function02 = (Function0) obj7;
                S9.f fVar2 = (S9.f) obj6;
                Context context = (Context) obj5;
                C0476t ModalBottomSheet = (C0476t) obj;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj2;
                int intValue2 = ((Integer) obj3).intValue();
                Intrinsics.d(ModalBottomSheet, "$this$ModalBottomSheet");
                C3507s c3507s3 = (C3507s) interfaceC3500o2;
                if (c3507s3.N(intValue2 & 1, (intValue2 & 17) != 16)) {
                    kc.d.b(str, function02, fVar2, context, c3507s3, 0);
                } else {
                    c3507s3.Q();
                }
                break;
            case 3:
                Country country2 = (Country) obj4;
                CountryPickerType countryPickerType2 = (CountryPickerType) obj7;
                Function1 function1 = (Function1) obj6;
                W9.d dVar2 = (W9.d) obj5;
                Country country3 = (Country) obj;
                InterfaceC3500o interfaceC3500o3 = (InterfaceC3500o) obj2;
                int intValue3 = ((Integer) obj3).intValue();
                Intrinsics.d(country3, "country");
                if ((intValue3 & 6) == 0) {
                    intValue3 |= ((C3507s) interfaceC3500o3).d(country3.ordinal()) ? 4 : 2;
                }
                C3507s c3507s4 = (C3507s) interfaceC3500o3;
                if (c3507s4.N(intValue3 & 1, (intValue3 & 19) != 18)) {
                    boolean z5 = country2 == country3;
                    boolean z6 = countryPickerType2 == CountryPickerType.Phone;
                    int i12 = intValue3 & 14;
                    boolean f11 = c3507s4.f(function1) | (i12 == 4);
                    Object K9 = c3507s4.K();
                    if (f11 || K9 == w6) {
                        K9 = new C0132e(28, function1, country3);
                        c3507s4.g0(K9);
                    }
                    Mj.a.a(country3, z5, z6, (Function0) K9, dVar2.f17808l, dVar2.f17817x, dVar2.n, dVar2.f17809o, dVar2.f17815v, dVar2.f17816w, c3507s4, i12);
                } else {
                    c3507s4.Q();
                }
                break;
            default:
                C3553a c3553a = (C3553a) obj7;
                State state = (State) obj6;
                Function1 function12 = (Function1) obj5;
                O0 o02 = (O0) obj4;
                Function0 dismissBottomSheet = (Function0) obj;
                InterfaceC3500o interfaceC3500o4 = (InterfaceC3500o) obj2;
                int intValue4 = ((Integer) obj3).intValue();
                Intrinsics.d(dismissBottomSheet, "dismissBottomSheet");
                if ((intValue4 & 6) == 0) {
                    intValue4 |= ((C3507s) interfaceC3500o4).h(dismissBottomSheet) ? 4 : 2;
                }
                C3507s c3507s5 = (C3507s) interfaceC3500o4;
                if (c3507s5.N(intValue4 & 1, (intValue4 & 19) != 18)) {
                    List list = (List) o02.getValue();
                    StatePickerViewState statePickerViewState = c3553a.f46162A;
                    boolean h10 = c3507s5.h(c3553a);
                    Object K10 = c3507s5.K();
                    if (h10 || K10 == w6) {
                        K10 = new W7.p(27, c3553a);
                        c3507s5.g0(K10);
                    }
                    Function1 function13 = (Function1) K10;
                    int i13 = intValue4 & 14;
                    boolean f12 = c3507s5.f(function12) | (i13 == 4);
                    Object K11 = c3507s5.K();
                    if (f12 || K11 == w6) {
                        K11 = new T9.b(function12, dismissBottomSheet, 1);
                        c3507s5.g0(K11);
                    }
                    Function1 function14 = (Function1) K11;
                    boolean z10 = i13 == 4;
                    Object K12 = c3507s5.K();
                    if (z10 || K12 == w6) {
                        K12 = new b0(12, dismissBottomSheet);
                        c3507s5.g0(K12);
                    }
                    AbstractC2083t.f(state, list, function13, function14, (Function0) K12, statePickerViewState, c3507s5, (W9.q.f17850f | W9.m.$stable) << 15);
                } else {
                    c3507s5.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ m(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f8344a = i10;
        this.f8345b = obj;
        this.f8346c = obj2;
        this.f8347d = obj3;
        this.f8348e = obj4;
    }
}
