package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;
import java.util.Optional;

/* loaded from: classes4.dex */
public final class BrandInfo implements Parcelable {
    public static final Parcelable.Creator<BrandInfo> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39560a;

    /* renamed from: b, reason: collision with root package name */
    private String f39561b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39562c;

    /* renamed from: d, reason: collision with root package name */
    private CardBrandInfo f39563d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f39564e;

    public class a implements Parcelable.Creator<BrandInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BrandInfo createFromParcel(Parcel parcel) {
            return new BrandInfo(parcel, (a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BrandInfo[] newArray(int i10) {
            return new BrandInfo[i10];
        }
    }

    public /* synthetic */ BrandInfo(Parcel parcel, a aVar) {
        this(parcel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException a() {
        return new IllegalArgumentException("The brand can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException b() {
        return new IllegalArgumentException("The label can't be null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ IllegalArgumentException c() {
        return new IllegalArgumentException("The render type can't be null");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && BrandInfo.class == obj.getClass()) {
            BrandInfo brandInfo = (BrandInfo) obj;
            if (this.f39564e == brandInfo.f39564e && Objects.equals(this.f39560a, brandInfo.f39560a) && Objects.equals(this.f39561b, brandInfo.f39561b) && Objects.equals(this.f39562c, brandInfo.f39562c) && Objects.equals(this.f39563d, brandInfo.f39563d)) {
                return true;
            }
        }
        return false;
    }

    public String getBrand() {
        return this.f39560a;
    }

    public CardBrandInfo getCardBrandInfo() {
        return this.f39563d;
    }

    public String getLabel() {
        return this.f39561b;
    }

    public String getRenderType() {
        return this.f39562c;
    }

    public int hashCode() {
        return Objects.hash(this.f39560a, this.f39561b, this.f39562c, this.f39563d, Boolean.valueOf(this.f39564e));
    }

    public boolean isCardBrand() {
        return this.f39562c.equals("CC");
    }

    public boolean isCustomUiRequired() {
        return this.f39564e;
    }

    public BrandInfo setCardBrandInfo(CardBrandInfo cardBrandInfo) {
        this.f39563d = cardBrandInfo;
        return this;
    }

    public BrandInfo setCustomUiRequired(boolean z5) {
        this.f39564e = z5;
        return this;
    }

    public BrandInfo setLabel(String str) {
        this.f39561b = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39560a);
        parcel.writeString(this.f39561b);
        parcel.writeString(this.f39562c);
        parcel.writeParcelable(this.f39563d, i10);
        parcel.writeByte(this.f39564e ? (byte) 1 : (byte) 0);
    }

    public BrandInfo(String str, String str2, String str3) {
        this.f39564e = false;
        this.f39560a = str;
        this.f39561b = str3;
        this.f39562c = str2;
    }

    public BrandInfo(String str, String str2) {
        this(str, str2, "");
    }

    private BrandInfo(Parcel parcel) {
        this.f39564e = false;
        this.f39560a = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new Ag.c(24));
        this.f39561b = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new Ag.c(25));
        this.f39562c = (String) Optional.ofNullable(parcel.readString()).orElseThrow(new Ag.c(26));
        this.f39563d = (CardBrandInfo) parcel.readParcelable(CardBrandInfo.class.getClassLoader());
        this.f39564e = parcel.readByte() != 0;
    }
}
