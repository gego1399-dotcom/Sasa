package com.huawei.hms.maps.model.animation;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.animation.Interpolator;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class AnimationSet extends Animation {
    public static final Parcelable.Creator<AnimationSet> CREATOR = new Parcelable.Creator<AnimationSet>() { // from class: com.huawei.hms.maps.model.animation.AnimationSet.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnimationSet createFromParcel(Parcel parcel) {
            return new AnimationSet(new ParcelReader(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AnimationSet[] newArray(int i10) {
            return new AnimationSet[0];
        }
    };

    /* renamed from: h, reason: collision with root package name */
    private boolean f34722h;

    /* renamed from: i, reason: collision with root package name */
    private List<Animation> f34723i;

    public AnimationSet(ParcelReader parcelReader) {
        super(parcelReader);
        this.f34723i = new ArrayList();
        this.f34722h = parcelReader.readBoolean(8, false);
        this.f34723i = parcelReader.createTypedList(9, Animation.CREATOR, new ArrayList());
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void a(ParcelWrite parcelWrite, int i10) {
        parcelWrite.writeBoolean(8, this.f34722h);
        parcelWrite.writeTypedList(9, this.f34723i, false);
    }

    public void addAnimation(Animation animation) {
        if (this.f34722h) {
            animation.setInterpolator(this.f34720f);
        }
        this.f34723i.add(animation);
    }

    public void cleanAnimation() {
        this.f34723i.clear();
    }

    public List<Animation> getAnimations() {
        return this.f34723i;
    }

    public boolean isShareInterpolator() {
        return this.f34722h;
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setDuration(long j10) {
        this.f34719e = j10;
    }

    @Override // com.huawei.hms.maps.model.animation.Animation
    public void setInterpolator(Interpolator interpolator) {
        this.f34720f = interpolator;
        if (this.f34722h) {
            Iterator<Animation> it = this.f34723i.iterator();
            while (it.hasNext()) {
                it.next().setInterpolator(interpolator);
            }
        }
    }

    public AnimationSet(boolean z5) {
        this.f34723i = new ArrayList();
        this.f34715a = 5;
        this.f34722h = z5;
    }
}
