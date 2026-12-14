package com.huawei.hms.maps.model.animation;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.animation.Interpolator;
import com.huawei.hms.common.parcel.ParcelReader;
import com.huawei.hms.common.parcel.ParcelWrite;
import com.huawei.hms.feature.dynamic.IObjectWrapper;
import com.huawei.hms.feature.dynamic.ObjectWrapper;

/* loaded from: classes4.dex */
public abstract class Animation implements Parcelable {
    public static final Parcelable.Creator<Animation> CREATOR = new Parcelable.Creator<Animation>() { // from class: com.huawei.hms.maps.model.animation.Animation.1
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Animation createFromParcel(Parcel parcel) {
            return Animation.b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Animation[] newArray(int i10) {
            return new Animation[0];
        }
    };
    public static final int FILL_MODE_BACKWARDS = 1;
    public static final int FILL_MODE_FORWARDS = 0;
    public static final int INFINITE = -1;
    public static final int RESTART = 1;
    public static final int REVERSE = 2;

    /* renamed from: a, reason: collision with root package name */
    protected int f34715a;

    /* renamed from: b, reason: collision with root package name */
    protected int f34716b;

    /* renamed from: c, reason: collision with root package name */
    protected int f34717c;

    /* renamed from: d, reason: collision with root package name */
    protected int f34718d;

    /* renamed from: e, reason: collision with root package name */
    protected long f34719e;

    /* renamed from: f, reason: collision with root package name */
    protected Interpolator f34720f;

    /* renamed from: g, reason: collision with root package name */
    protected AnimationListener f34721g;

    public interface AnimationListener {
        void onAnimationEnd();

        void onAnimationStart();
    }

    public Animation() {
        this.f34716b = 0;
        this.f34717c = 1;
        this.f34718d = 0;
        this.f34719e = 250L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Animation b(Parcel parcel) {
        ParcelReader parcelReader = new ParcelReader(parcel);
        int readInt = parcelReader.readInt(2, 0);
        if (readInt == 1) {
            return new AlphaAnimation(parcelReader);
        }
        if (readInt == 2) {
            return new RotateAnimation(parcelReader);
        }
        if (readInt == 3) {
            return new ScaleAnimation(parcelReader);
        }
        if (readInt == 4) {
            return new TranslateAnimation(parcelReader);
        }
        if (readInt != 5) {
            return null;
        }
        return new AnimationSet(parcelReader);
    }

    public abstract void a(ParcelWrite parcelWrite, int i10);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getDuration() {
        return this.f34719e;
    }

    public int getFillMode() {
        return this.f34716b;
    }

    public Interpolator getInterpolator() {
        return this.f34720f;
    }

    public AnimationListener getListener() {
        return this.f34721g;
    }

    public int getRepeatCount() {
        return this.f34718d;
    }

    public int getRepeatMode() {
        return this.f34717c;
    }

    public void setAnimationListener(AnimationListener animationListener) {
        this.f34721g = animationListener;
    }

    public abstract void setDuration(long j10);

    public void setFillMode(int i10) {
        this.f34716b = i10;
    }

    public abstract void setInterpolator(Interpolator interpolator);

    public void setRepeatCount(int i10) {
        this.f34718d = i10;
    }

    public void setRepeatMode(int i10) {
        this.f34717c = i10;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        ParcelWrite parcelWrite = new ParcelWrite(parcel);
        int beginObjectHeader = parcelWrite.beginObjectHeader();
        parcelWrite.writeInt(2, this.f34715a);
        parcelWrite.writeInt(3, this.f34716b);
        parcelWrite.writeInt(4, this.f34717c);
        parcelWrite.writeInt(5, this.f34718d);
        parcelWrite.writeLong(6, this.f34719e);
        parcelWrite.writeIBinder(7, ObjectWrapper.wrap(this.f34720f).asBinder(), false);
        a(parcelWrite, i10);
        parcelWrite.finishObjectHeader(beginObjectHeader);
    }

    public Animation(ParcelReader parcelReader) {
        this.f34716b = 0;
        this.f34717c = 1;
        this.f34718d = 0;
        this.f34719e = 250L;
        this.f34715a = parcelReader.readInt(2, 0);
        this.f34716b = parcelReader.readInt(3, 0);
        this.f34717c = parcelReader.readInt(4, 0);
        this.f34718d = parcelReader.readInt(5, 0);
        this.f34719e = parcelReader.readLong(6, 0L);
        IBinder readIBinder = parcelReader.readIBinder(7, null);
        if (readIBinder != null) {
            this.f34720f = (Interpolator) ObjectWrapper.unwrap(IObjectWrapper.Stub.asInterface(readIBinder));
        }
    }
}
