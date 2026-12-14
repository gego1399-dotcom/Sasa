package com.huawei.hms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.feature.dynamic.IObjectWrapper;

/* loaded from: classes4.dex */
public class GroundOverlayOptions implements Parcelable {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new Parcelable.Creator<GroundOverlayOptions>() { // from class: com.huawei.hms.maps.model.GroundOverlayOptions.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroundOverlayOptions createFromParcel(Parcel parcel) {
            return new GroundOverlayOptions(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public GroundOverlayOptions[] newArray(int i10) {
            return new GroundOverlayOptions[i10];
        }
    };
    public static final float NO_DIMENSION = -1.0f;

    /* renamed from: a, reason: collision with root package name */
    private float f34610a;

    /* renamed from: b, reason: collision with root package name */
    private float f34611b;

    /* renamed from: c, reason: collision with root package name */
    private float f34612c;

    /* renamed from: d, reason: collision with root package name */
    private LatLngBounds f34613d;

    /* renamed from: e, reason: collision with root package name */
    private float f34614e;

    /* renamed from: f, reason: collision with root package name */
    private BitmapDescriptor f34615f;

    /* renamed from: g, reason: collision with root package name */
    private LatLng f34616g;

    /* renamed from: h, reason: collision with root package name */
    private float f34617h;

    /* renamed from: i, reason: collision with root package name */
    private float f34618i;

    /* renamed from: j, reason: collision with root package name */
    private float f34619j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f34620k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f34621l;

    public GroundOverlayOptions() {
        this.f34610a = 0.5f;
        this.f34611b = 0.5f;
        this.f34617h = BitmapDescriptorFactory.HUE_RED;
        this.f34621l = true;
    }

    private boolean a(float f6) {
        return f6 < BitmapDescriptorFactory.HUE_RED;
    }

    public GroundOverlayOptions anchor(float f6, float f10) {
        this.f34610a = f6;
        this.f34611b = f10;
        return this;
    }

    public GroundOverlayOptions bearing(float f6) {
        this.f34612c = f6;
        return this;
    }

    public GroundOverlayOptions clickable(boolean z5) {
        this.f34620k = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float getAnchorU() {
        return this.f34610a;
    }

    public float getAnchorV() {
        return this.f34611b;
    }

    public float getBearing() {
        return this.f34612c;
    }

    public LatLngBounds getBounds() {
        return this.f34613d;
    }

    public float getHeight() {
        return this.f34614e;
    }

    public BitmapDescriptor getImage() {
        return this.f34615f;
    }

    public LatLng getLocation() {
        return this.f34616g;
    }

    public float getTransparency() {
        return this.f34617h;
    }

    public float getWidth() {
        return this.f34618i;
    }

    public float getZIndex() {
        return this.f34619j;
    }

    public GroundOverlayOptions image(BitmapDescriptor bitmapDescriptor) {
        if (bitmapDescriptor == null) {
            throw new NullPointerException("image descriptor can not be null.");
        }
        this.f34615f = bitmapDescriptor;
        return this;
    }

    public boolean isClickable() {
        return this.f34620k;
    }

    public boolean isSetPosition() {
        return (this.f34613d == null && this.f34616g == null) ? false : true;
    }

    public boolean isVisible() {
        return this.f34621l;
    }

    public GroundOverlayOptions position(LatLng latLng, float f6) {
        if (this.f34616g != null || this.f34613d != null) {
            throw new IllegalStateException("GroundOverlay location is illegal,position has been set positionFromBounds function,this value can not reassign.");
        }
        if (latLng == null) {
            throw new IllegalArgumentException("Location must be specified");
        }
        if (a(f6)) {
            throw new IllegalArgumentException("GroundOverlay width value is illegal ,this value must be non-negative");
        }
        this.f34616g = latLng;
        this.f34618i = f6;
        this.f34614e = -1.0f;
        return this;
    }

    public GroundOverlayOptions positionFromBounds(LatLngBounds latLngBounds) {
        if (this.f34616g != null) {
            throw new IllegalStateException("Set position from LatLngBounds failed,position has been set by position function,this value can not reassign.");
        }
        this.f34613d = latLngBounds;
        return this;
    }

    public GroundOverlayOptions transparency(float f6) {
        if (f6 > 1.0f) {
            throw new IllegalArgumentException("The transparency value  is illegal,this value must be less than 1");
        }
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            throw new IllegalArgumentException("The transparency value  is illegal,this value must be greater than 0");
        }
        this.f34617h = f6;
        return this;
    }

    public GroundOverlayOptions visible(boolean z5) {
        this.f34621l = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeFloat(2, this.f34610a);
        parcelWrite.writeFloat(3, this.f34611b);
        parcelWrite.writeFloat(4, this.f34612c);
        parcelWrite.writeParcelable(5, this.f34613d, i10, false);
        parcelWrite.writeFloat(6, this.f34614e);
        parcelWrite.writeIBinder(7, this.f34615f.getObject().asBinder(), false);
        parcelWrite.writeParcelable(8, this.f34616g, i10, false);
        parcelWrite.writeFloat(9, this.f34617h);
        parcelWrite.writeFloat(10, this.f34618i);
        parcelWrite.writeFloat(11, this.f34619j);
        parcelWrite.writeBoolean(12, this.f34620k);
        parcelWrite.writeBoolean(13, this.f34621l);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public GroundOverlayOptions zIndex(float f6) {
        this.f34619j = f6;
        return this;
    }

    public GroundOverlayOptions(Parcel parcel) {
        this.f34610a = 0.5f;
        this.f34611b = 0.5f;
        this.f34617h = BitmapDescriptorFactory.HUE_RED;
        this.f34621l = true;
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34610a = parcelReader.readFloat(2, BitmapDescriptorFactory.HUE_RED);
        this.f34611b = parcelReader.readFloat(3, BitmapDescriptorFactory.HUE_RED);
        this.f34612c = parcelReader.readFloat(4, BitmapDescriptorFactory.HUE_RED);
        this.f34613d = (LatLngBounds) parcelReader.readParcelable(5, LatLngBounds.CREATOR, null);
        this.f34614e = parcelReader.readFloat(6, BitmapDescriptorFactory.HUE_RED);
        IBinder readIBinder = parcelReader.readIBinder(7, null);
        if (readIBinder != null) {
            this.f34615f = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(readIBinder));
        }
        this.f34616g = (LatLng) parcelReader.readParcelable(8, LatLng.CREATOR, null);
        this.f34617h = parcelReader.readFloat(9, BitmapDescriptorFactory.HUE_RED);
        this.f34618i = parcelReader.readFloat(10, BitmapDescriptorFactory.HUE_RED);
        this.f34619j = parcelReader.readFloat(11, BitmapDescriptorFactory.HUE_RED);
        this.f34620k = parcelReader.readBoolean(12, true);
        this.f34621l = parcelReader.readBoolean(13, true);
    }

    public GroundOverlayOptions position(LatLng latLng, float f6, float f10) {
        if (this.f34616g != null || this.f34613d != null) {
            throw new IllegalStateException("GroundOverlay location is illegal,position has been set by positionFromBounds function,this value can not reassign.");
        }
        if (a(f6)) {
            throw new IllegalArgumentException("GroundOverlay width value is illegal ,this value must be non-negative");
        }
        if (a(f10)) {
            throw new IllegalArgumentException("GroundOverlay height value is illegal,this value must be non-negative");
        }
        if (latLng == null) {
            throw new IllegalArgumentException("Location must be specified");
        }
        this.f34616g = latLng;
        this.f34618i = f6;
        this.f34614e = f10;
        return this;
    }
}
