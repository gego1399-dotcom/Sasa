package X4;

import O4.y;
import android.net.NetworkRequest;
import android.util.Log;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class e {
    public static g a(int[] iArr, int[] iArr2) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        for (int i10 : iArr) {
            try {
                builder.addCapability(i10);
            } catch (IllegalArgumentException e10) {
                y c2 = y.c();
                String str = g.f18278b;
                String str2 = g.f18278b;
                String str3 = "Ignoring adding capability '" + i10 + '\'';
                if (c2.f11161a <= 5) {
                    Log.w(str2, str3, e10);
                }
            }
        }
        for (int i11 = 0; i11 < 3; i11++) {
            int i12 = h.f18280a[i11];
            if (!ArraysKt.r(iArr, i12)) {
                try {
                    builder.removeCapability(i12);
                } catch (IllegalArgumentException e11) {
                    y c4 = y.c();
                    String str4 = g.f18278b;
                    String str5 = g.f18278b;
                    String str6 = "Ignoring removing default capability '" + i12 + '\'';
                    if (c4.f11161a <= 5) {
                        Log.w(str5, str6, e11);
                    }
                }
            }
        }
        for (int i13 : iArr2) {
            builder.addTransportType(i13);
        }
        NetworkRequest build = builder.build();
        Intrinsics.c(build, "build(...)");
        return new g(build);
    }

    public static boolean b(NetworkRequest request, int i10) {
        Intrinsics.d(request, "request");
        return request.hasCapability(i10);
    }

    public static boolean c(NetworkRequest request, int i10) {
        Intrinsics.d(request, "request");
        return request.hasTransport(i10);
    }
}
