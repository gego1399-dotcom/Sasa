package com.oppwa.mobile.connect.checkout.dialog;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.identity.intents.model.UserAddress;
import com.google.android.gms.wallet.CardInfo;
import com.google.android.gms.wallet.PaymentData;
import com.oppwa.mobile.connect.checkout.dialog.CheckoutConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public class OrderSummary implements Parcelable {
    public static final Parcelable.Creator<OrderSummary> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private LinkedHashMap<String, Double> f39012a;

    /* renamed from: b, reason: collision with root package name */
    private Double f39013b;

    /* renamed from: c, reason: collision with root package name */
    private String f39014c;

    /* renamed from: d, reason: collision with root package name */
    private String f39015d;

    /* renamed from: e, reason: collision with root package name */
    private String f39016e;

    public class a implements Parcelable.Creator<OrderSummary> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OrderSummary createFromParcel(Parcel parcel) {
            return new OrderSummary(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public OrderSummary[] newArray(int i10) {
            return new OrderSummary[i10];
        }
    }

    public /* synthetic */ OrderSummary(Parcel parcel, a aVar) {
        this(parcel);
    }

    private String a(UserAddress userAddress) {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(userAddress.f29321b);
        arrayList.add(userAddress.f29322c);
        String a2 = a(arrayList, " ");
        ArrayList<String> arrayList2 = new ArrayList<>();
        arrayList2.add(userAddress.f29327h);
        arrayList2.add(userAddress.f29329j);
        String a10 = a(arrayList2, ", ");
        ArrayList<String> arrayList3 = new ArrayList<>();
        arrayList3.add(userAddress.f29320a);
        arrayList3.add(a2);
        arrayList3.add(a10);
        return a(arrayList3, "\n");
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
            OrderSummary orderSummary = (OrderSummary) obj;
            if (com.oppwa.mobile.connect.utils.Utils.compare(this.f39012a, orderSummary.f39012a) && Double.compare(this.f39013b.doubleValue(), orderSummary.f39013b.doubleValue()) == 0 && com.oppwa.mobile.connect.utils.Utils.compare(this.f39014c, orderSummary.f39014c) && com.oppwa.mobile.connect.utils.Utils.compare(this.f39015d, orderSummary.f39015d) && com.oppwa.mobile.connect.utils.Utils.compare(this.f39016e, orderSummary.f39016e)) {
                return true;
            }
        }
        return false;
    }

    public LinkedHashMap<String, Double> getOrderItems() {
        return this.f39012a;
    }

    public Double getOrderTotal() {
        return this.f39013b;
    }

    public String getPaymentBrand() {
        return this.f39015d;
    }

    public String getPaymentDetails() {
        return this.f39014c;
    }

    public String getShippingInfo() {
        return this.f39016e;
    }

    public int hashCode() {
        int e10 = Rh.C.e(Rh.C.e((Long.valueOf(Double.doubleToLongBits(this.f39013b.doubleValue())).hashCode() + (this.f39012a.hashCode() * 31)) * 31, 31, this.f39014c), 31, this.f39015d);
        String str = this.f39016e;
        return e10 + (str != null ? str.hashCode() : 0);
    }

    public OrderSummary setOrderItems(LinkedHashMap<String, Double> linkedHashMap) {
        this.f39012a = linkedHashMap;
        return this;
    }

    public OrderSummary setOrderTotal(Double d7) {
        this.f39013b = d7;
        return this;
    }

    public OrderSummary setPaymentBrand(String str) {
        this.f39015d = str;
        return this;
    }

    public OrderSummary setPaymentDetails(String str) {
        this.f39014c = str;
        return this;
    }

    public OrderSummary setShippingInfo(String str) {
        this.f39016e = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f39012a.size());
        for (String str : this.f39012a.keySet()) {
            parcel.writeString(str);
            parcel.writeDouble(this.f39012a.get(str).doubleValue());
        }
        parcel.writeDouble(this.f39013b.doubleValue());
        parcel.writeString(this.f39014c);
        parcel.writeString(this.f39015d);
        parcel.writeString(this.f39016e);
    }

    public OrderSummary(LinkedHashMap<String, Double> linkedHashMap, Double d7, String str, String str2) {
        this.f39012a = linkedHashMap;
        this.f39013b = d7;
        this.f39014c = str;
        this.f39015d = str2;
    }

    public OrderSummary(LinkedHashMap<String, Double> linkedHashMap, Double d7, PaymentData paymentData) {
        this(linkedHashMap, d7, "", CheckoutConstants.PaymentBrands.GOOGLEPAY);
        CardInfo cardInfo = paymentData.f30992b;
        if (cardInfo != null) {
            this.f39014c = cardInfo.f30928a;
        }
        UserAddress userAddress = paymentData.f30993c;
        if (userAddress != null) {
            this.f39016e = a(userAddress);
        }
    }

    private OrderSummary(Parcel parcel) {
        this.f39012a = new LinkedHashMap<>();
        int readInt = parcel.readInt();
        if (readInt > 0) {
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f39012a.put(parcel.readString(), Double.valueOf(parcel.readDouble()));
            }
        }
        this.f39013b = Double.valueOf(parcel.readDouble());
        this.f39014c = parcel.readString();
        this.f39015d = parcel.readString();
        this.f39016e = parcel.readString();
    }

    private String a(ArrayList<String> arrayList, String str) {
        arrayList.removeAll(Collections.singleton(null));
        arrayList.removeAll(Collections.singleton(""));
        return TextUtils.join(str, arrayList);
    }
}
