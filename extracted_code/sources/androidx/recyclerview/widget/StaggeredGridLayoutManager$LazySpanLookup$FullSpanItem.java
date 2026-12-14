package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes3.dex */
class StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem> CREATOR = new L0();

    /* renamed from: a, reason: collision with root package name */
    public int f22186a;

    /* renamed from: b, reason: collision with root package name */
    public int f22187b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f22188c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f22189d;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return "FullSpanItem{mPosition=" + this.f22186a + ", mGapDir=" + this.f22187b + ", mHasUnwantedGapAfter=" + this.f22189d + ", mGapPerSpan=" + Arrays.toString(this.f22188c) + '}';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(this.f22186a);
        parcel.writeInt(this.f22187b);
        parcel.writeInt(this.f22189d ? 1 : 0);
        int[] iArr = this.f22188c;
        if (iArr == null || iArr.length <= 0) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(iArr.length);
            parcel.writeIntArray(this.f22188c);
        }
    }
}
