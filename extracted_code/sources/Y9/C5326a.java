package y9;

import T9.d;
import androidx.lifecycle.f0;
import androidx.lifecycle.i0;
import com.checkout.components.rememberme.di.DiComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5326a implements i0 {

    /* renamed from: a, reason: collision with root package name */
    public final DiComponent f58363a;

    public C5326a(DiComponent di2) {
        Intrinsics.d(di2, "di");
        this.f58363a = di2;
    }

    @Override // androidx.lifecycle.i0
    public final f0 create(Class modelClass) {
        Intrinsics.d(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(d.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        DiComponent diComponent = this.f58363a;
        return new d(diComponent.inputFieldStateMapper(), diComponent.inputFieldStyleMapper(), diComponent.textLabelViewStyleMapper(), diComponent.textLabelStateMapper(), diComponent.countryPickerStyleUtils().c(), diComponent.isRTL(), P9.a.f12400a);
    }
}
