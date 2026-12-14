package com.huawei.hms.maps;

import Rh.C;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.huawei.hms.maps.model.CameraPosition;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.LatLngBounds;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public final class HuaweiMapOptions implements Parcelable {
    public static final Parcelable.Creator<HuaweiMapOptions> CREATOR = new Parcelable.Creator<HuaweiMapOptions>() { // from class: com.huawei.hms.maps.HuaweiMapOptions.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HuaweiMapOptions createFromParcel(Parcel parcel) {
            return new HuaweiMapOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public HuaweiMapOptions[] newArray(int i10) {
            return new HuaweiMapOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private int f34433a;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f34434b;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f34435c;

    /* renamed from: d, reason: collision with root package name */
    private CameraPosition f34436d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f34437e;

    /* renamed from: f, reason: collision with root package name */
    private Boolean f34438f;

    /* renamed from: g, reason: collision with root package name */
    private Boolean f34439g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f34440h;

    /* renamed from: i, reason: collision with root package name */
    private Boolean f34441i;

    /* renamed from: j, reason: collision with root package name */
    private Boolean f34442j;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f34443k;

    /* renamed from: l, reason: collision with root package name */
    private Boolean f34444l;
    private Boolean m;
    private Float n;

    /* renamed from: o, reason: collision with root package name */
    private Float f34445o;

    /* renamed from: p, reason: collision with root package name */
    private LatLngBounds f34446p;

    /* renamed from: q, reason: collision with root package name */
    private Boolean f34447q;

    /* renamed from: r, reason: collision with root package name */
    private String f34448r;

    /* renamed from: s, reason: collision with root package name */
    private String f34449s;

    /* renamed from: t, reason: collision with root package name */
    private Boolean f34450t;
    private Boolean u;

    public HuaweiMapOptions() {
        this.f34433a = -1;
        Boolean bool = Boolean.TRUE;
        this.f34437e = bool;
        this.f34438f = bool;
        this.f34439g = bool;
        this.f34440h = bool;
        this.f34441i = bool;
        this.f34442j = bool;
        Boolean bool2 = Boolean.FALSE;
        this.f34443k = bool2;
        this.n = Float.valueOf(3.0f);
        this.f34445o = Float.valueOf(20.0f);
        this.f34446p = null;
        this.f34450t = bool;
        this.u = bool2;
    }

    public static CameraPosition buildCameraPosition(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, R.styleable.MapAttrs);
        LatLng latLng = new LatLng(obtainAttributes.hasValue(R.styleable.MapAttrs_cameraTargetLat) ? obtainAttributes.getFloat(R.styleable.MapAttrs_cameraTargetLat, BitmapDescriptorFactory.HUE_RED) : 0.0f, obtainAttributes.hasValue(R.styleable.MapAttrs_cameraTargetLng) ? obtainAttributes.getFloat(R.styleable.MapAttrs_cameraTargetLng, BitmapDescriptorFactory.HUE_RED) : 0.0f);
        CameraPosition.Builder builder = CameraPosition.builder();
        builder.target(latLng);
        if (obtainAttributes.hasValue(R.styleable.MapAttrs_cameraZoom)) {
            builder.zoom(obtainAttributes.getFloat(R.styleable.MapAttrs_cameraZoom, BitmapDescriptorFactory.HUE_RED));
        }
        if (obtainAttributes.hasValue(R.styleable.MapAttrs_cameraBearing)) {
            builder.bearing(obtainAttributes.getFloat(R.styleable.MapAttrs_cameraBearing, BitmapDescriptorFactory.HUE_RED));
        }
        if (obtainAttributes.hasValue(R.styleable.MapAttrs_cameraTilt)) {
            builder.tilt(obtainAttributes.getFloat(R.styleable.MapAttrs_cameraTilt, BitmapDescriptorFactory.HUE_RED));
        }
        obtainAttributes.recycle();
        return builder.build();
    }

    public static LatLngBounds buildLatLngBounds(Context context, AttributeSet attributeSet) {
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, R.styleable.MapAttrs);
        Float valueOf = obtainAttributes.hasValue(R.styleable.MapAttrs_latLngBoundsSouthWestLatitude) ? Float.valueOf(obtainAttributes.getFloat(R.styleable.MapAttrs_latLngBoundsSouthWestLatitude, BitmapDescriptorFactory.HUE_RED)) : null;
        Float valueOf2 = obtainAttributes.hasValue(R.styleable.MapAttrs_latLngBoundsSouthWestLongitude) ? Float.valueOf(obtainAttributes.getFloat(R.styleable.MapAttrs_latLngBoundsSouthWestLongitude, BitmapDescriptorFactory.HUE_RED)) : null;
        Float valueOf3 = obtainAttributes.hasValue(R.styleable.MapAttrs_latLngBoundsNorthEastLatitude) ? Float.valueOf(obtainAttributes.getFloat(R.styleable.MapAttrs_latLngBoundsNorthEastLatitude, BitmapDescriptorFactory.HUE_RED)) : null;
        Float valueOf4 = obtainAttributes.hasValue(R.styleable.MapAttrs_latLngBoundsNorthEastLongitude) ? Float.valueOf(obtainAttributes.getFloat(R.styleable.MapAttrs_latLngBoundsNorthEastLongitude, BitmapDescriptorFactory.HUE_RED)) : null;
        obtainAttributes.recycle();
        if (valueOf == null || valueOf2 == null || valueOf3 == null || valueOf4 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(valueOf.floatValue(), valueOf2.floatValue()), new LatLng(valueOf3.floatValue(), valueOf4.floatValue()));
    }

    public static HuaweiMapOptions createFromAttributes(Context context, AttributeSet attributeSet) {
        HuaweiMapOptions huaweiMapOptions = new HuaweiMapOptions();
        if (attributeSet == null) {
            LogM.d("ContentValues", "createFromAttributes() attrs is null");
            return huaweiMapOptions;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.MapAttrs, 0, 0);
        try {
            int i10 = obtainStyledAttributes.getInt(R.styleable.MapAttrs_mapType, 1);
            LogM.d("ContentValues", "createFromAttributes() mapyType is " + i10);
            if (i10 != 0 && i10 != 3) {
                i10 = 1;
            }
            huaweiMapOptions.f34433a = i10;
            huaweiMapOptions.f34436d = CameraPosition.createFromAttributes(context, attributeSet);
            huaweiMapOptions.f34437e = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiZoomControls, true));
            huaweiMapOptions.f34438f = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiCompass, true));
            if (obtainStyledAttributes.hasValue(R.styleable.MapAttrs_uiZoomGestures)) {
                huaweiMapOptions.f34440h = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiZoomGestures, true));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.MapAttrs_uiScrollGestures)) {
                huaweiMapOptions.f34439g = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiScrollGestures, true));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.MapAttrs_uiRotateGestures)) {
                huaweiMapOptions.f34442j = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiRotateGestures, true));
            }
            if (obtainStyledAttributes.hasValue(R.styleable.MapAttrs_uiTiltGestures)) {
                huaweiMapOptions.f34441i = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiTiltGestures, true));
            }
            huaweiMapOptions.f34434b = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_zOrderOnTop, false));
            huaweiMapOptions.f34435c = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_useViewLifecycle, true));
            huaweiMapOptions.f34443k = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_liteMode, false));
            huaweiMapOptions.f34447q = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiScrollGesturesDuringRotateOrZoom, false));
            huaweiMapOptions.f34444l = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_uiMapToolbar, false));
            huaweiMapOptions.m = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_ambientEnabled, false));
            huaweiMapOptions.n = Float.valueOf(obtainStyledAttributes.getFloat(R.styleable.MapAttrs_cameraMinZoomPreference, 3.0f));
            huaweiMapOptions.f34445o = Float.valueOf(obtainStyledAttributes.getFloat(R.styleable.MapAttrs_cameraMaxZoomPreference, 22.0f));
            huaweiMapOptions.f34448r = obtainStyledAttributes.getString(R.styleable.MapAttrs_styleId);
            huaweiMapOptions.f34449s = obtainStyledAttributes.getString(R.styleable.MapAttrs_previewId);
            huaweiMapOptions.f34450t = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_styleEnable, true));
            huaweiMapOptions.u = Boolean.valueOf(obtainStyledAttributes.getBoolean(R.styleable.MapAttrs_dark, false));
            huaweiMapOptions.latLngBoundsForCameraTarget(buildLatLngBounds(context, attributeSet));
            obtainStyledAttributes.recycle();
            return huaweiMapOptions;
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public HuaweiMapOptions ambientEnabled(boolean z5) {
        this.m = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions camera(CameraPosition cameraPosition) {
        this.f34436d = cameraPosition;
        return this;
    }

    public HuaweiMapOptions compassEnabled(boolean z5) {
        this.f34438f = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions dark(boolean z5) {
        this.u = Boolean.valueOf(z5);
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Boolean getAmbientEnabled() {
        return Boolean.FALSE;
    }

    public CameraPosition getCamera() {
        return this.f34436d;
    }

    public Boolean getCompassEnabled() {
        return this.f34438f;
    }

    public Boolean getDark() {
        return this.u;
    }

    public LatLngBounds getLatLngBoundsForCameraTarget() {
        return this.f34446p;
    }

    public Boolean getLiteMode() {
        return this.f34443k;
    }

    public Boolean getMapToolbarEnabled() {
        return Boolean.FALSE;
    }

    public int getMapType() {
        return this.f34433a;
    }

    public Float getMaxZoomPreference() {
        return this.f34445o;
    }

    public Float getMinZoomPreference() {
        return this.n;
    }

    public String getPreviewId() {
        return this.f34449s;
    }

    public Boolean getRotateGesturesEnabled() {
        return this.f34442j;
    }

    public Boolean getScrollGesturesEnabled() {
        return this.f34439g;
    }

    public Boolean getStyleEnable() {
        return this.f34450t;
    }

    public String getStyleId() {
        return this.f34448r;
    }

    public Boolean getTiltGesturesEnabled() {
        return this.f34441i;
    }

    public Boolean getUseViewLifecycleInFragment() {
        return this.f34435c;
    }

    public Boolean getZOrderOnTop() {
        return this.f34434b;
    }

    public Boolean getZoomControlsEnabled() {
        return this.f34437e;
    }

    public Boolean getZoomGesturesEnabled() {
        return this.f34440h;
    }

    public HuaweiMapOptions latLngBoundsForCameraTarget(LatLngBounds latLngBounds) {
        this.f34446p = latLngBounds;
        return this;
    }

    public HuaweiMapOptions liteMode(boolean z5) {
        this.f34443k = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions mapToolbarEnabled(boolean z5) {
        this.f34444l = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions mapType(int i10) {
        this.f34433a = i10;
        return this;
    }

    public HuaweiMapOptions maxZoomPreference(float f6) {
        this.f34445o = Float.valueOf(f6);
        return this;
    }

    public HuaweiMapOptions minZoomPreference(float f6) {
        this.n = Float.valueOf(f6);
        return this;
    }

    public HuaweiMapOptions previewId(String str) {
        this.f34449s = str;
        return this;
    }

    public HuaweiMapOptions rotateGesturesEnabled(boolean z5) {
        this.f34442j = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions scrollGesturesEnabled(boolean z5) {
        this.f34439g = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions styleEnable(boolean z5) {
        this.f34450t = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions styleId(String str) {
        this.f34448r = str;
        return this;
    }

    public HuaweiMapOptions tiltGesturesEnabled(boolean z5) {
        this.f34441i = Boolean.valueOf(z5);
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("HuaweiMapOptions{mapType=");
        sb2.append(this.f34433a);
        sb2.append(", zOrderOnTop=");
        sb2.append(this.f34434b);
        sb2.append(", isUseViewLifecycleInFragment=");
        sb2.append(this.f34435c);
        sb2.append(", cameraPosition=");
        sb2.append(this.f34436d);
        sb2.append(", isZoomControlsEnabled=");
        sb2.append(this.f34437e);
        sb2.append(", isCompassEnabled=");
        sb2.append(this.f34438f);
        sb2.append(", isScrollGesturesEnabled=");
        sb2.append(this.f34439g);
        sb2.append(", isZoomGesturesEnabled=");
        sb2.append(this.f34440h);
        sb2.append(", isTiltGesturesEnabled=");
        sb2.append(this.f34441i);
        sb2.append(", isRotateGesturesEnabled=");
        sb2.append(this.f34442j);
        sb2.append(", isLiteMode=");
        sb2.append(this.f34443k);
        sb2.append(", isMapToolbarEnabled=");
        sb2.append(this.f34444l);
        sb2.append(", isAmbientEnabled=");
        sb2.append(this.m);
        sb2.append(", minZoomLevel=");
        sb2.append(this.n);
        sb2.append(", maxZoomLevel=");
        sb2.append(this.f34445o);
        sb2.append(", latLngBounds=");
        sb2.append(this.f34446p);
        sb2.append(", styleId=");
        sb2.append(this.f34448r);
        sb2.append(", previewId=");
        return C.s(sb2, this.f34449s, '}');
    }

    public HuaweiMapOptions useViewLifecycleInFragment(boolean z5) {
        this.f34435c = Boolean.valueOf(z5);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeInt(2, this.f34433a);
        parcelWrite.writeBooleanObject(3, this.f34434b);
        parcelWrite.writeBooleanObject(4, this.f34435c);
        parcelWrite.writeBooleanObject(5, this.f34437e);
        parcelWrite.writeBooleanObject(6, this.f34438f);
        parcelWrite.writeBooleanObject(7, this.f34439g);
        parcelWrite.writeBooleanObject(8, this.f34440h);
        parcelWrite.writeBooleanObject(9, this.f34441i);
        parcelWrite.writeBooleanObject(10, this.f34442j);
        parcelWrite.writeBooleanObject(11, this.f34443k);
        parcelWrite.writeBooleanObject(12, this.f34444l);
        parcelWrite.writeBooleanObject(13, this.m);
        parcelWrite.writeFloatObject(14, this.n, true);
        parcelWrite.writeFloatObject(15, this.f34445o, true);
        parcelWrite.writeParcelable(16, this.f34446p, i10, false);
        parcelWrite.writeParcelable(17, this.f34436d, i10, false);
        parcelWrite.writeBooleanObject(18, this.f34447q);
        parcelWrite.writeString(19, this.f34448r, false);
        parcelWrite.writeString(20, this.f34449s, false);
        parcelWrite.writeBooleanObject(21, this.f34450t, false);
        parcelWrite.writeBooleanObject(22, this.u, false);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public HuaweiMapOptions zOrderOnTop(boolean z5) {
        this.f34434b = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions zoomControlsEnabled(boolean z5) {
        this.f34437e = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions zoomGesturesEnabled(boolean z5) {
        this.f34440h = Boolean.valueOf(z5);
        return this;
    }

    public HuaweiMapOptions(Parcel parcel) {
        this.f34433a = -1;
        Boolean bool = Boolean.TRUE;
        this.f34437e = bool;
        this.f34438f = bool;
        this.f34439g = bool;
        this.f34440h = bool;
        this.f34441i = bool;
        this.f34442j = bool;
        Boolean bool2 = Boolean.FALSE;
        this.f34443k = bool2;
        this.n = Float.valueOf(3.0f);
        this.f34445o = Float.valueOf(20.0f);
        this.f34446p = null;
        this.f34450t = bool;
        this.u = bool2;
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34433a = parcelReader.readInt(2, this.f34433a);
        this.f34434b = parcelReader.readBooleanObject(3, null);
        this.f34435c = parcelReader.readBooleanObject(4, null);
        this.f34437e = parcelReader.readBooleanObject(5, null);
        this.f34438f = parcelReader.readBooleanObject(6, null);
        this.f34439g = parcelReader.readBooleanObject(7, null);
        this.f34440h = parcelReader.readBooleanObject(8, null);
        this.f34441i = parcelReader.readBooleanObject(9, null);
        this.f34442j = parcelReader.readBooleanObject(10, null);
        this.f34443k = parcelReader.readBooleanObject(11, null);
        this.f34444l = parcelReader.readBooleanObject(12, null);
        this.m = parcelReader.readBooleanObject(13, null);
        this.n = parcelReader.readFloatObject(14, null);
        this.f34445o = parcelReader.readFloatObject(15, null);
        this.f34446p = (LatLngBounds) parcelReader.readParcelable(16, LatLngBounds.CREATOR, null);
        this.f34436d = (CameraPosition) parcelReader.readParcelable(17, CameraPosition.CREATOR, null);
        this.f34447q = parcelReader.readBooleanObject(18, null);
        this.f34448r = parcelReader.createString(19, null);
        this.f34449s = parcelReader.createString(20, null);
        this.f34450t = parcelReader.readBooleanObject(21, null);
        this.u = parcelReader.readBooleanObject(22, null);
    }
}
