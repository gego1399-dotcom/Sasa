package com.google.android.gms.location;

import android.os.Parcel;
import com.google.android.gms.internal.identity.AbstractC2105k;
import com.google.android.gms.internal.identity.C;
import com.google.android.gms.internal.identity.E;

/* loaded from: classes3.dex */
public abstract class v extends Yb.h implements w {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f30653b = 0;

    @Override // Yb.h
    public final boolean G0(int i10, Parcel parcel) {
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            ((E) this).a();
            return true;
        }
        AbstractC2105k.d(parcel);
        ((E) this).f29490q.b().notifyListener(new C());
        return true;
    }
}
