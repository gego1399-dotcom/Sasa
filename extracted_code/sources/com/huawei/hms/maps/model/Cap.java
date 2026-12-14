package com.huawei.hms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.hms.common.Preconditions;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.common.util.Objects;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import java.util.Locale;

/* loaded from: classes4.dex */
public class Cap implements Parcelable {
    public static final Parcelable.Creator<Cap> CREATOR = new Parcelable.Creator<Cap>() { // from class: com.huawei.hms.maps.model.Cap.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cap createFromParcel(Parcel parcel) {
            return Cap.a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cap[] newArray(int i10) {
            return new Cap[i10];
        }
    };
    public static final int TYPE_BUTT_CAP = 0;
    public static final int TYPE_CUSTOM_CAP = 3;
    public static final int TYPE_ROUND_CAP = 2;
    public static final int TYPE_SQUARE_CAP = 1;

    /* renamed from: a, reason: collision with root package name */
    private int f34594a;

    /* renamed from: b, reason: collision with root package name */
    private BitmapDescriptor f34595b;

    /* renamed from: c, reason: collision with root package name */
    private float f34596c;

    public Cap(int i10) {
        this(i10, (IBinder) null, Float.valueOf(BitmapDescriptorFactory.HUE_RED));
    }

    public static Cap a(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        int readInt = parcelReader.readInt(2, 3);
        if (readInt == 0) {
            return new ButtCap();
        }
        if (readInt == 1) {
            return new SquareCap();
        }
        if (readInt == 2) {
            return new RoundCap();
        }
        if (readInt == 3) {
            IBinder readIBinder = parcelReader.readIBinder(3, null);
            float readFloat = parcelReader.readFloat(4, BitmapDescriptorFactory.HUE_RED);
            if (readIBinder != null) {
                BitmapDescriptor bitmapDescriptor = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(readIBinder));
                return readFloat != BitmapDescriptorFactory.HUE_RED ? new CustomCap(bitmapDescriptor, readFloat) : new CustomCap(bitmapDescriptor);
            }
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return super.equals(obj);
        }
        if (!(obj instanceof Cap)) {
            return false;
        }
        Cap cap = (Cap) obj;
        return this.f34594a == cap.f34594a && Objects.equal(this.f34595b, cap.f34595b) && Objects.equal(Float.valueOf(this.f34596c), Float.valueOf(cap.f34596c));
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.f34594a), this.f34595b, Float.valueOf(this.f34596c));
    }

    public String toString() {
        return "Cap: type=" + this.f34594a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeInt(2, this.f34594a);
        BitmapDescriptor bitmapDescriptor = this.f34595b;
        parcelWrite.writeIBinder(3, bitmapDescriptor != null ? bitmapDescriptor.getObject().asBinder() : null, true);
        parcelWrite.writeFloat(4, this.f34596c);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public Cap(int i10, IBinder iBinder, Float f6) {
        this(i10, iBinder == null ? null : new BitmapDescriptor(IObjectWrapper.Stub.asInterface(iBinder)), f6);
    }

    private Cap(int i10, BitmapDescriptor bitmapDescriptor, Float f6) {
        boolean z5 = false;
        boolean z6 = f6 != null && f6.floatValue() > BitmapDescriptorFactory.HUE_RED;
        if (i10 != 3 || (bitmapDescriptor != null && z6)) {
            z5 = true;
        }
        Locale locale = Locale.ENGLISH;
        Preconditions.checkArgument(z5, "Invalid Cap: type=" + i10 + " bitmapDescriptor=" + bitmapDescriptor + " bitmapRefWidth=" + f6);
        this.f34594a = i10;
        this.f34595b = bitmapDescriptor;
        if (f6 != null) {
            this.f34596c = f6.floatValue();
        }
    }

    public Cap(BitmapDescriptor bitmapDescriptor, float f6) {
        this(3, bitmapDescriptor, Float.valueOf(f6));
    }
}
