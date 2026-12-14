package androidx.compose.runtime;

import Rh.C;
import android.os.Parcel;
import android.os.Parcelable;
import h0.W;

/* loaded from: classes3.dex */
public final class c implements Parcelable.ClassLoaderCreator {
    public static ParcelableSnapshotMutableState a(Parcel parcel, ClassLoader classLoader) {
        W w6;
        if (classLoader == null) {
            classLoader = c.class.getClassLoader();
        }
        Object readValue = parcel.readValue(classLoader);
        int readInt = parcel.readInt();
        if (readInt == 0) {
            w6 = W.f45773c;
        } else if (readInt == 1) {
            w6 = W.f45776f;
        } else {
            if (readInt != 2) {
                throw new IllegalStateException(C.j(readInt, "Unsupported MutableState policy ", " was restored"));
            }
            w6 = W.f45774d;
        }
        return new ParcelableSnapshotMutableState(readValue, w6);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        return a(parcel, classLoader);
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new ParcelableSnapshotMutableState[i10];
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        return a(parcel, null);
    }
}
