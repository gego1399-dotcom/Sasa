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
public class PolylineOptions implements Parcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = new Parcelable.Creator<PolylineOptions>() { // from class: com.huawei.hms.maps.model.PolylineOptions.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PolylineOptions createFromParcel(Parcel parcel) {
            return new PolylineOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PolylineOptions[] newArray(int i10) {
            return new PolylineOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final List<LatLng> f34688a;

    /* renamed from: b, reason: collision with root package name */
    private int f34689b;

    /* renamed from: c, reason: collision with root package name */
    private float f34690c;

    /* renamed from: d, reason: collision with root package name */
    private float f34691d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f34692e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f34693f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f34694g;

    /* renamed from: h, reason: collision with root package name */
    private Cap f34695h;

    /* renamed from: i, reason: collision with root package name */
    private Cap f34696i;

    /* renamed from: j, reason: collision with root package name */
    private int f34697j;

    /* renamed from: k, reason: collision with root package name */
    private List<PatternItem> f34698k;

    /* renamed from: l, reason: collision with root package name */
    private List<Integer> f34699l;
    private boolean m;

    public PolylineOptions() {
        this.f34688a = new ArrayList();
        this.f34690c = 10.0f;
        this.f34689b = -16777216;
        this.f34693f = false;
        this.f34694g = false;
        this.f34692e = true;
        this.f34695h = new ButtCap();
        this.f34696i = new ButtCap();
        this.f34697j = 0;
        this.f34698k = null;
        this.f34699l = new ArrayList();
        this.m = false;
    }

    public PolylineOptions add(LatLng latLng) {
        this.f34688a.add(latLng);
        return this;
    }

    public PolylineOptions addAll(Iterable<LatLng> iterable) {
        Iterator<LatLng> it = iterable.iterator();
        while (it.hasNext()) {
            this.f34688a.add(it.next());
        }
        return this;
    }

    public PolylineOptions clickable(boolean z5) {
        this.f34693f = z5;
        return this;
    }

    public PolylineOptions color(int i10) {
        this.f34689b = i10;
        return this;
    }

    public PolylineOptions colorValues(List<Integer> list) {
        if (list != null && list.size() > 1) {
            ArrayList arrayList = new ArrayList(list);
            this.f34699l = arrayList;
            if (arrayList.size() >= 100000) {
                ArrayList arrayList2 = new ArrayList(this.f34699l);
                this.f34699l.clear();
                this.f34699l.addAll(arrayList2.subList(0, 99999));
            }
        }
        return this;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PolylineOptions endCap(Cap cap) {
        this.f34696i = cap;
        return this;
    }

    public PolylineOptions geodesic(boolean z5) {
        this.f34694g = z5;
        return this;
    }

    public int getColor() {
        return this.f34689b;
    }

    public List<Integer> getColorValues() {
        return this.f34699l;
    }

    public Cap getEndCap() {
        return this.f34696i;
    }

    public int getJointType() {
        return this.f34697j;
    }

    public List<PatternItem> getPattern() {
        return this.f34698k;
    }

    public List<LatLng> getPoints() {
        return this.f34688a;
    }

    public Cap getStartCap() {
        return this.f34695h;
    }

    public float getWidth() {
        return this.f34690c;
    }

    public float getZIndex() {
        return this.f34691d;
    }

    public PolylineOptions gradient(boolean z5) {
        this.m = z5;
        return this;
    }

    public boolean isClickable() {
        return this.f34693f;
    }

    public boolean isGeodesic() {
        return this.f34694g;
    }

    public boolean isGradient() {
        return this.m;
    }

    public boolean isVisible() {
        return this.f34692e;
    }

    public PolylineOptions jointType(int i10) {
        this.f34697j = i10;
        return this;
    }

    public PolylineOptions pattern(List<PatternItem> list) {
        this.f34698k = list;
        return this;
    }

    public PolylineOptions startCap(Cap cap) {
        this.f34695h = cap;
        return this;
    }

    public PolylineOptions visible(boolean z5) {
        this.f34692e = z5;
        return this;
    }

    public PolylineOptions width(float f6) {
        this.f34690c = f6;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeTypedList(2, this.f34688a, false);
        parcelWrite.writeInt(3, this.f34689b);
        parcelWrite.writeFloat(4, this.f34690c);
        parcelWrite.writeFloat(5, this.f34691d);
        parcelWrite.writeBoolean(6, this.f34692e);
        parcelWrite.writeBoolean(7, this.f34693f);
        parcelWrite.writeBoolean(8, this.f34694g);
        parcelWrite.writeParcelable(9, this.f34695h, i10, false);
        parcelWrite.writeParcelable(10, this.f34696i, i10, false);
        parcelWrite.writeInt(11, this.f34697j);
        parcelWrite.writeTypedList(12, this.f34698k, false);
        parcelWrite.writeIntegerList(13, this.f34699l, false);
        parcelWrite.writeBoolean(14, this.m);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public PolylineOptions zIndex(float f6) {
        this.f34691d = f6;
        return this;
    }

    public PolylineOptions(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34688a = parcelReader.createTypedList(2, LatLng.CREATOR, new ArrayList());
        this.f34689b = parcelReader.readInt(3, 0);
        this.f34690c = parcelReader.readFloat(4, 10.0f);
        this.f34691d = parcelReader.readFloat(5, BitmapDescriptorFactory.HUE_RED);
        this.f34692e = parcelReader.readBoolean(6, true);
        this.f34693f = parcelReader.readBoolean(7, false);
        this.f34694g = parcelReader.readBoolean(8, false);
        Parcelable.Creator<Cap> creator = Cap.CREATOR;
        this.f34695h = (Cap) parcelReader.readParcelable(9, creator, null);
        this.f34696i = (Cap) parcelReader.readParcelable(10, creator, null);
        this.f34697j = parcelReader.readInt(11, 0);
        this.f34698k = parcelReader.createTypedList(12, PatternItem.CREATOR, null);
        this.f34699l = parcelReader.createIntegerList(13, new ArrayList<>());
        this.m = parcelReader.readBoolean(14, false);
    }

    public PolylineOptions add(LatLng... latLngArr) {
        this.f34688a.addAll(Arrays.asList(latLngArr));
        return this;
    }
}
