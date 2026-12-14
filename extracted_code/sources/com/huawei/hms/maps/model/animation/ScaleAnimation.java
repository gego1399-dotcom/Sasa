package com.huawei.hms.maps.model.animation;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.animation.Interpolator;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes4.dex */
public class ScaleAnimation extends Animation {
    public static final Parcelable.Creator<ScaleAnimation> CREATOR = new Parcelable.Creator<ScaleAnimation>() { // from class: com.huawei.hms.maps.model.animation.ScaleAnimation.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScaleAnimation createFromParcel(Parcel parcel) {
            return new ScaleAnimation(new ParcelReader(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ScaleAnimation[] newArray(int i10) {
            return new ScaleAnimation[0];
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private float f34726h;

    /* renamed from: i, reason: collision with root package name */
    private float f34727i;

    /* renamed from: j, reason: collision with root package name */
    private float f34728j;

    /* renamed from: k, reason: collision with root package name */
    private float f34729k;

    public ScaleAnimation(float f6, float f10, float f11, float f12) {
        this.f34715a = 3;
        this.f34716b = 1;
        this.f34726h = Math.max(f6, BitmapDescriptorFactory.HUE_RED);
        this.f34727i = Math.max(f10, BitmapDescriptorFactory.HUE_RED);
        this.f34728j = Math.max(f11, BitmapDescriptorFactory.HUE_RED);
        this.f34729k = Math.max(f12, BitmapDescriptorFactory.HUE_RED);
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void a(ParcelWrite parcelWrite, int i10) {
        parcelWrite.writeFloat(8, this.f34726h);
        parcelWrite.writeFloat(9, this.f34727i);
        parcelWrite.writeFloat(10, this.f34728j);
        parcelWrite.writeFloat(11, this.f34729k);
    }

    public float getFromX() {
        return this.f34726h;
    }

    public float getFromY() {
        return this.f34728j;
    }

    public float getToX() {
        return this.f34727i;
    }

    public float getToY() {
        return this.f34729k;
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setDuration(long j10) {
        this.f34719e = Math.max(j10, 0L);
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        this.f34720f = interpolator;
    }

    public ScaleAnimation(ParcelReader parcelReader) {
        super(parcelReader);
        this.f34726h = parcelReader.readFloat(8, BitmapDescriptorFactory.HUE_RED);
        this.f34727i = parcelReader.readFloat(9, BitmapDescriptorFactory.HUE_RED);
        this.f34728j = parcelReader.readFloat(10, BitmapDescriptorFactory.HUE_RED);
        this.f34729k = parcelReader.readFloat(11, BitmapDescriptorFactory.HUE_RED);
    }
}
