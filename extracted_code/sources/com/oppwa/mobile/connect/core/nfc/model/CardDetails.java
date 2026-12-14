package com.oppwa.mobile.connect.core.nfc.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class CardDetails implements Parcelable {
    public static final Parcelable.Creator<CardDetails> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39442a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39443b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39444c;

    public class a implements Parcelable.Creator<CardDetails> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CardDetails createFromParcel(Parcel parcel) {
            return new CardDetails(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CardDetails[] newArray(int i10) {
            return new CardDetails[i10];
        }
    }

    public CardDetails(String str, String str2, String str3) {
        this.f39442a = str;
        this.f39443b = str2;
        this.f39444c = str3;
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
            CardDetails cardDetails = (CardDetails) obj;
            if (Objects.equals(this.f39442a, cardDetails.f39442a) && Objects.equals(this.f39443b, cardDetails.f39443b) && Objects.equals(this.f39444c, cardDetails.f39444c)) {
                return true;
            }
        }
        return false;
    }

    public String getExpiryMonth() {
        return this.f39443b;
    }

    public String getExpiryYear() {
        return this.f39444c;
    }

    public String getPan() {
        return this.f39442a;
    }

    public int hashCode() {
        return Objects.hash(this.f39442a, this.f39443b, this.f39444c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39442a);
        parcel.writeString(this.f39443b);
        parcel.writeString(this.f39444c);
    }

    public CardDetails(Parcel parcel) {
        this.f39442a = parcel.readString();
        this.f39443b = parcel.readString();
        this.f39444c = parcel.readString();
    }
}
