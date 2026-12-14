package Ib;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.Preconditions;

/* loaded from: classes.dex */
public final class r extends Exception {

    /* renamed from: a, reason: collision with root package name */
    public final ConnectionResult f7780a;

    public r(ConnectionResult connectionResult) {
        Preconditions.checkArgument((connectionResult.f28685b == 0 || connectionResult.f28686c == null) ? false : true, "ResolvableConnectionException can only be created with a connection result containing a resolution.");
        this.f7780a = connectionResult;
    }
}
