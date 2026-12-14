package com.oppwa.mobile.connect.payment.processor.cashapppay;

import Ag.c;
import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public class CashAppPayConfig extends AfterpayPacificConfig {
    public static final Parcelable.Creator<CashAppPayConfig> CREATOR = new a();

    /* renamed from: e, reason: collision with root package name */
    private final String f39773e;

    public class a implements Parcelable.Creator<CashAppPayConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CashAppPayConfig createFromParcel(Parcel parcel) {
            return new CashAppPayConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CashAppPayConfig[] newArray(int i10) {
            return new CashAppPayConfig[i10];
        }
    }

    public CashAppPayConfig(String str, String str2, Locale locale, Locale locale2, String str3) {
        super(str, str2, locale, locale2);
        this.f39773e = str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException a() {
        return new IllegalArgumentException("The currencyCode is null");
    }

    @Override // com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CashAppPayConfig) && super.equals(obj)) {
            return Objects.equals(this.f39773e, ((CashAppPayConfig) obj).f39773e);
        }
        return false;
    }

    public String getCurrencyCode() {
        return this.f39773e;
    }

    @Override // com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig, com.oppwa.mobile.connect.payment.BrandConfig
    public String getPaymentBrand() {
        return CheckoutConstants.PaymentBrands.CASH_APP_PAY;
    }

    @Override // com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig
    public int hashCode() {
        return Objects.hash(Integer.valueOf(super.hashCode()), this.f39773e);
    }

    @Override // com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CashAppPayConfig{minimumAmount='");
        sb2.append(getMinimumAmount());
        sb2.append("', maximumAmount='");
        sb2.append(getMaximumAmount());
        sb2.append("', locale=");
        sb2.append(getLocale());
        sb2.append(", consumerLocale=");
        sb2.append(getConsumerLocale());
        sb2.append(", currencyCode=");
        return C.s(sb2, this.f39773e, '}');
    }

    @Override // com.oppwa.mobile.connect.checkout.meta.AfterpayPacificConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        super.writeToParcel(parcel, i10);
        parcel.writeString(this.f39773e);
    }

    public CashAppPayConfig(Parcel parcel) {
        super(parcel);
        this.f39773e = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new c(29));
    }
}
