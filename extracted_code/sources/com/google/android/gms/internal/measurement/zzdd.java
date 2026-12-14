package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Objects;

/* loaded from: classes.dex */
public final class zzdd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzdd> CREATOR = new C2258o3(1);

    /* renamed from: a, reason: collision with root package name */
    public final int f30540a;

    /* renamed from: b, reason: collision with root package name */
    public final String f30541b;

    /* renamed from: c, reason: collision with root package name */
    public final Intent f30542c;

    public zzdd(int i10, String str, Intent intent) {
        this.f30540a = i10;
        this.f30541b = str;
        this.f30542c = intent;
    }

    public static zzdd f(Activity activity) {
        return new zzdd(activity.hashCode(), activity.getClass().getCanonicalName(), activity.getIntent());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzdd)) {
            return false;
        }
        zzdd zzddVar = (zzdd) obj;
        return this.f30540a == zzddVar.f30540a && Objects.equals(this.f30541b, zzddVar.f30541b) && Objects.equals(this.f30542c, zzddVar.f30542c);
    }

    public final int hashCode() {
        return this.f30540a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int V0 = za.f.V0(20293, parcel);
        za.f.U0(parcel, 1, 4);
        parcel.writeInt(this.f30540a);
        za.f.P0(parcel, 2, this.f30541b, false);
        za.f.O0(parcel, 3, this.f30542c, i10);
        za.f.W0(V0, parcel);
    }
}
