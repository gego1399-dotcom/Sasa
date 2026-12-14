package com.checkout.address.utils;

import O8.a;
import com.checkout.components.interfaces.model.contact.Address;
import com.talabat.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/checkout/address/utils/Utils;", "", "<init>", "()V", "LO8/a;", "resourceProvider", "", "isStandalone", "isAddressEmpty", "", "getLabelText", "(LO8/a;ZZ)Ljava/lang/String;", "Lcom/checkout/components/interfaces/model/contact/Address;", "address", "getFormTitle$address_standardRelease", "(LO8/a;Lcom/checkout/components/interfaces/model/contact/Address;)Ljava/lang/String;", "getFormTitle", "address_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class Utils {
    public static final int $stable = 0;
    public static final Utils INSTANCE = new Utils();

    private Utils() {
    }

    public final String getFormTitle$address_standardRelease(a resourceProvider, Address address) {
        Intrinsics.d(resourceProvider, "resourceProvider");
        String addressLine1 = address != null ? address.getAddressLine1() : null;
        return resourceProvider.a((addressLine1 == null || addressLine1.length() == 0) ? R.string.cko_form_add_address : R.string.cko_address_edit_address);
    }

    public final String getLabelText(a resourceProvider, boolean isStandalone, boolean isAddressEmpty) {
        Intrinsics.d(resourceProvider, "resourceProvider");
        return resourceProvider.a(isStandalone ? isAddressEmpty ? R.string.cko_form_add_address : R.string.cko_form_address : isAddressEmpty ? R.string.cko_address_billing_add : R.string.cko_form_billing_address);
    }
}
