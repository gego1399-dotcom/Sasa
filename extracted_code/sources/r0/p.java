package r0;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.customview.view.AbsSavedState;
import l0.C4125f;

/* loaded from: classes3.dex */
public final class p implements Parcelable.ClassLoaderCreator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54469a;

    public static SnapshotStateList a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = p.class.getClassLoader();
        }
        int readInt = parcel.readInt();
        if (readInt == 0) {
            return new SnapshotStateList();
        }
        C4125f t9 = l0.i.f51181b.t();
        for (int i10 = 0; i10 < readInt; i10++) {
            t9.add(parcel.readValue(classLoader));
        }
        return new SnapshotStateList(t9.r());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f54469a) {
            case 0:
                return a(parcel, null);
            default:
                if (parcel.readParcelable(null) == null) {
                    return AbsSavedState.f21198b;
                }
                throw new IllegalStateException("superState must be null");
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        switch (this.f54469a) {
            case 0:
                return new SnapshotStateList[i10];
            default:
                return new AbsSavedState[i10];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.f54469a) {
            case 0:
                return a(parcel, classLoader);
            default:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbsSavedState.f21198b;
                }
                throw new IllegalStateException("superState must be null");
        }
    }
}
