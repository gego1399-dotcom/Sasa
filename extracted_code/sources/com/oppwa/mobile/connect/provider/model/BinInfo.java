package com.oppwa.mobile.connect.provider.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Objects;

/* loaded from: classes4.dex */
public class BinInfo implements Parcelable {
    public static final Parcelable.Creator<BinInfo> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String[] f39860a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39861b;

    /* renamed from: c, reason: collision with root package name */
    private final String f39862c;

    public class a implements Parcelable.Creator<BinInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BinInfo createFromParcel(Parcel parcel) {
            return new BinInfo(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BinInfo[] newArray(int i10) {
            return new BinInfo[i10];
        }
    }

    public /* synthetic */ BinInfo(Parcel parcel, a aVar) {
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
            BinInfo binInfo = (BinInfo) obj;
            if (Arrays.equals(this.f39860a, binInfo.f39860a) && Objects.equals(this.f39861b, binInfo.f39861b) && Objects.equals(this.f39862c, binInfo.f39862c)) {
                return true;
            }
        }
        return false;
    }

    public String getBinType() {
        return this.f39861b;
    }

    public String[] getBrands() {
        return this.f39860a;
    }

    public String getType() {
        return this.f39862c;
    }

    public int hashCode() {
        return (Objects.hash(this.f39861b, this.f39862c) * 31) + Arrays.hashCode(this.f39860a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringArray(this.f39860a);
        parcel.writeString(this.f39861b);
        parcel.writeString(this.f39862c);
    }

    public BinInfo(String[] strArr, String str, String str2) {
        this.f39860a = strArr;
        this.f39861b = str;
        this.f39862c = str2;
    }

    private BinInfo(Parcel parcel) {
        this.f39860a = parcel.createStringArray();
        this.f39861b = parcel.readString();
        this.f39862c = parcel.readString();
    }
}
