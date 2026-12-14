package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.payment.BrandConfig;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public class AfterpayPacificConfig implements Parcelable, BrandConfig {
    public static final Parcelable.Creator<AfterpayPacificConfig> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39272a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39273b;

    /* renamed from: c, reason: collision with root package name */
    private final Locale f39274c;

    /* renamed from: d, reason: collision with root package name */
    private final Locale f39275d;

    public class a implements Parcelable.Creator<AfterpayPacificConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AfterpayPacificConfig createFromParcel(Parcel parcel) {
            return new AfterpayPacificConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AfterpayPacificConfig[] newArray(int i10) {
            return new AfterpayPacificConfig[i10];
        }
    }

    public AfterpayPacificConfig(String str, String str2, Locale locale, Locale locale2) {
        this.f39272a = str;
        this.f39273b = str2;
        this.f39274c = locale;
        this.f39275d = locale2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException a() {
        return new IllegalArgumentException("The maximumAmount is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException b() {
        return new IllegalArgumentException("The locale is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException c() {
        return new IllegalArgumentException("The consumerLocale is null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AfterpayPacificConfig afterpayPacificConfig = (AfterpayPacificConfig) obj;
            if (Objects.equals(this.f39272a, afterpayPacificConfig.f39272a) && Objects.equals(this.f39273b, afterpayPacificConfig.f39273b) && Objects.equals(this.f39274c, afterpayPacificConfig.f39274c) && Objects.equals(this.f39275d, afterpayPacificConfig.f39275d)) {
                return true;
            }
        }
        return false;
    }

    public Locale getConsumerLocale() {
        return this.f39275d;
    }

    public Locale getLocale() {
        return this.f39274c;
    }

    public String getMaximumAmount() {
        return this.f39273b;
    }

    public String getMinimumAmount() {
        return this.f39272a;
    }

    @Override // com.oppwa.mobile.connect.payment.BrandConfig
    public String getPaymentBrand() {
        return CheckoutConstants.PaymentBrands.AFTERPAY_PACIFIC;
    }

    public int hashCode() {
        return Objects.hash(this.f39272a, this.f39273b, this.f39274c, this.f39275d);
    }

    public String toString() {
        return "AfterpayPacificConfig{minimumAmount='" + this.f39272a + "', maximumAmount='" + this.f39273b + "', locale=" + this.f39274c + ", consumerLocale=" + this.f39275d + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39272a);
        parcel.writeString(this.f39273b);
        parcel.writeString(this.f39274c.toLanguageTag());
        parcel.writeString(this.f39275d.toLanguageTag());
    }

    public AfterpayPacificConfig(Parcel parcel) {
        this.f39272a = parcel.readString();
        this.f39273b = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new b(0));
        this.f39274c = Locale.forLanguageTag((String) Optional.ofNullable(parcel.readString()).orElseThrow(new b(1)));
        this.f39275d = Locale.forLanguageTag((String) Optional.ofNullable(parcel.readString()).orElseThrow(new b(2)));
    }
}
