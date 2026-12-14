package dc;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.internal.gtm.zzbk;

/* renamed from: dc.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2929q implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        zzbk zzbkVar = new zzbk();
        zzbkVar.f29484a = parcel.readString();
        zzbkVar.f29485b = parcel.readString();
        zzbkVar.f29486c = parcel.readString();
        return zzbkVar;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new zzbk[i10];
    }
}
