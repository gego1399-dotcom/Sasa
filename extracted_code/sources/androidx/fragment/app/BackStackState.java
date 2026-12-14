package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
class BackStackState implements Parcelable {
    public static final Parcelable.Creator<BackStackState> CREATOR = new C1294b(1);

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f21369a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f21370b;

    public BackStackState(Parcel parcel) {
        this.f21369a = parcel.createStringArrayList();
        this.f21370b = parcel.createTypedArrayList(BackStackRecordState.CREATOR);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f21369a);
        parcel.writeTypedList(this.f21370b);
    }
}
