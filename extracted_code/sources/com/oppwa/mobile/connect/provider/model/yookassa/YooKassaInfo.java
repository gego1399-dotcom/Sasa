package com.oppwa.mobile.connect.provider.model.yookassa;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* loaded from: classes4.dex */
public class YooKassaInfo implements Parcelable {
    public static final Parcelable.Creator<YooKassaInfo> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private final String f39869a;

    /* renamed from: b, reason: collision with root package name */
    private final String f39870b;

    /* renamed from: c, reason: collision with root package name */
    private final YooKassaStatus f39871c;

    public class a implements Parcelable.Creator<YooKassaInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public YooKassaInfo createFromParcel(Parcel parcel) {
            return new YooKassaInfo(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public YooKassaInfo[] newArray(int i10) {
            return new YooKassaInfo[i10];
        }
    }

    public /* synthetic */ YooKassaInfo(Parcel parcel, a aVar) {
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
            YooKassaInfo yooKassaInfo = (YooKassaInfo) obj;
            if (Objects.equals(this.f39869a, yooKassaInfo.f39869a) && Objects.equals(this.f39870b, yooKassaInfo.f39870b) && this.f39871c == yooKassaInfo.f39871c) {
                return true;
            }
        }
        return false;
    }

    public String getCallbackUrl() {
        return this.f39870b;
    }

    public String getConfirmationUrl() {
        return this.f39869a;
    }

    public YooKassaStatus getStatus() {
        return this.f39871c;
    }

    public int hashCode() {
        return Objects.hash(this.f39869a, this.f39870b, this.f39871c);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39869a);
        parcel.writeString(this.f39870b);
        parcel.writeString(this.f39871c.name());
    }

    public YooKassaInfo(String str, String str2, YooKassaStatus yooKassaStatus) {
        this.f39869a = str;
        this.f39870b = str2;
        this.f39871c = yooKassaStatus == null ? YooKassaStatus.UNDEFINED : yooKassaStatus;
    }

    private YooKassaInfo(Parcel parcel) {
        this.f39869a = parcel.readString();
        this.f39870b = parcel.readString();
        this.f39871c = YooKassaStatus.valueOf(parcel.readString());
    }
}
