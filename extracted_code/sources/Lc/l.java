package lc;

import android.os.Parcel;
import com.google.android.gms.maps.model.Tile;
import com.google.android.gms.maps.model.TileOverlayOptions;
import ec.q;
import ec.r;

/* loaded from: classes3.dex */
public final class l extends Yb.h implements q {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f51377q = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k f51378b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(TileOverlayOptions tileOverlayOptions, k kVar) {
        super("com.google.android.gms.maps.model.internal.ITileProviderDelegate", 4);
        this.f51378b = kVar;
    }

    @Override // Yb.h
    public final boolean H0(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        int readInt = parcel.readInt();
        int readInt2 = parcel.readInt();
        int readInt3 = parcel.readInt();
        r.b(parcel);
        Tile tile = this.f51378b.getTile(readInt, readInt2, readInt3);
        parcel2.writeNoException();
        if (tile == null) {
            parcel2.writeInt(0);
            return true;
        }
        parcel2.writeInt(1);
        tile.writeToParcel(parcel2, 1);
        return true;
    }
}
