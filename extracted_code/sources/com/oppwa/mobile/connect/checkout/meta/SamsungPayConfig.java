package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;
import com.samsung.android.sdk.samsungpay.v2.payment.CardInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.CustomSheetPaymentInfo;
import com.samsung.android.sdk.samsungpay.v2.payment.sheet.CustomSheet;
import java.util.Objects;

/* loaded from: classes4.dex */
public class SamsungPayConfig implements Parcelable {
    public static final Parcelable.Creator<SamsungPayConfig> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39356a;

    /* renamed from: b, reason: collision with root package name */
    private final com.oppwa.mobile.connect.checkout.meta.a f39357b;

    /* renamed from: c, reason: collision with root package name */
    private CardInfoUpdateListener f39358c;

    public interface CardInfoUpdateListener extends Parcelable {
        void onCardInfoUpdated(CardInfo cardInfo, CustomSheet customSheet);
    }

    public class a implements Parcelable.Creator<SamsungPayConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SamsungPayConfig createFromParcel(Parcel parcel) {
            return new SamsungPayConfig(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SamsungPayConfig[] newArray(int i10) {
            return new SamsungPayConfig[i10];
        }
    }

    public /* synthetic */ SamsungPayConfig(Parcel parcel, a aVar) {
        this(parcel);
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
            SamsungPayConfig samsungPayConfig = (SamsungPayConfig) obj;
            if (this.f39356a.equals(samsungPayConfig.f39356a) && this.f39357b.equals(samsungPayConfig.f39357b)) {
                return true;
            }
        }
        return false;
    }

    public CardInfoUpdateListener getCardInfoUpdateListener() {
        return this.f39358c;
    }

    public CustomSheetPaymentInfo getCustomSheetPaymentInfo() {
        return this.f39357b.f();
    }

    public String getServiceId() {
        return this.f39356a;
    }

    public int hashCode() {
        return Objects.hash(this.f39356a, this.f39357b);
    }

    public SamsungPayConfig setCardInfoUpdateListener(CardInfoUpdateListener cardInfoUpdateListener) {
        this.f39358c = cardInfoUpdateListener;
        return this;
    }

    public String toString() {
        return "SamsungPayConfig{serviceId='" + this.f39356a + "', customSheetPaymentInfo=" + this.f39357b + ", cardInfoUpdateListener=" + this.f39358c + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39356a);
        parcel.writeParcelable(this.f39357b.f(), 0);
        parcel.writeParcelable(this.f39358c, 0);
    }

    public SamsungPayConfig(String str, CustomSheetPaymentInfo customSheetPaymentInfo) {
        this.f39356a = str;
        this.f39357b = new com.oppwa.mobile.connect.checkout.meta.a(customSheetPaymentInfo);
    }

    private SamsungPayConfig(Parcel parcel) {
        this.f39356a = parcel.readString();
        this.f39357b = new com.oppwa.mobile.connect.checkout.meta.a(parcel.readParcelable(CustomSheetPaymentInfo.class.getClassLoader()));
        this.f39358c = (CardInfoUpdateListener) parcel.readParcelable(CardInfoUpdateListener.class.getClassLoader());
    }
}
