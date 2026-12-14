package com.huawei.hms.maps.model;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.maps.utils.LogM;

/* loaded from: classes4.dex */
public class CameraUpdateParam implements Parcelable {
    public static final Parcelable.Creator<CameraUpdateParam> CREATOR = new Parcelable.Creator<CameraUpdateParam>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraUpdateParam createFromParcel(Parcel parcel) {
            return new CameraUpdateParam(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CameraUpdateParam[] newArray(int i10) {
            return new CameraUpdateParam[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private CameraPosition f34571a;

    /* renamed from: b, reason: collision with root package name */
    private LatLng f34572b;

    /* renamed from: c, reason: collision with root package name */
    private NewLatLngBounds f34573c;

    /* renamed from: d, reason: collision with root package name */
    private NewLatLngBoundsWidthHeight f34574d;

    /* renamed from: e, reason: collision with root package name */
    private NewLatLngZoom f34575e;

    /* renamed from: f, reason: collision with root package name */
    private ScrollBy f34576f;

    /* renamed from: g, reason: collision with root package name */
    private ZoomByWithFocus f34577g;

    /* renamed from: h, reason: collision with root package name */
    private ZoomBy f34578h;

    /* renamed from: i, reason: collision with root package name */
    private ZoomTo f34579i;

    public static class NewLatLngBounds implements Parcelable {
        public static final Parcelable.Creator<NewLatLngBounds> CREATOR = new Parcelable.Creator<NewLatLngBounds>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.NewLatLngBounds.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NewLatLngBounds createFromParcel(Parcel parcel) {
                return new NewLatLngBounds(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NewLatLngBounds[] newArray(int i10) {
                return new NewLatLngBounds[i10];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private LatLngBounds f34580a;

        /* renamed from: b, reason: collision with root package name */
        private int f34581b;

        public NewLatLngBounds() {
            this.f34580a = null;
            this.f34581b = Integer.MAX_VALUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LatLngBounds getBounds() {
            return this.f34580a;
        }

        public int getPadding() {
            return this.f34581b;
        }

        public void setBounds(LatLngBounds latLngBounds) {
            this.f34580a = latLngBounds;
        }

        public void setPadding(int i10) {
            this.f34581b = i10;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            ParcelWrite parcelWrite = new ParcelWrite(parcel);
            int beginObjectHeader = parcelWrite.beginObjectHeader();
            parcelWrite.writeParcelable(2, this.f34580a, i10, false);
            parcelWrite.writeInt(3, this.f34581b);
            parcelWrite.finishObjectHeader(beginObjectHeader);
        }

        public NewLatLngBounds(Parcel parcel) {
            this.f34580a = null;
            this.f34581b = Integer.MAX_VALUE;
            ParcelReader parcelReader = new ParcelReader(parcel);
            this.f34580a = (LatLngBounds) parcelReader.readParcelable(2, LatLngBounds.CREATOR, null);
            this.f34581b = parcelReader.readInt(3, this.f34581b);
        }

        public NewLatLngBounds(LatLngBounds latLngBounds, int i10) {
            this.f34580a = latLngBounds;
            this.f34581b = i10;
        }
    }

    public static class NewLatLngBoundsWidthHeight implements Parcelable {
        public static final Parcelable.Creator<NewLatLngBoundsWidthHeight> CREATOR = new Parcelable.Creator<NewLatLngBoundsWidthHeight>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.NewLatLngBoundsWidthHeight.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NewLatLngBoundsWidthHeight createFromParcel(Parcel parcel) {
                return new NewLatLngBoundsWidthHeight(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NewLatLngBoundsWidthHeight[] newArray(int i10) {
                return new NewLatLngBoundsWidthHeight[i10];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private LatLngBounds f34582a;

        /* renamed from: b, reason: collision with root package name */
        private int f34583b;

        /* renamed from: c, reason: collision with root package name */
        private int f34584c;

        /* renamed from: d, reason: collision with root package name */
        private int f34585d;

        public NewLatLngBoundsWidthHeight() {
            this.f34582a = null;
            this.f34583b = Integer.MAX_VALUE;
            this.f34584c = Integer.MAX_VALUE;
            this.f34585d = Integer.MAX_VALUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LatLngBounds getBounds() {
            return this.f34582a;
        }

        public int getHeight() {
            return this.f34585d;
        }

        public int getPadding() {
            return this.f34583b;
        }

        public int getWidth() {
            return this.f34584c;
        }

        public void setBounds(LatLngBounds latLngBounds) {
            this.f34582a = latLngBounds;
        }

        public void setHeight(int i10) {
            this.f34585d = i10;
        }

        public void setPadding(int i10) {
            this.f34583b = i10;
        }

        public void setWidth(int i10) {
            this.f34584c = i10;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            ParcelWrite parcelWrite = new ParcelWrite(parcel);
            int beginObjectHeader = parcelWrite.beginObjectHeader();
            parcelWrite.writeParcelable(2, this.f34582a, i10, false);
            parcelWrite.writeInt(3, this.f34583b);
            parcelWrite.writeInt(4, this.f34584c);
            parcelWrite.writeInt(5, this.f34585d);
            parcelWrite.finishObjectHeader(beginObjectHeader);
        }

        public NewLatLngBoundsWidthHeight(Parcel parcel) {
            this.f34582a = null;
            this.f34583b = Integer.MAX_VALUE;
            this.f34584c = Integer.MAX_VALUE;
            this.f34585d = Integer.MAX_VALUE;
            ParcelReader parcelReader = new ParcelReader(parcel);
            this.f34582a = (LatLngBounds) parcelReader.readParcelable(2, LatLngBounds.CREATOR, null);
            this.f34583b = parcelReader.readInt(3, this.f34583b);
            this.f34584c = parcelReader.readInt(4, this.f34584c);
            this.f34585d = parcelReader.readInt(5, this.f34585d);
        }

        public NewLatLngBoundsWidthHeight(LatLngBounds latLngBounds, int i10, int i11, int i12) {
            this.f34582a = latLngBounds;
            this.f34584c = i10;
            this.f34585d = i11;
            this.f34583b = i12;
        }
    }

    public static class NewLatLngZoom implements Parcelable {
        public static final Parcelable.Creator<NewLatLngZoom> CREATOR = new Parcelable.Creator<NewLatLngZoom>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.NewLatLngZoom.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NewLatLngZoom createFromParcel(Parcel parcel) {
                return new NewLatLngZoom(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public NewLatLngZoom[] newArray(int i10) {
                return new NewLatLngZoom[i10];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private LatLng f34586a;

        /* renamed from: b, reason: collision with root package name */
        private float f34587b;

        public NewLatLngZoom() {
            this.f34586a = null;
            this.f34587b = -1.0f;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public LatLng getLatLng() {
            return this.f34586a;
        }

        public float getZoom() {
            return this.f34587b;
        }

        public void setLatLng(LatLng latLng) {
            this.f34586a = latLng;
        }

        public void setZoom(float f6) {
            this.f34587b = f6;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            ParcelWrite parcelWrite = new ParcelWrite(parcel);
            int beginObjectHeader = parcelWrite.beginObjectHeader();
            parcelWrite.writeParcelable(2, this.f34586a, i10, false);
            parcelWrite.writeFloat(3, this.f34587b);
            parcelWrite.finishObjectHeader(beginObjectHeader);
        }

        public NewLatLngZoom(Parcel parcel) {
            this.f34586a = null;
            this.f34587b = -1.0f;
            ParcelReader parcelReader = new ParcelReader(parcel);
            this.f34586a = (LatLng) parcelReader.readParcelable(2, LatLng.CREATOR, null);
            this.f34587b = parcelReader.readFloat(3, this.f34587b);
        }

        public NewLatLngZoom(LatLng latLng, float f6) {
            this.f34586a = latLng;
            this.f34587b = f6;
        }
    }

    public static class ScrollBy implements Parcelable {
        public static final Parcelable.Creator<ScrollBy> CREATOR = new Parcelable.Creator<ScrollBy>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.ScrollBy.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ScrollBy createFromParcel(Parcel parcel) {
                return new ScrollBy(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ScrollBy[] newArray(int i10) {
                return new ScrollBy[i10];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private float f34588a;

        /* renamed from: b, reason: collision with root package name */
        private float f34589b;

        public ScrollBy() {
            this.f34588a = Float.MAX_VALUE;
            this.f34589b = Float.MAX_VALUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public float getxPixel() {
            return this.f34588a;
        }

        public float getyPixel() {
            return this.f34589b;
        }

        public void setxPixel(float f6) {
            this.f34588a = f6;
        }

        public void setyPixel(float f6) {
            this.f34589b = f6;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            ParcelWrite parcelWrite = new ParcelWrite(parcel);
            int beginObjectHeader = parcelWrite.beginObjectHeader();
            parcelWrite.writeFloat(2, this.f34588a);
            parcelWrite.writeFloat(3, this.f34589b);
            parcelWrite.finishObjectHeader(beginObjectHeader);
        }

        public ScrollBy(float f6, float f10) {
            this.f34588a = f6;
            this.f34589b = f10;
        }

        public ScrollBy(Parcel parcel) {
            this.f34588a = Float.MAX_VALUE;
            this.f34589b = Float.MAX_VALUE;
            ParcelReader parcelReader = new ParcelReader(parcel);
            this.f34588a = parcelReader.readFloat(2, this.f34588a);
            this.f34589b = parcelReader.readFloat(3, this.f34589b);
        }
    }

    public static class ZoomBy implements Parcelable {
        public static final Parcelable.Creator<ZoomBy> CREATOR = new Parcelable.Creator<ZoomBy>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.ZoomBy.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ZoomBy createFromParcel(Parcel parcel) {
                return new ZoomBy(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ZoomBy[] newArray(int i10) {
                return new ZoomBy[i10];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private float f34590a;

        public ZoomBy(float f6) {
            this.f34590a = f6;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public float getAmount() {
            return this.f34590a;
        }

        public void setAmount(float f6) {
            this.f34590a = f6;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            LogM.d("zoomby", "zoomBy: writeToParcel " + this.f34590a);
            ParcelWrite parcelWrite = new ParcelWrite(parcel);
            int beginObjectHeader = parcelWrite.beginObjectHeader();
            parcelWrite.writeFloat(2, this.f34590a);
            parcelWrite.finishObjectHeader(beginObjectHeader);
        }

        public ZoomBy(Parcel parcel) {
            this.f34590a = new ParcelReader(parcel).readFloat(2, BitmapDescriptorFactory.HUE_RED);
            LogM.d("zoomby", "zoomBy: constructor ReadDone " + this.f34590a);
        }
    }

    public static class ZoomByWithFocus implements Parcelable {
        public static final Parcelable.Creator<ZoomByWithFocus> CREATOR = new Parcelable.Creator<ZoomByWithFocus>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.ZoomByWithFocus.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ZoomByWithFocus createFromParcel(Parcel parcel) {
                return new ZoomByWithFocus(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ZoomByWithFocus[] newArray(int i10) {
                return new ZoomByWithFocus[i10];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private float f34591a;

        /* renamed from: b, reason: collision with root package name */
        private Point f34592b;

        public ZoomByWithFocus() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public float getAmount() {
            return this.f34591a;
        }

        public Point getFocus() {
            return this.f34592b;
        }

        public void setAmount(float f6) {
            this.f34591a = f6;
        }

        public void setFocus(Point point) {
            this.f34592b = point;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            ParcelWrite parcelWrite = new ParcelWrite(parcel);
            int beginObjectHeader = parcelWrite.beginObjectHeader();
            parcelWrite.writeFloat(2, this.f34591a);
            parcelWrite.writeParcelable(3, this.f34592b, i10, false);
            parcelWrite.finishObjectHeader(beginObjectHeader);
        }

        public ZoomByWithFocus(float f6, Point point) {
            this.f34591a = f6;
            this.f34592b = point;
        }

        public ZoomByWithFocus(Parcel parcel) {
            ParcelReader parcelReader = new ParcelReader(parcel);
            this.f34591a = parcelReader.readFloat(2, 1.0f);
            this.f34592b = (Point) parcelReader.readParcelable(3, Point.CREATOR, null);
        }
    }

    public static class ZoomTo implements Parcelable {
        public static final Parcelable.Creator<ZoomTo> CREATOR = new Parcelable.Creator<ZoomTo>() { // from class: com.huawei.hms.maps.model.CameraUpdateParam.ZoomTo.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ZoomTo createFromParcel(Parcel parcel) {
                return new ZoomTo(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public ZoomTo[] newArray(int i10) {
                return new ZoomTo[i10];
            }
        };

        /* renamed from: a, reason: collision with root package name */
        private float f34593a;

        public ZoomTo(float f6) {
            this.f34593a = f6;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public float getZoom() {
            return this.f34593a;
        }

        public void setZoom(float f6) {
            this.f34593a = f6;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            ParcelWrite parcelWrite = new ParcelWrite(parcel);
            int beginObjectHeader = parcelWrite.beginObjectHeader();
            parcelWrite.writeFloat(2, this.f34593a);
            parcelWrite.finishObjectHeader(beginObjectHeader);
        }

        public ZoomTo(Parcel parcel) {
            this.f34593a = Float.MAX_VALUE;
            this.f34593a = new ParcelReader(parcel).readFloat(2, this.f34593a);
        }
    }

    public CameraUpdateParam() {
        this.f34571a = null;
        this.f34572b = null;
        this.f34573c = null;
        this.f34574d = null;
        this.f34575e = null;
        this.f34576f = null;
        this.f34577g = null;
        this.f34578h = null;
        this.f34579i = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CameraPosition getCameraPosition() {
        return this.f34571a;
    }

    public LatLng getLatLng() {
        return this.f34572b;
    }

    public NewLatLngBounds getNewLatLngBounds() {
        return this.f34573c;
    }

    public NewLatLngBoundsWidthHeight getNewLatLngBoundsWidthHeight() {
        return this.f34574d;
    }

    public NewLatLngZoom getNewLatLngZoom() {
        return this.f34575e;
    }

    public ScrollBy getScrollBy() {
        return this.f34576f;
    }

    public ZoomBy getZoomBy() {
        return this.f34578h;
    }

    public ZoomByWithFocus getZoomByWithFocus() {
        return this.f34577g;
    }

    public ZoomTo getZoomTo() {
        return this.f34579i;
    }

    public void setCameraPosition(CameraPosition cameraPosition) {
        this.f34571a = cameraPosition;
    }

    public void setLatLng(LatLng latLng) {
        this.f34572b = latLng;
    }

    public void setNewLatLngBounds(NewLatLngBounds newLatLngBounds) {
        this.f34573c = newLatLngBounds;
    }

    public void setNewLatLngBoundsWidthHeight(NewLatLngBoundsWidthHeight newLatLngBoundsWidthHeight) {
        this.f34574d = newLatLngBoundsWidthHeight;
    }

    public void setNewLatLngZoom(NewLatLngZoom newLatLngZoom) {
        this.f34575e = newLatLngZoom;
    }

    public void setScrollBy(ScrollBy scrollBy) {
        this.f34576f = scrollBy;
    }

    public void setZoomBy(ZoomBy zoomBy) {
        this.f34578h = zoomBy;
    }

    public void setZoomByWithFocus(ZoomByWithFocus zoomByWithFocus) {
        this.f34577g = zoomByWithFocus;
    }

    public void setZoomTo(ZoomTo zoomTo) {
        this.f34579i = zoomTo;
    }

    public String toString() {
        return getClass().getSimpleName() + ":{cameraPosition=" + this.f34571a + ",latLng=" + this.f34572b + ",scrollBy=" + this.f34576f + ",zoomByWithFocus=" + this.f34577g + ",newLatLngBounds=" + this.f34573c + ",newLatLngZoom=" + this.f34575e + ",zoomBy=" + this.f34578h + ",zoomTo=" + this.f34579i + "}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeParcelable(2, getCameraPosition(), i10, false);
        parcelWrite.writeParcelable(3, getLatLng(), i10, false);
        parcelWrite.writeParcelable(4, getNewLatLngBounds(), i10, false);
        parcelWrite.writeParcelable(5, getNewLatLngZoom(), i10, false);
        parcelWrite.writeParcelable(6, getScrollBy(), i10, false);
        parcelWrite.writeParcelable(7, getZoomByWithFocus(), i10, false);
        parcelWrite.writeParcelable(8, getZoomBy(), i10, false);
        parcelWrite.writeParcelable(9, getZoomTo(), i10, false);
        parcelWrite.writeParcelable(10, getNewLatLngBoundsWidthHeight(), i10, false);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public CameraUpdateParam(Parcel parcel) {
        this.f34571a = null;
        this.f34572b = null;
        this.f34573c = null;
        this.f34574d = null;
        this.f34575e = null;
        this.f34576f = null;
        this.f34577g = null;
        this.f34578h = null;
        this.f34579i = null;
        LogM.d("ContentValues", "CameraUpdateParam: zoomBy");
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34571a = (CameraPosition) parcelReader.readParcelable(2, CameraPosition.CREATOR, null);
        this.f34572b = (LatLng) parcelReader.readParcelable(3, LatLng.CREATOR, null);
        this.f34573c = (NewLatLngBounds) parcelReader.readParcelable(4, NewLatLngBounds.CREATOR, null);
        this.f34575e = (NewLatLngZoom) parcelReader.readParcelable(5, NewLatLngZoom.CREATOR, null);
        this.f34576f = (ScrollBy) parcelReader.readParcelable(6, ScrollBy.CREATOR, null);
        this.f34577g = (ZoomByWithFocus) parcelReader.readParcelable(7, ZoomByWithFocus.CREATOR, null);
        this.f34578h = (ZoomBy) parcelReader.readParcelable(8, ZoomBy.CREATOR, null);
        this.f34579i = (ZoomTo) parcelReader.readParcelable(9, ZoomTo.CREATOR, null);
        this.f34574d = (NewLatLngBoundsWidthHeight) parcelReader.readParcelable(10, NewLatLngBoundsWidthHeight.CREATOR, null);
    }
}
