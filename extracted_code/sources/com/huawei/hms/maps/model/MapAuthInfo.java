package com.huawei.hms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;

/* loaded from: classes4.dex */
public class MapAuthInfo implements Parcelable {
    public static final Parcelable.Creator<MapAuthInfo> CREATOR = new Parcelable.Creator<MapAuthInfo>() { // from class: com.huawei.hms.maps.model.MapAuthInfo.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MapAuthInfo createFromParcel(Parcel parcel) {
            return new MapAuthInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MapAuthInfo[] newArray(int i10) {
            return new MapAuthInfo[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private long f34640a;

    /* renamed from: b, reason: collision with root package name */
    private String f34641b;

    /* renamed from: c, reason: collision with root package name */
    private String f34642c;

    /* renamed from: d, reason: collision with root package name */
    private int f34643d;

    /* renamed from: e, reason: collision with root package name */
    private int f34644e;

    /* renamed from: f, reason: collision with root package name */
    private String f34645f;

    /* renamed from: g, reason: collision with root package name */
    private String f34646g;

    /* renamed from: h, reason: collision with root package name */
    private String f34647h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f34648i;

    /* renamed from: j, reason: collision with root package name */
    private String f34649j;

    public MapAuthInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getApiUsageBatchNum() {
        return this.f34643d;
    }

    public int getApiUsageWaitDuration() {
        return this.f34644e;
    }

    public String getIidentifyResult() {
        return this.f34641b;
    }

    public boolean getIsSyncAuth() {
        return this.f34648i;
    }

    public String getPoliticalView() {
        return this.f34645f;
    }

    public String getProviderType() {
        return this.f34649j;
    }

    public String getRequestId() {
        return this.f34646g;
    }

    public String getSdkVersion() {
        return this.f34647h;
    }

    public long getStartAuthTime() {
        return this.f34640a;
    }

    public String getTomApikey() {
        return this.f34642c;
    }

    public MapAuthInfo identifyResult(String str) {
        this.f34641b = str;
        return this;
    }

    public MapAuthInfo isSyncAuth(boolean z5) {
        this.f34648i = z5;
        return this;
    }

    public MapAuthInfo mapApiUsageBatchNum(int i10) {
        this.f34643d = i10;
        return this;
    }

    public MapAuthInfo mapApiUsageWaitDuration(int i10) {
        this.f34644e = i10;
        return this;
    }

    public MapAuthInfo packageFingerprint(int i10) {
        this.f34644e = i10;
        return this;
    }

    public MapAuthInfo politicalView(String str) {
        this.f34645f = str;
        return this;
    }

    public MapAuthInfo providerType(String str) {
        this.f34649j = str;
        return this;
    }

    public MapAuthInfo requestId(String str) {
        this.f34646g = str;
        return this;
    }

    public MapAuthInfo sdkVersion(String str) {
        this.f34647h = str;
        return this;
    }

    public MapAuthInfo startAuthTime(Long l10) {
        this.f34640a = l10.longValue();
        return this;
    }

    public MapAuthInfo tomApikey(String str) {
        this.f34642c = str;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeString(2, this.f34641b, false);
        parcelWrite.writeString(3, this.f34642c, false);
        parcelWrite.writeInt(4, this.f34643d);
        parcelWrite.writeInt(5, this.f34644e);
        parcelWrite.writeLong(6, this.f34640a);
        parcelWrite.writeString(7, this.f34645f, false);
        parcelWrite.writeString(8, this.f34646g, false);
        parcelWrite.writeString(9, this.f34647h, false);
        parcelWrite.writeBoolean(10, this.f34648i);
        parcelWrite.writeString(11, this.f34649j, false);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public MapAuthInfo(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34641b = parcelReader.createString(2, "");
        this.f34642c = parcelReader.createString(3, "");
        this.f34643d = parcelReader.readInt(4, 10);
        this.f34644e = parcelReader.readInt(5, 60);
        this.f34640a = parcelReader.readLong(6, 0L);
        this.f34645f = parcelReader.createString(7, "");
        this.f34646g = parcelReader.createString(8, "");
        this.f34647h = parcelReader.createString(9, "");
        this.f34648i = parcelReader.readBoolean(10, true);
        this.f34649j = parcelReader.createString(11, "");
    }
}
