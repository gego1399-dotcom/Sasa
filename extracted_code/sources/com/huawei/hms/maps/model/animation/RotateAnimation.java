package com.huawei.hms.maps.model.animation;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.animation.Interpolator;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes4.dex */
public class RotateAnimation extends Animation {
    public static final Parcelable.Creator<RotateAnimation> CREATOR = new Parcelable.Creator<RotateAnimation>() { // from class: com.huawei.hms.maps.model.animation.RotateAnimation.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RotateAnimation createFromParcel(Parcel parcel) {
            return new RotateAnimation(new ParcelReader(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RotateAnimation[] newArray(int i10) {
            return new RotateAnimation[0];
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private float f34724h;

    /* renamed from: i, reason: collision with root package name */
    private float f34725i;

    public RotateAnimation(float f6, float f10) {
        this.f34715a = 2;
        this.f34724h = f6;
        this.f34725i = f10;
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void a(ParcelWrite parcelWrite, int i10) {
        parcelWrite.writeFloat(8, this.f34724h);
        parcelWrite.writeFloat(9, this.f34725i);
    }

    public float getFromDegree() {
        return this.f34724h;
    }

    public float getToDegree() {
        return this.f34725i;
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setDuration(long j10) {
        this.f34719e = Math.max(j10, 0L);
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        this.f34720f = interpolator;
    }

    public RotateAnimation(ParcelReader parcelReader) {
        super(parcelReader);
        this.f34724h = parcelReader.readFloat(8, BitmapDescriptorFactory.HUE_RED);
        this.f34725i = parcelReader.readFloat(9, BitmapDescriptorFactory.HUE_RED);
    }
}
