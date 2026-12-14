package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import h0.D0;
import h0.E0;
import kotlin.Metadata;
import r0.AbstractC4681f;
import r0.C4676a;
import r0.n;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableIntState;", "Lh0/E0;", "Landroid/os/Parcelable;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class ParcelableSnapshotMutableIntState extends E0 implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableIntState> CREATOR = new b(1);

    public ParcelableSnapshotMutableIntState(int i10) {
        super(0);
        AbstractC4681f k10 = n.k();
        D0 d02 = new D0(k10.g(), i10);
        if (!(k10 instanceof C4676a)) {
            d02.f54498b = new D0(1, i10);
        }
        this.f45719c = d02;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeInt(e());
    }
}
