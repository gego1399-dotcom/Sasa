package com.oppwa.mobile.connect.checkout.meta;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.payment.token.Token;
import java.util.Objects;

/* loaded from: classes4.dex */
public class PaymentMethod implements Parcelable {
    public static final Parcelable.Creator<PaymentMethod> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39348a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39349b;

    /* renamed from: c, reason: collision with root package name */
    private final Token f39350c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f39351d;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private final String f39352a;

        /* renamed from: b, reason: collision with root package name */
        private final String f39353b;

        /* renamed from: c, reason: collision with root package name */
        private Token f39354c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f39355d;

        public Builder(String str, String str2) {
            this.f39352a = str;
            this.f39353b = str2;
        }

        public PaymentMethod build() {
            return new PaymentMethod(this, (a) null);
        }

        public Builder setCard(boolean z5) {
            this.f39355d = z5;
            return this;
        }

        public Builder setToken(Token token) {
            this.f39354c = token;
            return this;
        }
    }

    public class a implements Parcelable.Creator<PaymentMethod> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PaymentMethod createFromParcel(Parcel parcel) {
            return new PaymentMethod(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PaymentMethod[] newArray(int i10) {
            return new PaymentMethod[i10];
        }
    }

    public /* synthetic */ PaymentMethod(Parcel parcel, a aVar) {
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
            PaymentMethod paymentMethod = (PaymentMethod) obj;
            if (this.f39351d == paymentMethod.f39351d && this.f39348a.equals(paymentMethod.f39348a) && this.f39349b.equals(paymentMethod.f39349b) && Objects.equals(this.f39350c, paymentMethod.f39350c)) {
                return true;
            }
        }
        return false;
    }

    public String getBrand() {
        return this.f39348a;
    }

    public String getDisplayableName() {
        return this.f39349b;
    }

    public Token getToken() {
        return this.f39350c;
    }

    public int hashCode() {
        return Objects.hash(this.f39348a, this.f39349b, this.f39350c, Boolean.valueOf(this.f39351d));
    }

    public boolean isCard() {
        return this.f39351d;
    }

    public boolean isToken() {
        return this.f39350c != null;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39348a);
        parcel.writeString(this.f39349b);
        parcel.writeParcelable(this.f39350c, i10);
        parcel.writeByte(this.f39351d ? (byte) 1 : (byte) 0);
    }

    public /* synthetic */ PaymentMethod(Builder builder, a aVar) {
        this(builder);
    }

    private PaymentMethod(Builder builder) {
        this.f39348a = builder.f39352a;
        this.f39349b = builder.f39353b;
        this.f39350c = builder.f39354c;
        this.f39351d = builder.f39355d;
    }

    private PaymentMethod(Parcel parcel) {
        this.f39348a = parcel.readString();
        this.f39349b = parcel.readString();
        this.f39350c = (Token) parcel.readParcelable(Token.class.getClassLoader());
        this.f39351d = parcel.readByte() != 0;
    }
}
