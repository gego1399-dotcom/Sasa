package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes3.dex */
public final class N0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager.SavedState savedState = new StaggeredGridLayoutManager.SavedState();
        savedState.f22190a = parcel.readInt();
        savedState.f22191b = parcel.readInt();
        int readInt = parcel.readInt();
        savedState.f22192c = readInt;
        if (readInt > 0) {
            int[] iArr = new int[readInt];
            savedState.f22193d = iArr;
            parcel.readIntArray(iArr);
        }
        int readInt2 = parcel.readInt();
        savedState.f22194e = readInt2;
        if (readInt2 > 0) {
            int[] iArr2 = new int[readInt2];
            savedState.f22195f = iArr2;
            parcel.readIntArray(iArr2);
        }
        savedState.f22197h = parcel.readInt() == 1;
        savedState.f22198i = parcel.readInt() == 1;
        savedState.f22199j = parcel.readInt() == 1;
        savedState.f22196g = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i10) {
        return new StaggeredGridLayoutManager.SavedState[i10];
    }
}
