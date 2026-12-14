package R7;

import O7.g;
import com.checkout.components.card.operations.tokenisation.network.model.ConsumerWallet;
import com.checkout.components.card.operations.tokenisation.network.model.TokenRequest;
import com.checkout.components.interfaces.model.BillingAddressNetworkEntity;
import com.checkout.components.interfaces.model.DisplayCvvConfiguration;
import com.checkout.components.interfaces.model.PhoneNetworkEntity;
import com.checkout.components.interfaces.model.contact.Address;
import com.checkout.components.interfaces.model.contact.ContactData;
import com.checkout.components.interfaces.model.contact.Phone;
import com.checkout.components.ui.model.CardScheme;
import com.talabat.R;
import gl.l0;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import u7.C4907a;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Regex f13785a = new Regex("[\r\n]+");

    public static final boolean a(g gVar) {
        Intrinsics.d(gVar, "<this>");
        if (!((Boolean) gVar.f11198l.getValue()).booleanValue() || !((Boolean) gVar.f11199o.getValue()).booleanValue()) {
            return true;
        }
        boolean booleanValue = ((Boolean) gVar.f11200p.getValue()).booleanValue();
        boolean booleanValue2 = ((Boolean) gVar.f11201q.getValue()).booleanValue();
        DisplayCvvConfiguration a2 = gVar.a();
        if (a2 == null) {
            a2 = DisplayCvvConfiguration.SHOW;
        }
        return (((a2 != DisplayCvvConfiguration.SHOW && !booleanValue2) || booleanValue) && ((Boolean) gVar.f11202r.getValue()).booleanValue() && ((Boolean) gVar.n.getValue()).booleanValue()) ? false : true;
    }

    public static final String b(CardScheme cardScheme, O8.a resourceProvider) {
        Intrinsics.d(cardScheme, "<this>");
        Intrinsics.d(resourceProvider, "resourceProvider");
        return cardScheme != CardScheme.UNKNOWN ? resourceProvider.b(R.string.cko_card_number_not_supported, cardScheme.name()) : resourceProvider.b(R.string.cko_card_number_not_supported, resourceProvider.a(R.string.cko_card));
    }

    public static final String c(String str) {
        CharSequence charSequence;
        CharSequence charSequence2;
        Intrinsics.d(str, "<this>");
        char[] cArr = {'\r', '\n'};
        int length = str.length();
        int i10 = 0;
        while (true) {
            charSequence = "";
            if (i10 >= length) {
                charSequence2 = "";
                break;
            }
            if (!ArraysKt.q(cArr, str.charAt(i10))) {
                charSequence2 = str.subSequence(i10, str.length());
                break;
            }
            i10++;
        }
        String obj = charSequence2.toString();
        char[] cArr2 = {'\r', '\n'};
        Intrinsics.d(obj, "<this>");
        int length2 = obj.length() - 1;
        if (length2 >= 0) {
            while (true) {
                int i11 = length2 - 1;
                if (!ArraysKt.q(cArr2, obj.charAt(length2))) {
                    charSequence = obj.subSequence(0, length2 + 1);
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length2 = i11;
            }
        }
        String d7 = f13785a.d(charSequence.toString(), " ");
        StringBuilder sb2 = new StringBuilder();
        int length3 = d7.length();
        for (int i12 = 0; i12 < length3; i12++) {
            char charAt = d7.charAt(i12);
            if (!Character.isDigit(charAt)) {
                sb2.append(charAt);
            }
        }
        return sb2.toString();
    }

    public static final TokenRequest d(g gVar, Boolean bool) {
        Phone phone;
        Address address;
        Intrinsics.d(gVar, "<this>");
        l0 l0Var = gVar.f11194h;
        String str = (String) gVar.f11191e.getValue();
        Intrinsics.d(str, "<this>");
        int length = str.length();
        C4907a c4907a = length == 3 ? new C4907a(Integer.parseInt(String.valueOf(str.charAt(0))), Integer.parseInt(StringsKt.V1(new Qj.g(1, 2, 1), str)) + 2000) : length == 4 ? new C4907a(Integer.parseInt(StringsKt.V1(new Qj.g(0, 1, 1), str)), Integer.parseInt(StringsKt.V1(new Qj.g(2, 3, 1), str)) + 2000) : new C4907a(0, 0);
        String str2 = (String) gVar.f11190d.getValue();
        String str3 = (String) gVar.f11197k.getValue();
        String str4 = (String) gVar.f11196j.getValue();
        ContactData contactData = (ContactData) l0Var.getValue();
        BillingAddressNetworkEntity billingAddressNetworkEntity = (contactData == null || (address = contactData.getAddress()) == null) ? null : new BillingAddressNetworkEntity(address.getAddressLine1(), address.getAddressLine2(), address.getCity(), address.getState(), address.getZip(), address.getCountry().getIso3166Alpha2());
        ContactData contactData2 = (ContactData) l0Var.getValue();
        return new TokenRequest("card", str2, c4907a.f55388a, c4907a.f55389b, str3, str4, billingAddressNetworkEntity, (contactData2 == null || (phone = contactData2.getPhone()) == null) ? null : new PhoneNetworkEntity(phone.getCountry().getDialingCode(), phone.getNumber()), bool != null ? new ConsumerWallet(bool.booleanValue(), null, 2, null) : null);
    }
}
