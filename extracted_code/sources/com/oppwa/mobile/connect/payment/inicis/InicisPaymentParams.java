package com.oppwa.mobile.connect.payment.inicis;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.exception.PaymentException;
import com.oppwa.mobile.connect.payment.PaymentParams;
import java.util.Map;

/* loaded from: classes4.dex */
public class InicisPaymentParams extends PaymentParams {
    public static final Parcelable.Creator<InicisPaymentParams> CREATOR = new a();

    public class a implements Parcelable.Creator<InicisPaymentParams> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InicisPaymentParams createFromParcel(Parcel parcel) {
            return new InicisPaymentParams(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InicisPaymentParams[] newArray(int i10) {
            return new InicisPaymentParams[i10];
        }
    }

    public /* synthetic */ InicisPaymentParams(Parcel parcel, a aVar) {
        this(parcel);
    }

    @Override // com.oppwa.mobile.connect.payment.PaymentParams
    public Map<String, String> getParamsForRequest() {
        Map<String, String> paramsForRequest = super.getParamsForRequest();
        paramsForRequest.put("customParameters[SHOPPER_isMobile]", "true");
        return paramsForRequest;
    }

    public InicisPaymentParams(String str, String str2) throws PaymentException {
        super(str, str2);
    }

    private InicisPaymentParams(Parcel parcel) {
        super(parcel);
    }
}
