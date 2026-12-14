package android.support.v4.os;

import V3.C0984n;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import d.BinderC2815c;
import d.InterfaceC2814b;

/* loaded from: classes3.dex */
public class ResultReceiver implements Parcelable {
    public static final Parcelable.Creator<ResultReceiver> CREATOR = new C0984n(29);

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC2814b f20205a;

    public void a(int i10, Bundle bundle) {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        synchronized (this) {
            try {
                if (this.f20205a == null) {
                    this.f20205a = new BinderC2815c(this);
                }
                parcel.writeStrongBinder(this.f20205a.asBinder());
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
