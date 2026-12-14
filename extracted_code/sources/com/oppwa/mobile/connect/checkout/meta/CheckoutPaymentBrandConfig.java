package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import com.oppwa.mobile.connect.payment.BrandConfig;
import com.oppwa.mobile.connect.payment.processor.cashapppay.CashAppPayConfig;
import com.oppwa.mobile.connect.utils.ParcelUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(bv = {}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u001f\b\u0002\u0012\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\u0013\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0004H\u0016R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/oppwa/mobile/connect/checkout/meta/CheckoutPaymentBrandConfig;", "Landroid/os/Parcelable;", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayConfig;", "getCashAppPayConfig", "", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "", "writeToParcel", "", "toString", "", "other", "", "equals", "hashCode", "", "Lcom/oppwa/mobile/connect/payment/BrandConfig;", "a", "Ljava/util/Map;", "brandConfigMap", "<init>", "(Ljava/util/Map;)V", "CREATOR", "Builder", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class CheckoutPaymentBrandConfig implements Parcelable {

    /* renamed from: CREATOR, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final Map<String, BrandConfig> brandConfigMap;

    @Metadata(bv = {}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002J\u0006\u0010\u0006\u001a\u00020\u0005R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/oppwa/mobile/connect/checkout/meta/CheckoutPaymentBrandConfig$Builder;", "", "Lcom/oppwa/mobile/connect/payment/processor/cashapppay/CashAppPayConfig;", "cashAppPayConfig", "setCashAppPayConfig", "Lcom/oppwa/mobile/connect/checkout/meta/CheckoutPaymentBrandConfig;", "build", "", "", "Lcom/oppwa/mobile/connect/payment/BrandConfig;", "a", "Ljava/util/Map;", "brandConfigMap", "<init>", "()V", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1})
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name and from kotlin metadata */
        private final Map<String, BrandConfig> brandConfigMap = new LinkedHashMap();

        public final CheckoutPaymentBrandConfig build() {
            return new CheckoutPaymentBrandConfig(this.brandConfigMap, null);
        }

        public final Builder setCashAppPayConfig(CashAppPayConfig cashAppPayConfig) {
            Intrinsics.d(cashAppPayConfig, "cashAppPayConfig");
            this.brandConfigMap.put(CheckoutConstants.PaymentBrands.CASH_APP_PAY, cashAppPayConfig);
            return this;
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001d\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/oppwa/mobile/connect/checkout/meta/CheckoutPaymentBrandConfig$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/oppwa/mobile/connect/checkout/meta/CheckoutPaymentBrandConfig;", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/oppwa/mobile/connect/checkout/meta/CheckoutPaymentBrandConfig;", "oppwa.mobile-6.16.1_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    /* renamed from: com.oppwa.mobile.connect.checkout.meta.CheckoutPaymentBrandConfig$CREATOR, reason: from kotlin metadata */
    public static final class Companion implements Parcelable.Creator<CheckoutPaymentBrandConfig> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CheckoutPaymentBrandConfig createFromParcel(Parcel parcel) {
            Intrinsics.d(parcel, "parcel");
            Map readParcelableMap = ParcelUtils.readParcelableMap(parcel);
            if (readParcelableMap == null) {
                readParcelableMap = new LinkedHashMap();
            }
            return new CheckoutPaymentBrandConfig(readParcelableMap, null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CheckoutPaymentBrandConfig[] newArray(int size) {
            return new CheckoutPaymentBrandConfig[size];
        }
    }

    public /* synthetic */ CheckoutPaymentBrandConfig(Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(map);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckoutPaymentBrandConfig) && Intrinsics.areEqual(this.brandConfigMap, ((CheckoutPaymentBrandConfig) other).brandConfigMap);
    }

    public final CashAppPayConfig getCashAppPayConfig() {
        BrandConfig brandConfig = this.brandConfigMap.get(CheckoutConstants.PaymentBrands.CASH_APP_PAY);
        if (brandConfig instanceof CashAppPayConfig) {
            return (CashAppPayConfig) brandConfig;
        }
        return null;
    }

    public int hashCode() {
        return this.brandConfigMap.hashCode();
    }

    public String toString() {
        return "CheckoutPaymentBrandConfig(brandConfigMap=" + this.brandConfigMap + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.d(parcel, "parcel");
        ParcelUtils.writeParcelableMap(parcel, this.brandConfigMap);
    }

    private CheckoutPaymentBrandConfig(Map<String, BrandConfig> map) {
        this.brandConfigMap = map;
    }
}
