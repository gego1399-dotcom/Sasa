package da;

import com.checkout.components.interfaces.localisation.ComponentTranslationKey;
import com.talabat.R;

/* renamed from: da.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2877a extends O8.a {
    @Override // O8.a
    public final ComponentTranslationKey c(int i10) {
        if (i10 == R.string.cko_form_search) {
            return ComponentTranslationKey.FormSearch;
        }
        if (i10 == R.string.cko_form_no_matches_found) {
            return ComponentTranslationKey.FormNoMatchesFound;
        }
        if (i10 == R.string.cko_form_try_searching_with_another_term) {
            return ComponentTranslationKey.FormTrySearchingWithAnotherTerm;
        }
        if (i10 == R.string.cko_address_country_select) {
            return ComponentTranslationKey.AddressCountrySelect;
        }
        return null;
    }
}
