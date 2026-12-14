package com.oppwa.mobile.connect.payment.amazonpay;

import Ag.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.payment.BrandConfig;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public class AmazonPayConfig implements Parcelable, BrandConfig {
    public static final Parcelable.Creator<AmazonPayConfig> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final AmazonPayRegion f39680a;

    public enum AmazonPayRegion implements Parcelable {
        US("en_US"),
        DE("de_DE"),
        UK("en_GB"),
        FR("fr_FR"),
        IT("it_IT"),
        ES("es_ES"),
        JP("ja_JP");

        public static final Parcelable.Creator<AmazonPayRegion> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        private final String f39682a;

        public class a implements Parcelable.Creator<AmazonPayRegion> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AmazonPayRegion createFromParcel(Parcel parcel) {
                return AmazonPayRegion.values()[parcel.readInt()];
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public AmazonPayRegion[] newArray(int i10) {
                return new AmazonPayRegion[i10];
            }
        }

        AmazonPayRegion(String str) {
            this.f39682a = str;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String getLanguageCode() {
            return this.f39682a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(ordinal());
        }
    }

    public class a implements Parcelable.Creator<AmazonPayConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AmazonPayConfig createFromParcel(Parcel parcel) {
            return new AmazonPayConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AmazonPayConfig[] newArray(int i10) {
            return new AmazonPayConfig[i10];
        }
    }

    public AmazonPayConfig(AmazonPayRegion amazonPayRegion) {
        this.f39680a = amazonPayRegion;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException a() {
        return new IllegalArgumentException("The region is null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f39680a == ((AmazonPayConfig) obj).f39680a;
    }

    @Override // com.oppwa.mobile.connect.payment.BrandConfig
    public String getPaymentBrand() {
        return CheckoutConstants.PaymentBrands.AMAZONPAY;
    }

    public AmazonPayRegion getRegion() {
        return this.f39680a;
    }

    public int hashCode() {
        return Objects.hash(this.f39680a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f39680a, 0);
    }

    public AmazonPayConfig(Parcel parcel) {
        this.f39680a = (AmazonPayRegion) Optional.ofNullable((AmazonPayRegion) parcel.readParcelable(AmazonPayRegion.class.getClassLoader())).orElseThrow(new c(28));
    }
}
