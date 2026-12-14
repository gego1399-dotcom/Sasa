package com.huawei.hms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.maps.model.LatLng;
import com.huawei.hms.maps.model.StreetViewPanoramaCamera;
import com.huawei.hms.maps.model.StreetViewSource;

@Deprecated
/* loaded from: classes4.dex */
public final class StreetViewPanoramaOptions implements Parcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = new Parcelable.Creator<StreetViewPanoramaOptions>() { // from class: com.huawei.hms.maps.StreetViewPanoramaOptions.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreetViewPanoramaOptions createFromParcel(Parcel parcel) {
            return new StreetViewPanoramaOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StreetViewPanoramaOptions[] newArray(int i10) {
            return new StreetViewPanoramaOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private StreetViewPanoramaCamera f34492a;

    /* renamed from: b, reason: collision with root package name */
    private String f34493b;

    /* renamed from: c, reason: collision with root package name */
    private LatLng f34494c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f34495d;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f34496e;

    /* renamed from: f, reason: collision with root package name */
    private Boolean f34497f;

    /* renamed from: g, reason: collision with root package name */
    private Boolean f34498g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f34499h;

    /* renamed from: i, reason: collision with root package name */
    private Boolean f34500i;

    /* renamed from: j, reason: collision with root package name */
    private StreetViewSource f34501j;

    public StreetViewPanoramaOptions() {
        Boolean bool = Boolean.TRUE;
        this.f34496e = bool;
        this.f34497f = bool;
        this.f34498g = bool;
        this.f34499h = bool;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Boolean getPanningGesturesEnabled() {
        return this.f34498g;
    }

    public String getPanoramaId() {
        return this.f34493b;
    }

    public LatLng getPosition() {
        return this.f34494c;
    }

    public Integer getRadius() {
        return this.f34495d;
    }

    public StreetViewSource getSource() {
        return this.f34501j;
    }

    public Boolean getStreetNamesEnabled() {
        return this.f34499h;
    }

    public StreetViewPanoramaCamera getStreetViewPanoramaCamera() {
        return this.f34492a;
    }

    public Boolean getUseViewLifecycleInFragment() {
        return this.f34500i;
    }

    public Boolean getUserNavigationEnabled() {
        return this.f34496e;
    }

    public Boolean getZoomGesturesEnabled() {
        return this.f34497f;
    }

    public StreetViewPanoramaOptions panningGesturesEnabled(boolean z5) {
        this.f34498g = Boolean.valueOf(z5);
        return this;
    }

    public StreetViewPanoramaOptions panoramaCamera(StreetViewPanoramaCamera streetViewPanoramaCamera) {
        this.f34492a = streetViewPanoramaCamera;
        return this;
    }

    public StreetViewPanoramaOptions panoramaId(String str) {
        this.f34493b = str;
        return this;
    }

    public StreetViewPanoramaOptions position(LatLng latLng) {
        this.f34494c = latLng;
        return this;
    }

    public StreetViewPanoramaOptions streetNamesEnabled(boolean z5) {
        this.f34499h = Boolean.valueOf(z5);
        return this;
    }

    public String toString() {
        return "";
    }

    public StreetViewPanoramaOptions useViewLifecycleInFragment(boolean z5) {
        this.f34500i = Boolean.valueOf(z5);
        return this;
    }

    public StreetViewPanoramaOptions userNavigationEnabled(boolean z5) {
        this.f34496e = Boolean.valueOf(z5);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
    }

    public StreetViewPanoramaOptions zoomGesturesEnabled(boolean z5) {
        this.f34497f = Boolean.valueOf(z5);
        return this;
    }

    public StreetViewPanoramaOptions(Parcel parcel) {
        Boolean bool = Boolean.TRUE;
        this.f34496e = bool;
        this.f34497f = bool;
        this.f34498g = bool;
        this.f34499h = bool;
    }

    public StreetViewPanoramaOptions position(LatLng latLng, StreetViewSource streetViewSource) {
        this.f34494c = latLng;
        this.f34501j = streetViewSource;
        return this;
    }

    public StreetViewPanoramaOptions position(LatLng latLng, Integer num) {
        this.f34494c = latLng;
        this.f34495d = num;
        return this;
    }

    public StreetViewPanoramaOptions position(LatLng latLng, Integer num, StreetViewSource streetViewSource) {
        this.f34494c = latLng;
        this.f34495d = num;
        this.f34501j = streetViewSource;
        return this;
    }
}
