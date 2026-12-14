package c6;

import com.checkout.address.ui.navigation.Screen;
import com.checkout.components.interfaces.model.CardSchemeName;
import com.checkout.components.interfaces.model.CardTypeName;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import d0.AbstractC2826k;
import f.AbstractC3228d;
import h0.C;
import h0.P0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;

/* renamed from: c6.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1595h implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23583a;

    public /* synthetic */ C1595h(int i10) {
        this.f23583a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        List a2;
        List a10;
        KSerializer a11;
        KSerializer a12;
        KSerializer b7;
        KSerializer a13;
        int i10 = 5;
        switch (this.f23583a) {
            case 4:
                a2 = CardSchemeName.Companion.a();
                break;
            case 5:
                a10 = CardTypeName.Companion.a();
                break;
            case 6:
                P0 p02 = AbstractC2826k.f41573a;
                break;
            case 13:
                C c2 = AbstractC3228d.f44260a;
                break;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                a11 = Screen.a();
                break;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                a12 = Screen.AddressEdit.a();
                break;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                b7 = Screen.CountryPicker.b();
                break;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                a13 = Screen.StatePicker.a();
                break;
        }
        return Unit.INSTANCE;
    }
}
