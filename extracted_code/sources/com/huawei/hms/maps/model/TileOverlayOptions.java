package com.huawei.hms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.maps.model.internal.ITileProviderDelegate;

/* loaded from: classes4.dex */
public class TileOverlayOptions implements Parcelable {
    public static final Parcelable.Creator<TileOverlayOptions> CREATOR = new Parcelable.Creator<TileOverlayOptions>() { // from class: com.huawei.hms.maps.model.TileOverlayOptions.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TileOverlayOptions createFromParcel(Parcel parcel) {
            return new TileOverlayOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TileOverlayOptions[] newArray(int i10) {
            return new TileOverlayOptions[i10];
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private float f34703a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f34704b;

    /* renamed from: c, reason: collision with root package name */
    private float f34705c;

    /* renamed from: d, reason: collision with root package name */
    private ITileProviderDelegate f34706d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f34707e;

    /* renamed from: f, reason: collision with root package name */
    private TileProvider f34708f;

    public TileOverlayOptions() {
        this.f34704b = true;
        this.f34705c = BitmapDescriptorFactory.HUE_RED;
        this.f34706d = null;
        this.f34707e = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TileOverlayOptions fadeIn(boolean z5) {
        this.f34707e = z5;
        return this;
    }

    public boolean getFadeIn() {
        return this.f34707e;
    }

    public TileProvider getTileProvider() {
        return this.f34708f;
    }

    public float getTransparency() {
        return this.f34705c;
    }

    public float getZIndex() {
        return this.f34703a;
    }

    public boolean isVisible() {
        return this.f34704b;
    }

    public TileOverlayOptions tileProvider(TileProvider tileProvider) {
        this.f34708f = tileProvider;
        this.f34706d = tileProvider == null ? null : new ITileProviderDelegate.Stub() { // from class: com.huawei.hms.maps.model.TileOverlayOptions.3
            @Override // com.huawei.hms.maps.model.internal.ITileProviderDelegate
            public Tile getTile(int i10, int i11, int i12) {
                return TileOverlayOptions.this.f34708f.getTile(i10, i11, i12);
            }
        };
        return this;
    }

    public TileOverlayOptions transparency(float f6) {
        Preconditions.checkArgument(f6 >= BitmapDescriptorFactory.HUE_RED, "Transparency should be equal or more than 0.0");
        Preconditions.checkArgument(f6 <= 1.0f, "Transparency should be equal or less than 1.0");
        this.f34705c = f6;
        return this;
    }

    public TileOverlayOptions visible(boolean z5) {
        this.f34704b = z5;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeFloat(2, this.f34703a);
        parcelWrite.writeBoolean(3, this.f34704b);
        parcelWrite.writeFloat(4, this.f34705c);
        parcelWrite.writeIBinder(5, this.f34706d.asBinder(), false);
        parcelWrite.writeBoolean(6, this.f34707e);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public TileOverlayOptions zIndex(float f6) {
        this.f34703a = f6;
        return this;
    }

    public TileOverlayOptions(Parcel parcel) {
        this.f34704b = true;
        this.f34705c = BitmapDescriptorFactory.HUE_RED;
        this.f34706d = null;
        this.f34707e = true;
        ParcelReader parcelReader = new ParcelReader(parcel);
        this.f34703a = parcelReader.readFloat(2, BitmapDescriptorFactory.HUE_RED);
        this.f34704b = parcelReader.readBoolean(3, true);
        this.f34705c = parcelReader.readFloat(4, BitmapDescriptorFactory.HUE_RED);
        IBinder readIBinder = parcelReader.readIBinder(5, null);
        if (readIBinder != null) {
            this.f34706d = ITileProviderDelegate.Stub.asInterface(readIBinder);
        }
        this.f34707e = parcelReader.readBoolean(6, true);
        this.f34708f = new TileProvider() { // from class: com.huawei.hms.maps.model.TileOverlayOptions.2
            @Override // com.huawei.hms.maps.model.TileProvider
            public Tile getTile(int i10, int i11, int i12) {
                try {
                    return TileOverlayOptions.this.f34706d.getTile(i10, i11, i12);
                } catch (RemoteException unused) {
                    return null;
                }
            }
        };
    }
}
