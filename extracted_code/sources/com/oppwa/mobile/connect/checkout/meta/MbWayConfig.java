package com.oppwa.mobile.connect.checkout.meta;

import A.AbstractC0032a;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class MbWayConfig implements Parcelable {
    public static final Parcelable.Creator<MbWayConfig> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private String f39339a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f39340b;

    public class a implements Parcelable.Creator<MbWayConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MbWayConfig createFromParcel(Parcel parcel) {
            return new MbWayConfig(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MbWayConfig[] newArray(int i10) {
            return new MbWayConfig[i10];
        }
    }

    public MbWayConfig() {
        this.f39339a = "351";
        this.f39340b = true;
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
            MbWayConfig mbWayConfig = (MbWayConfig) obj;
            if (this.f39340b == mbWayConfig.f39340b && this.f39339a.equals(mbWayConfig.f39339a)) {
                return true;
            }
        }
        return false;
    }

    public String getCountryCode() {
        return this.f39339a;
    }

    public int hashCode() {
        return Objects.hash(this.f39339a, Boolean.valueOf(this.f39340b));
    }

    public boolean isCountryCodeDisplayed() {
        return this.f39340b;
    }

    public MbWayConfig setCountryCode(String str) {
        this.f39339a = str;
        return this;
    }

    public MbWayConfig setCountryCodeDisplayed(boolean z5) {
        this.f39340b = z5;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MbWayConfig{countryCode='");
        sb2.append(this.f39339a);
        sb2.append("', isCountryCodeDisplayed=");
        return AbstractC0032a.h(sb2, this.f39340b, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39339a);
        parcel.writeByte(this.f39340b ? (byte) 1 : (byte) 0);
    }

    public MbWayConfig(Parcel parcel) {
        this.f39339a = parcel.readString();
        this.f39340b = parcel.readByte() != 0;
    }
}
