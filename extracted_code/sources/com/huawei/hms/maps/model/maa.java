package com.huawei.hms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;

/* loaded from: classes4.dex */
public class maa implements Parcelable {
    public static final Parcelable.Creator<maa> CREATOR = new Parcelable.Creator<maa>() { // from class: com.huawei.hms.maps.model.maa.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public maa createFromParcel(Parcel parcel) {
            return new maa(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public maa[] newArray(int i10) {
            return new maa[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private String f34743a;

    /* renamed from: b, reason: collision with root package name */
    private String f34744b;

    /* renamed from: c, reason: collision with root package name */
    private String f34745c;

    /* renamed from: d, reason: collision with root package name */
    private String f34746d;

    /* renamed from: e, reason: collision with root package name */
    private String f34747e;

    /* renamed from: f, reason: collision with root package name */
    private long f34748f;

    /* renamed from: g, reason: collision with root package name */
    private String f34749g;

    /* renamed from: h, reason: collision with root package name */
    private String f34750h;

    public maa() {
    }

    public maa a(long j10) {
        this.f34748f = j10;
        return this;
    }

    public maa b(String str) {
        this.f34743a = str;
        return this;
    }

    public maa c(String str) {
        this.f34744b = str;
        return this;
    }

    public maa d(String str) {
        this.f34745c = str;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public maa e(String str) {
        this.f34746d = str;
        return this;
    }

    public maa f(String str) {
        this.f34747e = str;
        return this;
    }

    public maa g(String str) {
        this.f34750h = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeString(2, this.f34743a, false);
        parcelWrite.writeString(3, this.f34744b, false);
        parcelWrite.writeString(4, this.f34745c, false);
        parcelWrite.writeString(5, this.f34746d, false);
        parcelWrite.writeString(6, this.f34747e, false);
        parcelWrite.writeLong(7, this.f34748f);
        parcelWrite.writeString(8, this.f34749g, false);
        parcelWrite.writeString(9, this.f34750h, false);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public maa(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34743a = parcelReader.createString(2, "");
        this.f34744b = parcelReader.createString(3, "");
        this.f34745c = parcelReader.createString(4, "");
        this.f34746d = parcelReader.createString(5, "");
        this.f34747e = parcelReader.createString(6, "");
        this.f34748f = parcelReader.readLong(7, 0L);
        this.f34749g = parcelReader.createString(8, "");
        this.f34750h = parcelReader.createString(9, "");
    }

    public maa a(String str) {
        this.f34749g = str;
        return this;
    }
}
