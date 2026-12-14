package com.huawei.hms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public class IndoorBuilding implements Parcelable {
    public static final Parcelable.Creator<IndoorBuilding> CREATOR = new Parcelable.Creator<IndoorBuilding>() { // from class: com.huawei.hms.maps.model.IndoorBuilding.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorBuilding createFromParcel(Parcel parcel) {
            return new IndoorBuilding(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IndoorBuilding[] newArray(int i10) {
            return new IndoorBuilding[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    String f34632a;

    /* renamed from: b, reason: collision with root package name */
    String[] f34633b;

    /* renamed from: c, reason: collision with root package name */
    int[] f34634c;

    /* renamed from: d, reason: collision with root package name */
    String f34635d;

    public IndoorBuilding(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34632a = parcelReader.createString(2, "");
        this.f34633b = parcelReader.createStringArray(3, new String[0]);
        this.f34634c = parcelReader.createIntArray(4, new int[0]);
        this.f34635d = parcelReader.createString(5, "");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getBuildingId() {
        return this.f34632a;
    }

    public String getCurrFloorName() {
        return this.f34635d;
    }

    public String[] getFloorNames() {
        return this.f34633b;
    }

    public int[] getFloorOrder() {
        return this.f34634c;
    }

    public void setBuildingId(String str) {
        this.f34632a = str;
    }

    public void setCurrFloorName(String str) {
        this.f34635d = str;
    }

    public void setFloorNames(String[] strArr) {
        this.f34633b = strArr;
    }

    public void setFloorOrder(int[] iArr) {
        this.f34634c = iArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeString(2, this.f34632a, false);
        parcelWrite.writeStringArray(3, this.f34633b, false);
        parcelWrite.writeIntArray(4, this.f34634c, false);
        parcelWrite.writeString(5, this.f34635d, false);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public IndoorBuilding(String str, String str2, String str3, String str4) {
        this.f34632a = str;
        this.f34633b = str2.split("\\|");
        String[] split = str3.split("\\|");
        this.f34634c = new int[split.length];
        try {
            int i10 = 0;
            for (String str5 : split) {
                this.f34634c[i10] = Integer.parseInt(str5);
                i10++;
            }
        } catch (NumberFormatException unused) {
            LogM.e("IndoorBuilding", "error number type");
        }
        this.f34635d = str4;
    }
}
