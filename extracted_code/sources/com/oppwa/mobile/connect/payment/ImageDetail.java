package com.oppwa.mobile.connect.payment;

import android.os.Parcel;
import android.os.Parcelable;
import com.oppwa.mobile.connect.utils.Utils;

/* loaded from: classes4.dex */
public class ImageDetail implements Parcelable {
    public static final Parcelable.Creator<ImageDetail> CREATOR = new a();

    /* renamed from: a, reason: collision with root package name */
    private String f39645a;

    /* renamed from: b, reason: collision with root package name */
    private String f39646b;

    /* renamed from: c, reason: collision with root package name */
    private String f39647c;

    /* renamed from: d, reason: collision with root package name */
    private String f39648d;

    /* renamed from: e, reason: collision with root package name */
    private String f39649e;

    public class a implements Parcelable.Creator<ImageDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageDetail createFromParcel(Parcel parcel) {
            return new ImageDetail(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ImageDetail[] newArray(int i10) {
            return new ImageDetail[i10];
        }
    }

    public /* synthetic */ ImageDetail(Parcel parcel, a aVar) {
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
            ImageDetail imageDetail = (ImageDetail) obj;
            if (Utils.compare(this.f39645a, imageDetail.f39645a) && Utils.compare(this.f39646b, imageDetail.f39646b) && Utils.compare(this.f39647c, imageDetail.f39647c) && Utils.compare(this.f39648d, imageDetail.f39648d) && Utils.compare(this.f39649e, imageDetail.f39649e)) {
                return true;
            }
        }
        return false;
    }

    public String getContent() {
        return this.f39649e;
    }

    public String getHeight() {
        return this.f39647c;
    }

    public String getType() {
        return this.f39645a;
    }

    public String getUrl() {
        return this.f39648d;
    }

    public String getWidth() {
        return this.f39646b;
    }

    public int hashCode() {
        String str = this.f39645a;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f39646b;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f39647c;
        int hashCode3 = (hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f39648d;
        int hashCode4 = (hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f39649e;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public void setContent(String str) {
        this.f39649e = str;
    }

    public void setHeight(String str) {
        this.f39647c = str;
    }

    public void setType(String str) {
        this.f39645a = str;
    }

    public void setUrl(String str) {
        this.f39648d = str;
    }

    public void setWidth(String str) {
        this.f39646b = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f39645a);
        parcel.writeString(this.f39646b);
        parcel.writeString(this.f39647c);
        parcel.writeString(this.f39648d);
        parcel.writeString(this.f39649e);
    }

    public ImageDetail() {
    }

    public ImageDetail(String str, String str2, String str3, String str4, String str5) {
        this.f39645a = str;
        this.f39646b = str2;
        this.f39647c = str3;
        this.f39648d = str4;
        this.f39649e = str5;
    }

    private ImageDetail(Parcel parcel) {
        this.f39645a = parcel.readString();
        this.f39646b = parcel.readString();
        this.f39647c = parcel.readString();
        this.f39648d = parcel.readString();
        this.f39649e = parcel.readString();
    }
}
