package androidx.navigation;

import V3.C0983m;
import V3.C0984n;
import V3.C0992w;
import V3.E;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.lifecycle.EnumC1343q;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/navigation/NavBackStackEntryState;", "Landroid/os/Parcelable;", "navigation-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NavBackStackEntryState implements Parcelable {
    public static final Parcelable.Creator<NavBackStackEntryState> CREATOR = new C0984n(0);

    /* renamed from: a, reason: collision with root package name */
    public final String f21895a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21896b;

    /* renamed from: c, reason: collision with root package name */
    public final Bundle f21897c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f21898d;

    public NavBackStackEntryState(C0983m entry) {
        Intrinsics.d(entry, "entry");
        this.f21895a = entry.f16674f;
        this.f21896b = entry.f16670b.f16579f;
        this.f21897c = entry.a();
        Bundle bundle = new Bundle();
        this.f21898d = bundle;
        entry.f16677i.c(bundle);
    }

    public final C0983m a(Context context, E e10, EnumC1343q hostLifecycleState, C0992w c0992w) {
        Intrinsics.d(context, "context");
        Intrinsics.d(hostLifecycleState, "hostLifecycleState");
        Bundle bundle = this.f21897c;
        if (bundle != null) {
            bundle.setClassLoader(context.getClassLoader());
        } else {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        String id2 = this.f21895a;
        Intrinsics.d(id2, "id");
        return new C0983m(context, e10, bundle2, hostLifecycleState, c0992w, id2, this.f21898d);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        Intrinsics.d(parcel, "parcel");
        parcel.writeString(this.f21895a);
        parcel.writeInt(this.f21896b);
        parcel.writeBundle(this.f21897c);
        parcel.writeBundle(this.f21898d);
    }

    public NavBackStackEntryState(Parcel parcel) {
        String readString = parcel.readString();
        Intrinsics.checkNotNull(readString);
        this.f21895a = readString;
        this.f21896b = parcel.readInt();
        this.f21897c = parcel.readBundle(NavBackStackEntryState.class.getClassLoader());
        Bundle readBundle = parcel.readBundle(NavBackStackEntryState.class.getClassLoader());
        Intrinsics.checkNotNull(readBundle);
        this.f21898d = readBundle;
    }
}
