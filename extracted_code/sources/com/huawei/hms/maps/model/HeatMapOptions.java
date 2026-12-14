package com.huawei.hms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class HeatMapOptions implements Parcelable {
    public static final Parcelable.Creator<HeatMapOptions> CREATOR = new Parcelable.Creator<HeatMapOptions>() { // from class: com.huawei.hms.maps.model.HeatMapOptions.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeatMapOptions createFromParcel(Parcel parcel) {
            return new HeatMapOptions(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeatMapOptions[] newArray(int i10) {
            return new HeatMapOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private String f34623a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f34624b;

    /* renamed from: c, reason: collision with root package name */
    private Map<Float, Integer> f34625c;

    /* renamed from: d, reason: collision with root package name */
    private Map<Float, Float> f34626d;

    /* renamed from: e, reason: collision with root package name */
    private Map<Float, Float> f34627e;

    /* renamed from: f, reason: collision with root package name */
    private Map<Float, Float> f34628f;

    /* renamed from: g, reason: collision with root package name */
    private int f34629g;

    /* renamed from: h, reason: collision with root package name */
    private int f34630h;

    public enum RadiusUnit {
        PIXEL,
        METER
    }

    public HeatMapOptions() {
        this.f34624b = true;
        this.f34625c = new HashMap();
        this.f34626d = new HashMap();
        this.f34627e = new HashMap();
        this.f34628f = new HashMap();
        this.f34629g = 1;
    }

    public void color(Map<Float, Integer> map) {
        if (map == null) {
            return;
        }
        this.f34625c.clear();
        this.f34625c.putAll(map);
    }

    public void dataSet(int i10) {
        this.f34630h = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Map<Float, Integer> getColor() {
        return this.f34625c;
    }

    public String getHeatMapData() {
        return this.f34623a;
    }

    public Map<Float, Float> getIntensity() {
        return this.f34627e;
    }

    public Map<Float, Float> getOpacity() {
        return this.f34626d;
    }

    public Map<Float, Float> getRadius() {
        return this.f34628f;
    }

    public RadiusUnit getRadiusUnit() {
        return this.f34629g == 2 ? RadiusUnit.METER : RadiusUnit.PIXEL;
    }

    public int getResourceId() {
        return this.f34630h;
    }

    public boolean getVisible() {
        return this.f34624b;
    }

    public void intensity(float f6) {
        this.f34627e.clear();
        this.f34627e.put(Float.valueOf(BitmapDescriptorFactory.HUE_RED), Float.valueOf(f6));
    }

    public void opacity(float f6) {
        this.f34626d.clear();
        this.f34626d.put(Float.valueOf(-1.0f), Float.valueOf(f6));
    }

    public void radius(float f6) {
        this.f34628f.clear();
        this.f34628f.put(Float.valueOf(BitmapDescriptorFactory.HUE_RED), Float.valueOf(f6));
    }

    public void radiusUnit(RadiusUnit radiusUnit) {
        this.f34629g = radiusUnit.equals(RadiusUnit.METER) ? 2 : 1;
    }

    public void setResourceId(int i10) {
        this.f34630h = i10;
    }

    public void visible(boolean z5) {
        this.f34624b = z5;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeString(this.f34623a);
        parcel.writeByte(this.f34624b ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.f34625c);
        parcel.writeMap(this.f34626d);
        parcel.writeMap(this.f34627e);
        parcel.writeMap(this.f34628f);
        parcel.writeInt(this.f34629g);
        parcel.writeInt(this.f34630h);
    }

    public HeatMapOptions(Parcel parcel) {
        this.f34624b = true;
        this.f34625c = new HashMap();
        this.f34626d = new HashMap();
        this.f34627e = new HashMap();
        this.f34628f = new HashMap();
        this.f34629g = 1;
        this.f34623a = parcel.readString();
        this.f34624b = parcel.readByte() != 0;
        HashMap hashMap = new HashMap();
        this.f34625c = hashMap;
        parcel.readMap(hashMap, getClass().getClassLoader());
        HashMap hashMap2 = new HashMap();
        this.f34626d = hashMap2;
        parcel.readMap(hashMap2, getClass().getClassLoader());
        HashMap hashMap3 = new HashMap();
        this.f34627e = hashMap3;
        parcel.readMap(hashMap3, getClass().getClassLoader());
        HashMap hashMap4 = new HashMap();
        this.f34628f = hashMap4;
        parcel.readMap(hashMap4, getClass().getClassLoader());
        this.f34629g = parcel.readInt();
        this.f34630h = parcel.readInt();
    }

    public void dataSet(String str) {
        this.f34623a = str;
    }

    public void intensity(Map<Float, Float> map) {
        if (map == null) {
            return;
        }
        this.f34627e.clear();
        this.f34627e.putAll(map);
    }

    public void opacity(Map<Float, Float> map) {
        if (map == null) {
            return;
        }
        this.f34626d.clear();
        this.f34626d.putAll(map);
    }

    public void radius(Map<Float, Float> map) {
        if (map == null) {
            return;
        }
        this.f34628f.clear();
        this.f34628f.putAll(map);
    }
}
