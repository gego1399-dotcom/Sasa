package com.huawei.hms.maps.model.animation;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.animation.Interpolator;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes4.dex */
public class AlphaAnimation extends Animation {
    public static final Parcelable.Creator<AlphaAnimation> CREATOR = new Parcelable.Creator<AlphaAnimation>() { // from class: com.huawei.hms.maps.model.animation.AlphaAnimation.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AlphaAnimation createFromParcel(Parcel parcel) {
            return new AlphaAnimation(new ParcelReader(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AlphaAnimation[] newArray(int i10) {
            return new AlphaAnimation[0];
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private float f34713h;

    /* renamed from: i, reason: collision with root package name */
    private float f34714i;

    public AlphaAnimation(float f6, float f10) {
        this.f34715a = 1;
        this.f34713h = Math.min(Math.max(f6, BitmapDescriptorFactory.HUE_RED), 1.0f);
        this.f34714i = Math.min(Math.max(f10, BitmapDescriptorFactory.HUE_RED), 1.0f);
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void a(ParcelWrite parcelWrite, int i10) {
        parcelWrite.writeFloat(8, this.f34713h);
        parcelWrite.writeFloat(9, this.f34714i);
    }

    public float getFromAlpha() {
        return this.f34713h;
    }

    public float getToAlpha() {
        return this.f34714i;
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setDuration(long j10) {
        this.f34719e = Math.max(j10, 0L);
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        this.f34720f = interpolator;
    }

    public AlphaAnimation(ParcelReader parcelReader) {
        super(parcelReader);
        this.f34713h = parcelReader.readFloat(8, BitmapDescriptorFactory.HUE_RED);
        this.f34714i = parcelReader.readFloat(9, BitmapDescriptorFactory.HUE_RED);
    }
}
