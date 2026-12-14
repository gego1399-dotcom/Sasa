package j7;

import com.checkout.address.model.AddressFieldItem;
import com.checkout.components.interfaces.model.AddressField;
import com.checkout.components.interfaces.model.contact.Country;
import gh.C3377a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* renamed from: j7.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3928a {

    /* renamed from: a, reason: collision with root package name */
    public static final Lazy f49940a = LazyKt.lazy(new C3377a(19));

    /* renamed from: b, reason: collision with root package name */
    public static final Country f49941b = Country.UNITED_STATES_OF_AMERICA;

    public static final String a(Map map, AddressField.Companion.Name name) {
        AddressFieldItem addressFieldItem = (AddressFieldItem) map.get(name);
        if (addressFieldItem == null) {
            return null;
        }
        Object value = addressFieldItem.getState().f18687a.f18689a.getValue();
        return (String) (StringsKt.G1((String) value) ? null : value);
    }

    public static final void b(Map map, AddressField.Companion.Name name, String str) {
        AddressFieldItem addressFieldItem;
        if (str == null || StringsKt.G1(str) || (addressFieldItem = (AddressFieldItem) map.get(name)) == null) {
            return;
        }
        addressFieldItem.getState().f18687a.f18689a.setValue(str);
    }
}
