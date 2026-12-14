package com.huawei.hms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.feature.dynamic.IObjectWrapper;

/* loaded from: classes4.dex */
public class MarkerOptions implements Parcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new Parcelable.Creator<MarkerOptions>() { // from class: com.huawei.hms.maps.model.MarkerOptions.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MarkerOptions createFromParcel(Parcel parcel) {
            return new MarkerOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MarkerOptions[] newArray(int i10) {
            return new MarkerOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private LatLng f34654a;

    /* renamed from: b, reason: collision with root package name */
    private String f34655b;

    /* renamed from: c, reason: collision with root package name */
    private String f34656c;

    /* renamed from: d, reason: collision with root package name */
    private BitmapDescriptor f34657d;

    /* renamed from: e, reason: collision with root package name */
    private float f34658e;

    /* renamed from: f, reason: collision with root package name */
    private float f34659f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f34660g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f34661h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f34662i;

    /* renamed from: j, reason: collision with root package name */
    private float f34663j;

    /* renamed from: k, reason: collision with root package name */
    private float f34664k;

    /* renamed from: l, reason: collision with root package name */
    private float f34665l;
    private float m;
    private float n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f34666o;

    /* renamed from: p, reason: collision with root package name */
    private float f34667p;

    /* renamed from: q, reason: collision with root package name */
    private float f34668q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f34669r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f34670s;

    public MarkerOptions() {
        this.f34658e = 0.5f;
        this.f34659f = 1.0f;
        this.f34661h = true;
        this.f34662i = false;
        this.f34663j = BitmapDescriptorFactory.HUE_RED;
        this.f34664k = 0.5f;
        this.f34665l = BitmapDescriptorFactory.HUE_RED;
        this.m = 1.0f;
        this.f34666o = false;
        this.f34667p = 0.5f;
        this.f34668q = 1.0f;
        this.f34669r = true;
        this.f34670s = true;
    }

    public MarkerOptions alpha(float f6) {
        this.m = f6;
        return this;
    }

    @Deprecated
    public MarkerOptions anchor(float f6, float f10) {
        this.f34669r = false;
        this.f34658e = f6;
        this.f34659f = f10;
        return this;
    }

    public MarkerOptions anchorMarker(float f6, float f10) {
        this.f34669r = true;
        this.f34667p = f6;
        this.f34668q = f10;
        return this;
    }

    public MarkerOptions clickable(boolean z5) {
        this.f34670s = z5;
        return this;
    }

    public MarkerOptions clusterable(boolean z5) {
        this.f34666o = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MarkerOptions draggable(boolean z5) {
        this.f34660g = z5;
        return this;
    }

    public MarkerOptions flat(boolean z5) {
        this.f34662i = z5;
        return this;
    }

    public float getAlpha() {
        return this.m;
    }

    @Deprecated
    public float getAnchorU() {
        return this.f34658e;
    }

    @Deprecated
    public float getAnchorV() {
        return this.f34659f;
    }

    public BitmapDescriptor getIcon() {
        return this.f34657d;
    }

    public float getInfoWindowAnchorU() {
        return this.f34664k;
    }

    public float getInfoWindowAnchorV() {
        return this.f34665l;
    }

    public float getMarkerAnchorU() {
        return this.f34667p;
    }

    public float getMarkerAnchorV() {
        return this.f34668q;
    }

    public final LatLng getPosition() {
        return this.f34654a;
    }

    public float getRotation() {
        return this.f34663j;
    }

    public String getSnippet() {
        return this.f34656c;
    }

    public String getTitle() {
        return this.f34655b;
    }

    public float getZIndex() {
        return this.n;
    }

    public MarkerOptions icon(BitmapDescriptor bitmapDescriptor) {
        this.f34657d = bitmapDescriptor;
        return this;
    }

    public MarkerOptions infoWindowAnchor(float f6, float f10) {
        this.f34664k = f6;
        this.f34665l = f10;
        return this;
    }

    public boolean isClickable() {
        return this.f34670s;
    }

    public boolean isDraggable() {
        return this.f34660g;
    }

    public boolean isFlat() {
        return this.f34662i;
    }

    public boolean isNewAnchorSetting() {
        return this.f34669r;
    }

    public boolean isVisible() {
        return this.f34661h;
    }

    public boolean ismClusterable() {
        return this.f34666o;
    }

    public MarkerOptions position(LatLng latLng) {
        this.f34654a = latLng;
        return this;
    }

    public MarkerOptions rotation(float f6) {
        this.f34663j = f6;
        return this;
    }

    public MarkerOptions snippet(String str) {
        this.f34656c = str;
        return this;
    }

    public MarkerOptions title(String str) {
        this.f34655b = str;
        return this;
    }

    public MarkerOptions visible(boolean z5) {
        this.f34661h = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeParcelable(2, this.f34654a, i10, false);
        parcelWrite.writeString(3, this.f34655b, false);
        parcelWrite.writeString(4, this.f34656c, false);
        parcelWrite.writeFloat(5, this.f34658e);
        parcelWrite.writeFloat(6, this.f34659f);
        parcelWrite.writeBoolean(7, this.f34660g);
        parcelWrite.writeBoolean(8, this.f34661h);
        parcelWrite.writeBoolean(9, this.f34662i);
        parcelWrite.writeFloat(10, this.f34663j);
        parcelWrite.writeFloat(11, this.f34664k);
        parcelWrite.writeFloat(12, this.f34665l);
        parcelWrite.writeFloat(13, this.m);
        parcelWrite.writeFloat(14, this.n);
        parcelWrite.writeBoolean(15, this.f34666o);
        BitmapDescriptor bitmapDescriptor = this.f34657d;
        parcelWrite.writeIBinder(16, bitmapDescriptor != null ? bitmapDescriptor.getObject().asBinder() : null, true);
        parcelWrite.writeFloat(17, this.f34667p);
        parcelWrite.writeFloat(18, this.f34668q);
        parcelWrite.writeBoolean(19, this.f34669r);
        parcelWrite.writeBoolean(20, this.f34670s);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public MarkerOptions zIndex(float f6) {
        this.n = f6;
        return this;
    }

    public MarkerOptions(Parcel parcel) {
        this.f34658e = 0.5f;
        this.f34659f = 1.0f;
        this.f34661h = true;
        this.f34662i = false;
        this.f34663j = BitmapDescriptorFactory.HUE_RED;
        this.f34664k = 0.5f;
        this.f34665l = BitmapDescriptorFactory.HUE_RED;
        this.m = 1.0f;
        this.f34666o = false;
        this.f34667p = 0.5f;
        this.f34668q = 1.0f;
        this.f34669r = true;
        this.f34670s = true;
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34654a = (LatLng) parcelReader.readParcelable(2, LatLng.CREATOR, null);
        this.f34655b = parcelReader.createString(3, null);
        this.f34656c = parcelReader.createString(4, null);
        this.f34658e = parcelReader.readFloat(5, BitmapDescriptorFactory.HUE_RED);
        this.f34659f = parcelReader.readFloat(6, BitmapDescriptorFactory.HUE_RED);
        this.f34660g = parcelReader.readBoolean(7, true);
        this.f34661h = parcelReader.readBoolean(8, true);
        this.f34662i = parcelReader.readBoolean(9, true);
        this.f34663j = parcelReader.readFloat(10, BitmapDescriptorFactory.HUE_RED);
        this.f34664k = parcelReader.readFloat(11, BitmapDescriptorFactory.HUE_RED);
        this.f34665l = parcelReader.readFloat(12, BitmapDescriptorFactory.HUE_RED);
        this.m = parcelReader.readFloat(13, BitmapDescriptorFactory.HUE_RED);
        this.n = parcelReader.readFloat(14, BitmapDescriptorFactory.HUE_RED);
        this.f34666o = parcelReader.readBoolean(15, false);
        IBinder readIBinder = parcelReader.readIBinder(16, null);
        if (readIBinder != null) {
            this.f34657d = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(readIBinder));
        }
        this.f34667p = parcelReader.readFloat(17, BitmapDescriptorFactory.HUE_RED);
        this.f34668q = parcelReader.readFloat(18, BitmapDescriptorFactory.HUE_RED);
        this.f34669r = parcelReader.readBoolean(19, false);
        this.f34670s = parcelReader.readBoolean(20, true);
    }
}
