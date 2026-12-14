package com.huawei.hms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class PolygonOptions implements Parcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new Parcelable.Creator<PolygonOptions>() { // from class: com.huawei.hms.maps.model.PolygonOptions.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PolygonOptions createFromParcel(Parcel parcel) {
            return new PolygonOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PolygonOptions[] newArray(int i10) {
            return new PolygonOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final List<LatLng> f34676a;

    /* renamed from: b, reason: collision with root package name */
    private final List<List<LatLng>> f34677b;

    /* renamed from: c, reason: collision with root package name */
    private float f34678c;

    /* renamed from: d, reason: collision with root package name */
    private int f34679d;

    /* renamed from: e, reason: collision with root package name */
    private int f34680e;

    /* renamed from: f, reason: collision with root package name */
    private float f34681f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f34682g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f34683h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f34684i;

    /* renamed from: j, reason: collision with root package name */
    private int f34685j;

    /* renamed from: k, reason: collision with root package name */
    private List<PatternItem> f34686k;

    public PolygonOptions() {
        this.f34678c = 10.0f;
        this.f34679d = -16777216;
        this.f34680e = 0;
        this.f34681f = BitmapDescriptorFactory.HUE_RED;
        this.f34682g = true;
        this.f34683h = false;
        this.f34684i = false;
        this.f34685j = 0;
        this.f34686k = null;
        this.f34676a = new ArrayList();
        this.f34677b = new ArrayList();
        this.f34686k = new ArrayList();
    }

    public PolygonOptions add(LatLng latLng) {
        this.f34676a.add(latLng);
        return this;
    }

    public PolygonOptions addAll(Iterable<LatLng> iterable) {
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.f34676a.add(it.next());
        }
        return this;
    }

    public PolygonOptions addHole(Iterable<LatLng> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.f34677b.add(arrayList);
        return this;
    }

    public PolygonOptions clickable(boolean z5) {
        this.f34684i = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PolygonOptions fillColor(int i10) {
        this.f34680e = i10;
        return this;
    }

    public PolygonOptions geodesic(boolean z5) {
        this.f34683h = z5;
        return this;
    }

    public int getFillColor() {
        return this.f34680e;
    }

    public List<List<LatLng>> getHoles() {
        return this.f34677b;
    }

    public List<LatLng> getPoints() {
        return this.f34676a;
    }

    public int getStrokeColor() {
        return this.f34679d;
    }

    public int getStrokeJointType() {
        return this.f34685j;
    }

    public List<PatternItem> getStrokePattern() {
        return this.f34686k;
    }

    public float getStrokeWidth() {
        return this.f34678c;
    }

    public float getZIndex() {
        return this.f34681f;
    }

    public boolean isClickable() {
        return this.f34684i;
    }

    public boolean isGeodesic() {
        return this.f34683h;
    }

    public boolean isVisible() {
        return this.f34682g;
    }

    public PolygonOptions strokeColor(int i10) {
        this.f34679d = i10;
        return this;
    }

    public PolygonOptions strokeJointType(int i10) {
        this.f34685j = i10;
        return this;
    }

    public PolygonOptions strokePattern(List<PatternItem> list) {
        this.f34686k = list;
        return this;
    }

    public PolygonOptions strokeWidth(float f6) {
        this.f34678c = f6;
        return this;
    }

    public PolygonOptions visible(boolean z5) {
        this.f34682g = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeTypedList(2, this.f34676a, false);
        parcelWrite.writeList(3, this.f34677b, false);
        parcelWrite.writeFloat(4, this.f34678c);
        parcelWrite.writeInt(5, this.f34679d);
        parcelWrite.writeInt(6, this.f34680e);
        parcelWrite.writeFloat(7, this.f34681f);
        parcelWrite.writeBoolean(8, this.f34682g);
        parcelWrite.writeBoolean(9, this.f34683h);
        parcelWrite.writeBoolean(10, this.f34684i);
        parcelWrite.writeInt(11, this.f34685j);
        parcelWrite.writeTypedList(12, this.f34686k, false);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public PolygonOptions zIndex(float f6) {
        this.f34681f = f6;
        return this;
    }

    public PolygonOptions(Parcel parcel) {
        this.f34678c = 10.0f;
        this.f34679d = -16777216;
        this.f34680e = 0;
        this.f34681f = BitmapDescriptorFactory.HUE_RED;
        this.f34682g = true;
        this.f34683h = false;
        this.f34684i = false;
        this.f34685j = 0;
        this.f34686k = null;
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34676a = parcelReader.createTypedList(2, LatLng.CREATOR, new ArrayList());
        ArrayList arrayList = new ArrayList();
        parcelReader.readList(3, arrayList, LatLng.class.getClassLoader());
        this.f34677b = arrayList;
        this.f34678c = parcelReader.readFloat(4, BitmapDescriptorFactory.HUE_RED);
        this.f34679d = parcelReader.readInt(5, 0);
        this.f34680e = parcelReader.readInt(6, 0);
        this.f34681f = parcelReader.readFloat(7, BitmapDescriptorFactory.HUE_RED);
        this.f34682g = parcelReader.readBoolean(8, true);
        this.f34683h = parcelReader.readBoolean(9, true);
        this.f34684i = parcelReader.readBoolean(10, true);
        this.f34685j = parcelReader.readInt(11, 0);
        this.f34686k = parcelReader.createTypedList(12, PatternItem.CREATOR, null);
    }

    public PolygonOptions add(LatLng... latLngArr) {
        this.f34676a.addAll(Arrays.asList(latLngArr));
        return this;
    }
}
