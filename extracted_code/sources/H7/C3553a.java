package h7;

import V9.h;
import W9.g;
import W9.p;
import W9.q;
import Z9.c;
import Z9.f;
import aa.C1136b;
import aa.C1138d;
import androidx.compose.runtime.d;
import ba.AbstractC1512e;
import com.checkout.address.model.State;
import com.checkout.address.model.StatePickerStyle;
import com.checkout.address.model.StatePickerViewState;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.ui.utils.extensions.Utils;
import com.deliveryhero.perseus.e;
import gh.C3377a;
import gl.a0;
import gl.l0;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: h7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3553a extends AbstractC1512e {

    /* renamed from: D, reason: collision with root package name */
    public static final Lazy f46159D = LazyKt.lazy(new C3377a(3));

    /* renamed from: E, reason: collision with root package name */
    public static final Lazy f46160E = LazyKt.lazy(new C3377a(4));

    /* renamed from: F, reason: collision with root package name */
    public static final Lazy f46161F = LazyKt.lazy(new C3377a(5));

    /* renamed from: A, reason: collision with root package name */
    public final StatePickerViewState f46162A;

    /* renamed from: B, reason: collision with root package name */
    public final l0 f46163B;

    /* renamed from: C, reason: collision with root package name */
    public final long f46164C;

    /* renamed from: y, reason: collision with root package name */
    public final InterfaceC3475b0 f46165y;

    /* renamed from: z, reason: collision with root package name */
    public final l0 f46166z;

    public C3553a(L8.a inputFieldStateMapper, L8.a inputFieldStyleMapper, L8.a textLabelStyleMapper, h textLabelStateMapper, StatePickerStyle statePickerStyle, Country country) {
        Intrinsics.d(inputFieldStateMapper, "inputFieldStateMapper");
        Intrinsics.d(inputFieldStyleMapper, "inputFieldStyleMapper");
        Intrinsics.d(textLabelStyleMapper, "textLabelStyleMapper");
        Intrinsics.d(textLabelStateMapper, "textLabelStateMapper");
        this.f46165y = d.j(country);
        l0 c2 = a0.c(a(country));
        this.f46166z = c2;
        f searchFieldStyle = statePickerStyle.getSearchFieldStyle();
        c cVar = statePickerStyle.getSearchFieldStyle().f19214j;
        StatePickerStyle copy$default = StatePickerStyle.copy$default(statePickerStyle, null, null, f.a(searchFieldStyle, null, null, cVar != null ? c.a(cVar, null, null, null, null, new e(8, this), null, 191) : null, 15871), null, null, null, 0L, 0L, 0L, 507, null);
        C1136b c1136b = (C1136b) inputFieldStyleMapper.a(copy$default.getSearchFieldStyle());
        g gVar = new g((Y9.b) inputFieldStateMapper.a(copy$default.getSearchFieldStyle()), C1136b.a(c1136b, androidx.compose.foundation.layout.b.f(c1136b.f19864a, 16, 12), null, null, null, 32766));
        p pVar = new p((C1138d) textLabelStyleMapper.a(statePickerStyle.getTopAppBarViewStyle().f17851a), h.b(statePickerStyle.getTopAppBarViewStyle().f17851a));
        C1138d c1138d = (C1138d) textLabelStyleMapper.a(copy$default.getNameStyle());
        C1138d c1138d2 = (C1138d) textLabelStyleMapper.a(copy$default.getIsoCodeStyle());
        p pVar2 = new p((C1138d) textLabelStyleMapper.a(copy$default.getNotFoundViewTitleStyle()), h.b(copy$default.getNotFoundViewTitleStyle()));
        p pVar3 = new p((C1138d) textLabelStyleMapper.a(copy$default.getNotFoundViewSubtitleStyle()), h.b(copy$default.getNotFoundViewSubtitleStyle()));
        q topAppBarViewStyle = copy$default.getTopAppBarViewStyle();
        Utils utils = Utils.INSTANCE;
        StatePickerViewState statePickerViewState = new StatePickerViewState(c1138d, c1138d2, gVar, pVar, pVar2, pVar3, topAppBarViewStyle, utils.m15toComposeColorvNxB06k(copy$default.getContainerColor()), utils.m15toComposeColorvNxB06k(copy$default.getSelectedRadioButtonColor()), utils.m15toComposeColorvNxB06k(copy$default.getUnSelectedRadioButtonColor()), null);
        this.f46162A = statePickerViewState;
        this.f46163B = c2;
        this.f46164C = statePickerViewState.mo4getContainerColor0d7_KjU();
    }

    public static List a(Country country) {
        int i10 = country == null ? -1 : l7.f.f51303a[country.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? CollectionsKt.emptyList() : (Dj.a) f46161F.getValue() : (Dj.a) f46160E.getValue() : (Dj.a) f46159D.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    public final void c(String query) {
        l0 l0Var;
        Object value;
        Object a2;
        Intrinsics.d(query, "query");
        this.f46162A.getSearchField().f17832a.f18689a.setValue(query);
        do {
            l0Var = this.f46166z;
            value = l0Var.getValue();
            boolean G1 = StringsKt.G1(query);
            InterfaceC3475b0 interfaceC3475b0 = this.f46165y;
            if (G1 || query.length() == 0) {
                a2 = a((Country) ((H0) interfaceC3475b0).getValue());
            } else {
                List a10 = a((Country) ((H0) interfaceC3475b0).getValue());
                a2 = new ArrayList();
                for (Object obj : a10) {
                    State state = (State) obj;
                    if (kotlin.text.p.m1(state.getCode(), query, true) || kotlin.text.p.m1(state.getDisplayName(), query, true)) {
                        a2.add(obj);
                    }
                }
            }
        } while (!l0Var.h(value, a2));
    }
}
