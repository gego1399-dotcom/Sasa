package h7;

import V9.h;
import W9.c;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import com.checkout.address.di.AddressDIComponent;
import com.checkout.address.model.StatePickerStyle;
import com.checkout.components.interfaces.model.contact.Country;
import com.talabat.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: h7.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3554b implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final AddressDIComponent f46167a;

    /* renamed from: b, reason: collision with root package name */
    public final Country f46168b;

    public C3554b(AddressDIComponent addressDIComponent, Country country) {
        this.f46167a = addressDIComponent;
        this.f46168b = country;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(C3553a.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        AddressDIComponent addressDIComponent = this.f46167a;
        L8.a inputFieldStateMapper = addressDIComponent.inputFieldStateMapper();
        L8.a inputFieldStyleMapper = addressDIComponent.inputFieldStyleMapper();
        L8.a textLabelViewStyleMapper = addressDIComponent.textLabelViewStyleMapper();
        h textLabelStateMapper = addressDIComponent.textLabelStateMapper();
        j7.b styleUtils = addressDIComponent.styleUtils();
        c c2 = styleUtils.f49944c.c();
        return new C3553a(inputFieldStateMapper, inputFieldStyleMapper, textLabelViewStyleMapper, textLabelStateMapper, new StatePickerStyle(c2.f17800k, c2.f17801l, c2.n, c2.f17802o, c2.f17803p, styleUtils.f49945d.a(styleUtils.f49942a.a(R.string.cko_address_select_state)), c2.f17805r, c2.f17806s, c2.f17807t), this.f46168b);
    }
}
