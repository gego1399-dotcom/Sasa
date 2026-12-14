package f7;

import V9.h;
import W9.p;
import Y9.c;
import Z9.g;
import aa.C1137c;
import aa.C1138d;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import com.checkout.address.di.AddressDIComponent;
import com.checkout.address.model.AddressEditScreenStyle;
import com.checkout.address.model.AddressEditState;
import com.checkout.address.model.ButtonViewItem;
import com.checkout.address.model.validation.contract.AddressValidator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class b implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final AddressEditState f44596a;

    /* renamed from: b, reason: collision with root package name */
    public final AddressDIComponent f44597b;

    /* renamed from: c, reason: collision with root package name */
    public final AddressEditScreenStyle f44598c;

    /* renamed from: d, reason: collision with root package name */
    public final AddressValidator f44599d;

    /* renamed from: e, reason: collision with root package name */
    public final Function1 f44600e;

    public b(AddressEditState addressEditState, AddressDIComponent addressDIComponent, AddressEditScreenStyle addressEditScreenStyle, AddressValidator addressValidator, Function1 function1) {
        Intrinsics.d(addressValidator, "addressValidator");
        this.f44596a = addressEditState;
        this.f44597b = addressDIComponent;
        this.f44598c = addressEditScreenStyle;
        this.f44599d = addressValidator;
        this.f44600e = function1;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(C3280a.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        AddressDIComponent addressDIComponent = this.f44597b;
        h textLabelStateMapper = addressDIComponent.textLabelStateMapper();
        AddressEditScreenStyle addressEditScreenStyle = this.f44598c;
        g gVar = addressEditScreenStyle.getTopAppBarViewStyle().f17851a;
        textLabelStateMapper.getClass();
        p pVar = new p((C1138d) addressDIComponent.textLabelViewStyleMapper().a(addressEditScreenStyle.getTopAppBarViewStyle().f17851a), h.b(gVar));
        ButtonViewItem buttonViewItem = new ButtonViewItem((C1137c) addressDIComponent.buttonStyleMapper().a(addressEditScreenStyle.getButtonStyle()), (c) addressDIComponent.buttonStateMapper().a(addressEditScreenStyle.getButtonStyle()));
        return new C3280a(this.f44596a, addressDIComponent.addressFieldMapper(), buttonViewItem, pVar, this.f44599d, this.f44600e, addressDIComponent.isRTL(), addressEditScreenStyle);
    }
}
