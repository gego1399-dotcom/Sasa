package com.huawei.hms.maps.model;

import android.graphics.Color;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.feature.dynamic.IObjectWrapper;

/* loaded from: classes4.dex */
public class MyLocationStyle implements Parcelable {
    public static final Parcelable.Creator<MyLocationStyle> CREATOR = new Parcelable.Creator<MyLocationStyle>() { // from class: com.huawei.hms.maps.model.MyLocationStyle.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MyLocationStyle createFromParcel(Parcel parcel) {
            return new MyLocationStyle(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MyLocationStyle[] newArray(int i10) {
            return new MyLocationStyle[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private float f34671a;

    /* renamed from: b, reason: collision with root package name */
    private float f34672b;

    /* renamed from: c, reason: collision with root package name */
    private BitmapDescriptor f34673c;

    /* renamed from: d, reason: collision with root package name */
    private int f34674d;

    public MyLocationStyle() {
        this.f34671a = 0.5f;
        this.f34672b = 0.5f;
        this.f34674d = Color.argb(56, 117, 112, 255);
    }

    public MyLocationStyle anchor(float f6, float f10) {
        this.f34671a = f6;
        this.f34672b = f10;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAnchorU() {
        return this.f34671a;
    }

    public float getAnchorV() {
        return this.f34672b;
    }

    public BitmapDescriptor getMyLocationIcon() {
        return this.f34673c;
    }

    public int getRadiusFillColor() {
        return this.f34674d;
    }

    public MyLocationStyle myLocationIcon(BitmapDescriptor bitmapDescriptor) {
        this.f34673c = bitmapDescriptor;
        return this;
    }

    public MyLocationStyle radiusFillColor(int i10) {
        this.f34674d = i10;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeFloat(2, this.f34671a);
        parcelWrite.writeFloat(3, this.f34672b);
        BitmapDescriptor bitmapDescriptor = this.f34673c;
        parcelWrite.writeIBinder(4, bitmapDescriptor != null ? bitmapDescriptor.getObject().asBinder() : null, true);
        parcelWrite.writeInt(5, this.f34674d);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public MyLocationStyle(Parcel parcel) {
        this.f34671a = 0.5f;
        this.f34672b = 0.5f;
        this.f34674d = Color.argb(56, 117, 112, 255);
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34671a = parcelReader.readFloat(2, BitmapDescriptorFactory.HUE_RED);
        this.f34672b = parcelReader.readFloat(3, BitmapDescriptorFactory.HUE_RED);
        IBinder readIBinder = parcelReader.readIBinder(4, null);
        if (readIBinder != null) {
            this.f34673c = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(readIBinder));
        }
        this.f34674d = parcelReader.readInt(5, 0);
    }
}
