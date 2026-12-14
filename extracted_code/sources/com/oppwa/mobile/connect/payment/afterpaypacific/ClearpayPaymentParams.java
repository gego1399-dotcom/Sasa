package com.oppwa.mobile.connect.payment.afterpaypacific;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.exception.PaymentException;

/* loaded from: classes4.dex */
public class ClearpayPaymentParams extends AfterpayPacificPaymentParams {
    public static final Parcelable.Creator<ClearpayPaymentParams> CREATOR = new a();

    public class a implements Parcelable.Creator<ClearpayPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClearpayPaymentParams createFromParcel(Parcel parcel) {
            return new ClearpayPaymentParams(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClearpayPaymentParams[] newArray(int i10) {
            return new ClearpayPaymentParams[i10];
        }
    }

    public ClearpayPaymentParams(String str) throws PaymentException {
        super(str, CheckoutConstants.PaymentBrands.CLEARPAY);
    }

    public ClearpayPaymentParams(Parcel parcel) {
        super(parcel);
    }
}
