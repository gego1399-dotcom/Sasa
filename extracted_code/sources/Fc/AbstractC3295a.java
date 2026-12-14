package fc;

import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: fc.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3295a {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f44652a = 0;

    static {
        AbstractC3295a.class.getClassLoader();
    }

    public static Parcelable a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() == 0) {
            return null;
        }
        return (Parcelable) creator.createFromParcel(parcel);
    }
}
