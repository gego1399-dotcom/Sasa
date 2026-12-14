package com.huawei.hms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import java.util.List;

/* loaded from: classes4.dex */
public class CircleOptions implements Parcelable {
    public static final Parcelable.Creator<CircleOptions> CREATOR = new Parcelable.Creator<CircleOptions>() { // from class: com.huawei.hms.maps.model.CircleOptions.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CircleOptions createFromParcel(Parcel parcel) {
            return new CircleOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CircleOptions[] newArray(int i10) {
            return new CircleOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private LatLng f34600a;

    /* renamed from: b, reason: collision with root package name */
    private int f34601b;

    /* renamed from: c, reason: collision with root package name */
    private double f34602c;

    /* renamed from: d, reason: collision with root package name */
    private int f34603d;

    /* renamed from: e, reason: collision with root package name */
    private List<PatternItem> f34604e;

    /* renamed from: f, reason: collision with root package name */
    private float f34605f;

    /* renamed from: g, reason: collision with root package name */
    private float f34606g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f34607h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f34608i;

    public CircleOptions() {
        this.f34601b = 0;
        this.f34603d = -16777216;
        this.f34605f = 10.0f;
        this.f34606g = BitmapDescriptorFactory.HUE_RED;
        this.f34607h = false;
        this.f34608i = true;
    }

    public CircleOptions center(LatLng latLng) {
        this.f34600a = latLng;
        return this;
    }

    public CircleOptions clickable(boolean z5) {
        this.f34607h = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CircleOptions fillColor(int i10) {
        this.f34601b = i10;
        return this;
    }

    public LatLng getCenter() {
        return this.f34600a;
    }

    public int getFillColor() {
        return this.f34601b;
    }

    public double getRadius() {
        return this.f34602c;
    }

    public int getStrokeColor() {
        return this.f34603d;
    }

    public List<PatternItem> getStrokePattern() {
        return this.f34604e;
    }

    public float getStrokeWidth() {
        return this.f34605f;
    }

    public float getZIndex() {
        return this.f34606g;
    }

    public boolean isClickable() {
        return this.f34607h;
    }

    public boolean isVisible() {
        return this.f34608i;
    }

    public CircleOptions radius(double d7) {
        this.f34602c = d7;
        return this;
    }

    public CircleOptions strokeColor(int i10) {
        this.f34603d = i10;
        return this;
    }

    public CircleOptions strokePattern(List<PatternItem> list) {
        this.f34604e = list;
        return this;
    }

    public CircleOptions strokeWidth(float f6) {
        this.f34605f = f6;
        return this;
    }

    public CircleOptions visible(boolean z5) {
        this.f34608i = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeParcelable(2, this.f34600a, i10, false);
        parcelWrite.writeInt(3, this.f34601b);
        parcelWrite.writeDouble(4, this.f34602c);
        parcelWrite.writeInt(5, this.f34603d);
        parcelWrite.writeTypedList(6, this.f34604e, false);
        parcelWrite.writeFloat(7, this.f34605f);
        parcelWrite.writeFloat(8, this.f34606g);
        parcelWrite.writeBoolean(9, this.f34607h);
        parcelWrite.writeBoolean(10, this.f34608i);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public CircleOptions zIndex(float f6) {
        this.f34606g = f6;
        return this;
    }

    public CircleOptions(Parcel parcel) {
        this.f34601b = 0;
        this.f34603d = -16777216;
        this.f34605f = 10.0f;
        this.f34606g = BitmapDescriptorFactory.HUE_RED;
        this.f34607h = false;
        this.f34608i = true;
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34600a = (LatLng) parcelReader.readParcelable(2, LatLng.CREATOR, null);
        this.f34601b = parcelReader.readInt(3, 0);
        this.f34602c = parcelReader.readDouble(4, 0.0d);
        this.f34603d = parcelReader.readInt(5, 0);
        this.f34604e = parcelReader.createTypedList(6, PatternItem.CREATOR, null);
        this.f34605f = parcelReader.readFloat(7, BitmapDescriptorFactory.HUE_RED);
        this.f34606g = parcelReader.readFloat(8, BitmapDescriptorFactory.HUE_RED);
        this.f34607h = parcelReader.readBoolean(9, true);
        this.f34608i = parcelReader.readBoolean(10, true);
    }
}
