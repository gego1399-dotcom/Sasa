package e7;

import T9.d;
import W9.c;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import com.checkout.address.di.AddressDIComponent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3187a implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final AddressDIComponent f43996a;

    /* renamed from: b, reason: collision with root package name */
    public final c f43997b;

    static {
        int i10 = c.u;
    }

    public C3187a(AddressDIComponent addressDIComponent, c cVar) {
        this.f43996a = addressDIComponent;
        this.f43997b = cVar;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(d.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        AddressDIComponent addressDIComponent = this.f43996a;
        return new d(addressDIComponent.inputFieldStateMapper(), addressDIComponent.inputFieldStyleMapper(), addressDIComponent.textLabelViewStyleMapper(), addressDIComponent.textLabelStateMapper(), this.f43997b, addressDIComponent.isRTL(), (List) d.f15713D.getValue());
    }
}
