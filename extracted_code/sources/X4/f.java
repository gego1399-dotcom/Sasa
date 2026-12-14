package X4;

import android.net.NetworkRequest;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class f {
    public static int[] a(NetworkRequest request) {
        Intrinsics.d(request, "request");
        int[] capabilities = request.getCapabilities();
        Intrinsics.c(capabilities, "getCapabilities(...)");
        return capabilities;
    }

    public static int[] b(NetworkRequest request) {
        Intrinsics.d(request, "request");
        int[] transportTypes = request.getTransportTypes();
        Intrinsics.c(transportTypes, "getTransportTypes(...)");
        return transportTypes;
    }
}
