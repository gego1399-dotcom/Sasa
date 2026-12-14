package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import h0.B0;
import h0.C0;
import kotlin.Metadata;
import r0.AbstractC4681f;
import r0.C4676a;
import r0.n;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/ParcelableSnapshotMutableFloatState;", "Lh0/C0;", "Landroid/os/Parcelable;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes3.dex */
final class ParcelableSnapshotMutableFloatState extends C0 implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableFloatState> CREATOR = new b(0);

    public ParcelableSnapshotMutableFloatState(float f6) {
        AbstractC4681f k10 = n.k();
        B0 b0 = new B0(f6, k10.g());
        if (!(k10 instanceof C4676a)) {
            b0.f54498b = new B0(f6, 1);
        }
        this.f45709b = b0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeFloat(e());
    }
}
