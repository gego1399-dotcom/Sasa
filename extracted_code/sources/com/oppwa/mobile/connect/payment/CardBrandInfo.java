package com.oppwa.mobile.connect.payment;

import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.utils.Utils;

/* loaded from: classes4.dex */
public final class CardBrandInfo implements Parcelable {
    public static final Parcelable.Creator<CardBrandInfo> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private String f39573a;

    /* renamed from: b, reason: collision with root package name */
    private String f39574b;

    /* renamed from: c, reason: collision with root package name */
    private String f39575c;

    /* renamed from: d, reason: collision with root package name */
    private CVVMode f39576d;

    /* renamed from: e, reason: collision with root package name */
    private int f39577e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f39578f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f39579g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f39580h;

    public class a implements Parcelable.Creator<CardBrandInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CardBrandInfo createFromParcel(Parcel parcel) {
            return new CardBrandInfo(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CardBrandInfo[] newArray(int i10) {
            return new CardBrandInfo[i10];
        }
    }

    public /* synthetic */ CardBrandInfo(Parcel parcel, a aVar) {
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
        if (obj != null && CardBrandInfo.class == obj.getClass()) {
            CardBrandInfo cardBrandInfo = (CardBrandInfo) obj;
            if (Utils.compare(this.f39573a, cardBrandInfo.f39573a) && Utils.compare(this.f39574b, cardBrandInfo.f39574b) && Utils.compare(this.f39575c, cardBrandInfo.f39575c) && Utils.compare(this.f39576d, cardBrandInfo.f39576d) && this.f39577e == cardBrandInfo.f39577e && this.f39578f == cardBrandInfo.f39578f && this.f39579g == cardBrandInfo.f39579g && this.f39580h == cardBrandInfo.f39580h) {
                return true;
            }
        }
        return false;
    }

    public int getCvvLength() {
        return this.f39577e;
    }

    public CVVMode getCvvMode() {
        return this.f39576d;
    }

    public String getDetection() {
        return this.f39574b;
    }

    public String getPattern() {
        return this.f39575c;
    }

    public String getValidation() {
        return this.f39573a;
    }

    public int hashCode() {
        int hashCode = this.f39573a.hashCode() * 31;
        String str = this.f39574b;
        return ((((((((this.f39576d.hashCode() + C.e((hashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f39575c)) * 31) + this.f39577e) * 31) + (this.f39578f ? 1 : 0)) * 31) + (this.f39579g ? 1 : 0)) * 31) + (this.f39580h ? 1 : 0);
    }

    public boolean isExpiryDateOptional() {
        return this.f39579g;
    }

    public boolean isLuhnCheckRequired() {
        return this.f39578f;
    }

    public boolean isMobilePhoneRequired() {
        return this.f39580h;
    }

    public CardBrandInfo setCvvLength(int i10) {
        this.f39577e = i10;
        return this;
    }

    public CardBrandInfo setCvvMode(CVVMode cVVMode) {
        this.f39576d = cVVMode;
        return this;
    }

    public CardBrandInfo setDetection(String str) {
        this.f39574b = str;
        return this;
    }

    public CardBrandInfo setExpiryDateOptional(boolean z5) {
        this.f39579g = z5;
        return this;
    }

    public CardBrandInfo setLuhnCheckRequired(boolean z5) {
        this.f39578f = z5;
        return this;
    }

    public CardBrandInfo setMobilePhoneRequired(boolean z5) {
        this.f39580h = z5;
        return this;
    }

    public CardBrandInfo setPattern(String str) {
        this.f39575c = str;
        return this;
    }

    public CardBrandInfo setValidation(String str) {
        this.f39573a = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39573a);
        parcel.writeString(this.f39574b);
        parcel.writeString(this.f39575c);
        parcel.writeParcelable(this.f39576d, 0);
        parcel.writeInt(this.f39577e);
        parcel.writeByte(this.f39578f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39579g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f39580h ? (byte) 1 : (byte) 0);
    }

    public CardBrandInfo() {
        this.f39573a = "[0-9]{10,19}";
        this.f39575c = "#### #### #### #### ###";
        this.f39576d = CVVMode.REQUIRED;
        this.f39577e = 3;
        this.f39578f = true;
        this.f39579g = false;
        this.f39580h = false;
    }

    private CardBrandInfo(Parcel parcel) {
        this.f39573a = "[0-9]{10,19}";
        this.f39575c = "#### #### #### #### ###";
        this.f39576d = CVVMode.REQUIRED;
        this.f39577e = 3;
        this.f39578f = true;
        this.f39579g = false;
        this.f39580h = false;
        this.f39573a = parcel.readString();
        this.f39574b = parcel.readString();
        this.f39575c = parcel.readString();
        this.f39576d = (CVVMode) parcel.readParcelable(CVVMode.class.getClassLoader());
        this.f39577e = parcel.readInt();
        this.f39578f = parcel.readByte() != 0;
        this.f39579g = parcel.readByte() != 0;
        this.f39580h = parcel.readByte() != 0;
    }
}
