package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new C1294b(3);

    /* renamed from: a, reason: collision with root package name */
    public ArrayList f21412a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f21413b;

    /* renamed from: c, reason: collision with root package name */
    public BackStackRecordState[] f21414c;

    /* renamed from: d, reason: collision with root package name */
    public int f21415d;

    /* renamed from: e, reason: collision with root package name */
    public String f21416e = null;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f21417f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f21418g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public ArrayList f21419h;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeStringList(this.f21412a);
        parcel.writeStringList(this.f21413b);
        parcel.writeTypedArray(this.f21414c, i10);
        parcel.writeInt(this.f21415d);
        parcel.writeString(this.f21416e);
        parcel.writeStringList(this.f21417f);
        parcel.writeTypedList(this.f21418g);
        parcel.writeTypedList(this.f21419h);
    }
}
