package l7;

import com.checkout.address.model.AddressFieldItem;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.interfaces.model.contact.Country;
import com.checkout.components.ui.utils.extensions.Utils;
import f7.C3280a;
import gl.InterfaceC3448j;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3280a f51339a;

    public r(C3280a c3280a) {
        this.f51339a = c3280a;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        Country country = (Country) obj;
        C3280a c3280a = this.f51339a;
        Object obj2 = ((Map) c3280a.f44585E.getValue()).get(AddressField.Companion.Name.Phone);
        AddressFieldItem.Phone phone = obj2 instanceof AddressFieldItem.Phone ? (AddressFieldItem.Phone) obj2 : null;
        if (phone != null) {
            phone.getCountryState().f18687a.f18689a.setValue(Utils.buildPhoneCountryText$default(Utils.INSTANCE, country, c3280a.f44583C, false, null, 12, null));
        }
        return Unit.INSTANCE;
    }
}
