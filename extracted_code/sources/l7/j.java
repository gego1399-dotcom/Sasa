package l7;

import aa.C1135a;
import aa.C1136b;
import com.checkout.address.model.AddressEditScreenStyle;
import com.checkout.address.model.AddressFieldItem;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.ui.model.CountryPickerType;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import dk.C3010f;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class j implements Kj.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f51312a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f51313b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f51314c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f51315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Function0 f51316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AddressEditScreenStyle f51317f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f51318g;

    public j(List list, Function2 function2, Function1 function1, boolean z5, Function0 function0, AddressEditScreenStyle addressEditScreenStyle, boolean z6) {
        this.f51312a = list;
        this.f51313b = function2;
        this.f51314c = function1;
        this.f51315d = z5;
        this.f51316e = function0;
        this.f51317f = addressEditScreenStyle;
        this.f51318g = z6;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        K.d dVar = (K.d) obj;
        int intValue = ((Number) obj2).intValue();
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i10 = (((C3507s) interfaceC3500o).f(dVar) ? 4 : 2) | intValue2;
        } else {
            i10 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i10 |= ((C3507s) interfaceC3500o).d(intValue) ? 32 : 16;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(i10 & 1, (i10 & 147) != 146)) {
            int i11 = i10 & 126;
            AddressFieldItem addressFieldItem = (AddressFieldItem) this.f51312a.get(intValue);
            c3507s.W(-1017926153);
            boolean z5 = addressFieldItem instanceof AddressFieldItem.Phone;
            Object obj5 = C3498n.f45850a;
            Function1 function1 = this.f51314c;
            if (z5) {
                c3507s.W(-1017956627);
                AddressFieldItem.Phone phone = (AddressFieldItem.Phone) addressFieldItem;
                W9.e eVar = new W9.e(phone.getState(), phone.getStyle());
                W9.e eVar2 = new W9.e(phone.getCountryState(), phone.getCountryStyle());
                String identifier = phone.getField().getIdentifier();
                boolean f6 = c3507s.f(function1);
                Object K5 = c3507s.K();
                if (f6 || K5 == obj5) {
                    K5 = new i(0, function1);
                    c3507s.g0(K5);
                }
                AbstractC5192a.g(intValue, eVar, eVar2, identifier, this.f51313b, (Function0) K5, c3507s, (i11 >> 3) & 14);
                c3507s = c3507s;
                c3507s.p(false);
            } else if (addressFieldItem.getField() instanceof AddressField.Country) {
                c3507s.W(-448453403);
                Y9.a state = addressFieldItem.getState();
                C1135a style = addressFieldItem.getStyle();
                boolean f10 = c3507s.f(function1);
                Object K9 = c3507s.K();
                if (f10 || K9 == obj5) {
                    K9 = new i(1, function1);
                    c3507s.g0(K9);
                }
                kotlin.jvm.internal.k.d(state, style, (Function0) K9, addressFieldItem.getField().getIdentifier(), CountryPickerType.Address, c3507s, 24576);
                c3507s.p(false);
            } else if (addressFieldItem.getField() instanceof AddressField.State) {
                c3507s.W(-448436928);
                if (this.f51315d) {
                    c3507s.W(-1016657231);
                    Y9.a state2 = addressFieldItem.getState();
                    C1135a style2 = addressFieldItem.getStyle();
                    Function0 function0 = this.f51316e;
                    boolean f11 = c3507s.f(function0);
                    Object K10 = c3507s.K();
                    if (f11 || K10 == obj5) {
                        K10 = new C3010f(4, function0);
                        c3507s.g0(K10);
                    }
                    AbstractC2093y.i(state2, style2, (Function0) K10, this.f51317f.getStatePickerFieldDefaultText(), c3507s, 0);
                    c3507s.p(false);
                } else {
                    c3507s.W(-1016235414);
                    AbstractC2205j0.i(intValue, Y9.a.a(addressFieldItem.getState(), Y9.b.a(addressFieldItem.getState().f18687a, null, null, 23)), C1135a.a(addressFieldItem.getStyle(), C1136b.a(addressFieldItem.getStyle().f19861a, androidx.compose.ui.platform.a.a(addressFieldItem.getStyle().f19861a.f19864a, addressFieldItem.getField().getIdentifier()), null, null, null, 32734)), this.f51313b, c3507s, (i11 >> 3) & 14);
                    c3507s.p(false);
                }
                c3507s.p(false);
            } else if ((addressFieldItem.getField() instanceof AddressField.Zip) && this.f51318g) {
                c3507s.W(-448382317);
                android.support.v4.media.session.a.f(intValue, addressFieldItem.getState(), addressFieldItem.getStyle(), this.f51313b, c3507s, (i11 >> 3) & 14);
                c3507s.p(false);
            } else {
                c3507s.W(-448372446);
                AbstractC2205j0.i(intValue, addressFieldItem.getState(), C1135a.a(addressFieldItem.getStyle(), C1136b.a(addressFieldItem.getStyle().f19861a, androidx.compose.ui.platform.a.a(addressFieldItem.getStyle().f19861a.f19864a, addressFieldItem.getField().getIdentifier()), null, null, null, 32766)), this.f51313b, c3507s, (i11 >> 3) & 14);
                c3507s.p(false);
            }
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
