package com.checkout.address.ui.navigation;

import A.InterfaceC0049s;
import B.C0124a;
import I.C0473p;
import I.E;
import J9.B;
import Kj.n;
import Ol.l;
import V3.A;
import V3.C0977g;
import V3.C0978h;
import V3.C0983m;
import V3.I;
import V3.L;
import V3.Y;
import V3.Z;
import W3.i;
import W3.j;
import W3.o;
import W7.p;
import W9.h;
import W9.q;
import android.os.Bundle;
import androidx.lifecycle.InterfaceC1337k;
import androidx.lifecycle.n0;
import ca.C1599a;
import com.bumptech.glide.d;
import com.checkout.address.di.AddressDIComponent;
import com.checkout.address.model.AddressEditScreenStyle;
import com.checkout.address.model.AddressEditState;
import com.checkout.address.model.State;
import com.checkout.address.ui.navigation.Screen;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.interfaces.model.contact.Address;
import com.checkout.components.interfaces.model.contact.ContactData;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.interfaces.uicustomisation.designtoken.ColorTokens;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.interfaces.uicustomisation.font.Font;
import com.checkout.components.interfaces.uicustomisation.font.FontName;
import com.checkout.components.ui.model.CountryPickerType;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import e7.C3187a;
import f7.C3280a;
import gl.l0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.O0;
import h7.C3553a;
import h7.C3554b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;
import l7.s;
import p0.C4557b;
import q1.AbstractC4629a;
import t2.AbstractC4845c;
import t2.C4843a;
import u2.AbstractC4902a;

/* loaded from: classes3.dex */
public abstract class a {
    public static final Unit a(AddressEditState addressEditState, AddressDIComponent addressDIComponent, Function1 function1, String str, int i10, InterfaceC3500o interfaceC3500o, int i11) {
        a(addressEditState, addressDIComponent, function1, str, interfaceC3500o, C3474b.t(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit a(C3280a c3280a, C3553a c3553a, L l10, C0983m it, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(it, "it");
        State state = (State) ((H0) c3280a.f44593M).getValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        boolean h6 = c3507s.h(c3280a);
        Object K5 = c3507s.K();
        if (h6 || K5 == C3498n.f45850a) {
            K5 = new p(12, c3280a);
            c3507s.g0(K5);
        }
        d.e(c3553a, l10, state, (Function1) K5, c3507s, 0);
        return Unit.INSTANCE;
    }

    public static final void a(AddressEditState addressState, AddressDIComponent diComponent, Function1 onContactDataReady, String title, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        AbstractC4845c abstractC4845c;
        AbstractC4845c abstractC4845c2;
        AbstractC4845c abstractC4845c3;
        L l10;
        Address address;
        ColorTokens colorTokens;
        Map<FontName, Font> fonts;
        ColorTokens colorTokens2;
        ColorTokens colorTokens3;
        Intrinsics.d(addressState, "addressState");
        Intrinsics.d(diComponent, "diComponent");
        Intrinsics.d(onContactDataReady, "onContactDataReady");
        Intrinsics.d(title, "title");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(833678988);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(addressState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(diComponent) : c3507s.h(diComponent) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(onContactDataReady) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(title) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            L K5 = Ol.d.K(new Y[0], c3507s);
            j7.b styleUtils = diComponent.styleUtils();
            styleUtils.getClass();
            q a2 = styleUtils.f49945d.a(title);
            Utils utils = Utils.INSTANCE;
            DesignTokens designTokens = styleUtils.f49943b;
            long backgroundColor = utils.backgroundColor(designTokens);
            O8.a aVar = styleUtils.f49942a;
            String a10 = aVar.a(R.string.cko_pay_button_confirm);
            Country country = null;
            Long valueOf = (designTokens == null || (colorTokens3 = designTokens.getColorTokens()) == null) ? null : Long.valueOf(colorTokens3.getColorAction());
            Long valueOf2 = (designTokens == null || (colorTokens2 = designTokens.getColorTokens()) == null) ? null : Long.valueOf(colorTokens2.getColorInverse());
            Font font = (designTokens == null || (fonts = designTokens.getFonts()) == null) ? null : fonts.get(FontName.Button);
            f7.b bVar = new f7.b(addressState, diComponent, new AddressEditScreenStyle(a2, backgroundColor, C1599a.g(a10, valueOf2, valueOf, (designTokens == null || (colorTokens = designTokens.getColorTokens()) == null) ? null : Long.valueOf(colorTokens.getColorSuccess()), designTokens != null ? designTokens.getBorderButtonRadius() : null, font, new h(20, 12, 16, 16), 50), aVar.a(R.string.cko_address_select_state)), diComponent.addressValidator(), onContactDataReady);
            n0 a11 = AbstractC4902a.a(c3507s);
            if (a11 != null) {
                if (a11 instanceof InterfaceC1337k) {
                    abstractC4845c = ((InterfaceC1337k) a11).getDefaultViewModelCreationExtras();
                } else {
                    abstractC4845c = C4843a.f55088b;
                }
                AbstractC4845c abstractC4845c4 = abstractC4845c;
                x xVar = w.f50902a;
                C3280a c3280a = (C3280a) AbstractC4629a.i(xVar.b(C3280a.class), a11, null, bVar, abstractC4845c4, c3507s);
                C3187a c3187a = new C3187a(diComponent, diComponent.countryPickerStyleUtils().c());
                n0 a12 = AbstractC4902a.a(c3507s);
                if (a12 != null) {
                    if (a12 instanceof InterfaceC1337k) {
                        abstractC4845c2 = ((InterfaceC1337k) a12).getDefaultViewModelCreationExtras();
                    } else {
                        abstractC4845c2 = C4843a.f55088b;
                    }
                    T9.d dVar = (T9.d) AbstractC4629a.i(xVar.b(T9.d.class), a12, null, c3187a, abstractC4845c2, c3507s);
                    ContactData prefilledData = addressState.getPrefilledData();
                    if (prefilledData != null && (address = prefilledData.getAddress()) != null) {
                        country = address.getCountry();
                    }
                    C3554b c3554b = new C3554b(diComponent, utils.getDeviceCountry(country));
                    n0 a13 = AbstractC4902a.a(c3507s);
                    if (a13 != null) {
                        if (a13 instanceof InterfaceC1337k) {
                            abstractC4845c3 = ((InterfaceC1337k) a13).getDefaultViewModelCreationExtras();
                        } else {
                            abstractC4845c3 = C4843a.f55088b;
                        }
                        C3553a c3553a = (C3553a) AbstractC4629a.i(xVar.b(C3553a.class), a13, null, c3554b, abstractC4845c3, c3507s);
                        InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(c3280a.f44589I, c3507s, 0);
                        InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(c3280a.f44591K, c3507s, 0);
                        String route = Screen.AddressEdit.INSTANCE.getRoute();
                        boolean h6 = c3507s.h(K5) | c3507s.h(c3280a) | c3507s.f(b8) | c3507s.f(b7) | c3507s.h(dVar) | c3507s.h(c3553a);
                        Object K9 = c3507s.K();
                        if (h6 || K9 == C3498n.f45850a) {
                            l10 = K5;
                            C0473p c0473p = new C0473p(l10, c3280a, b8, b7, dVar, c3553a, 2);
                            c3507s.g0(c0473p);
                            K9 = c0473p;
                        } else {
                            l10 = K5;
                        }
                        l.e(l10, route, null, null, null, null, null, null, (Function1) K9, c3507s, 0);
                        c3507s = c3507s;
                    } else {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                } else {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
            } else {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(addressState, diComponent, onContactDataReady, title, i10, 2);
        }
    }

    public static final Unit a(final L l10, final C3280a c3280a, final O0 o02, final O0 o03, final T9.d dVar, final C3553a c3553a, I NavHost) {
        Intrinsics.d(NavHost, "$this$NavHost");
        ArrayList arrayList = NavHost.f16597j;
        String route = Screen.AddressEdit.INSTANCE.getRoute();
        C4557b c4557b = new C4557b(true, -1858685879, new B(l10, c3280a));
        List<C0977g> emptyList = CollectionsKt.emptyList();
        List emptyList2 = CollectionsKt.emptyList();
        Z z5 = NavHost.f16594g;
        z5.getClass();
        j jVar = new j((i) z5.b(d.A(i.class)), route, c4557b);
        for (C0977g c0977g : emptyList) {
            ((LinkedHashMap) jVar.f16585d).put(c0977g.f16657a, c0977g.f16658b);
        }
        Iterator it = emptyList2.iterator();
        while (it.hasNext()) {
            jVar.b((A) it.next());
        }
        arrayList.add(jVar.a());
        C4557b c4557b2 = new C4557b(true, 490067367, new n() { // from class: g7.a
            @Override // Kj.n
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                int intValue = ((Integer) obj3).intValue();
                return com.checkout.address.ui.navigation.a.a(O0.this, o03, dVar, l10, c3553a, c3280a, (C0983m) obj, (InterfaceC3500o) obj2, intValue);
            }
        });
        List emptyList3 = CollectionsKt.emptyList();
        W3.p pVar = new W3.p((o) z5.b(d.A(o.class)), w.f50902a.b(Screen.CountryPicker.class), new u1.o(), c4557b2);
        Iterator it2 = emptyList3.iterator();
        while (it2.hasNext()) {
            pVar.b((A) it2.next());
        }
        arrayList.add(pVar.a());
        C4557b c4557b3 = new C4557b(true, 182154768, new J9.o(c3280a, c3553a, l10));
        List emptyList4 = CollectionsKt.emptyList();
        W3.p pVar2 = new W3.p((o) z5.b(d.A(o.class)), w.f50902a.b(Screen.StatePicker.class), new u1.o(), c4557b3);
        Iterator it3 = emptyList4.iterator();
        while (it3.hasNext()) {
            pVar2.b((A) it3.next());
        }
        arrayList.add(pVar2.a());
        return Unit.INSTANCE;
    }

    public static final Unit a(L l10, C3280a c3280a, InterfaceC0049s composable, C0983m it, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(composable, "$this$composable");
        Intrinsics.d(it, "it");
        l7.l.a(l10, c3280a, interfaceC3500o, 0);
        return Unit.INSTANCE;
    }

    public static final Unit a(C3553a c3553a, CountryPickerType countryPickerType, C3280a c3280a, Country it) {
        Object value;
        Object value2;
        Object value3;
        Intrinsics.d(it, "it");
        c3553a.getClass();
        H0 h02 = (H0) c3553a.f46165y;
        if (h02.getValue() != it) {
            h02.setValue(it);
            l0 l0Var = c3553a.f46166z;
            do {
                value3 = l0Var.getValue();
            } while (!l0Var.h(value3, C3553a.a(it)));
        }
        int i10 = s.f51340a[countryPickerType.ordinal()];
        if (i10 == 1) {
            c3280a.getClass();
            l0 l0Var2 = c3280a.f44590J;
            do {
                value = l0Var2.getValue();
            } while (!l0Var2.h(value, it));
        } else if (i10 == 2) {
            c3280a.getClass();
            l0 l0Var3 = c3280a.f44588H;
            do {
                value2 = l0Var3.getValue();
            } while (!l0Var3.h(value2, it));
            c3280a.a(AddressField.Companion.Name.State, "");
            c3280a.a(AddressField.Companion.Name.Zip, "");
        } else {
            throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    public static final Unit a(C3280a c3280a, State state) {
        Intrinsics.d(state, "state");
        c3280a.getClass();
        c3280a.a(AddressField.Companion.Name.State, state.getDisplayName());
        ((H0) c3280a.f44593M).setValue(state);
        return Unit.INSTANCE;
    }

    public static final Unit a(O0 o02, O0 o03, T9.d dVar, L l10, C3553a c3553a, C3280a c3280a, C0983m backStackEntry, InterfaceC3500o interfaceC3500o, int i10) {
        Country country;
        Intrinsics.d(backStackEntry, "backStackEntry");
        Bundle a2 = backStackEntry.a();
        if (a2 == null) {
            a2 = new Bundle();
        }
        Map y6 = y.y(backStackEntry.f16670b.f16578e);
        LinkedHashMap linkedHashMap = new LinkedHashMap(z.l(y6.size()));
        for (Map.Entry entry : y6.entrySet()) {
            linkedHashMap.put(entry.getKey(), ((C0978h) entry.getValue()).f16659a);
        }
        CountryPickerType type = ((Screen.CountryPicker) X3.d.b(Screen.CountryPicker.Companion.serializer(), a2, linkedHashMap)).getType();
        int i11 = s.f51340a[type.ordinal()];
        if (i11 == 1) {
            country = (Country) o02.getValue();
        } else if (i11 == 2) {
            country = (Country) o03.getValue();
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Country country2 = country;
        C3507s c3507s = (C3507s) interfaceC3500o;
        boolean h6 = c3507s.h(c3553a) | c3507s.d(type.ordinal()) | c3507s.h(c3280a);
        Object K5 = c3507s.K();
        if (h6 || K5 == C3498n.f45850a) {
            K5 = new C0124a(c3553a, type, c3280a, 16);
            c3507s.g0(K5);
        }
        Lazy lazy = T9.d.f15713D;
        Ol.d.a(dVar, l10, type, country2, (Function1) K5, c3507s, 8);
        return Unit.INSTANCE;
    }
}
