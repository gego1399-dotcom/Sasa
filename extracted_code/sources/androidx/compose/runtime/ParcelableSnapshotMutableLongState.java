package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import h0.E0;
import h0.F0;
import kotlin.Metadata;
import r0.AbstractC4681f;
import r0.C4676a;
import r0.n;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableLongState;", "Lh0/E0;", "Landroid/os/Parcelable;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class ParcelableSnapshotMutableLongState extends E0 implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableLongState> CREATOR = new b(2);

    public ParcelableSnapshotMutableLongState(long j10) {
        super(1);
        AbstractC4681f k10 = n.k();
        F0 f02 = new F0(k10.g(), j10);
        if (!(k10 instanceof C4676a)) {
            f02.f54498b = new F0(1, j10);
        }
        this.f45719c = f02;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeLong(((F0) n.t((F0) this.f45719c, this)).f45723c);
    }
}
