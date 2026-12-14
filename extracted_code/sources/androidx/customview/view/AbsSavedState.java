package androidx.customview.view;

import android.os.Parcel;
import android.os.Parcelable;
import r0.p;

/* loaded from: classes3.dex */
public abstract class AbsSavedState implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public final Parcelable f21199a;

    /* renamed from: b, reason: collision with root package name */
    public static final AbsSavedState f21198b = new AbsSavedState() { // from class: androidx.customview.view.AbsSavedState.1
    };
    public static final Parcelable.Creator<AbsSavedState> CREATOR = new p(1);

    public /* synthetic */ AbsSavedState(int i10) {
        this();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(this.f21199a, i10);
    }

    private AbsSavedState() {
        this.f21199a = null;
    }

    public AbsSavedState(Parcelable parcelable) {
        if (parcelable != null) {
            this.f21199a = parcelable == f21198b ? null : parcelable;
            return;
        }
        throw new IllegalArgumentException("superState must not be null");
    }

    public AbsSavedState(Parcel parcel, ClassLoader classLoader) {
        Parcelable readParcelable = parcel.readParcelable(classLoader);
        this.f21199a = readParcelable == null ? f21198b : readParcelable;
    }
}
