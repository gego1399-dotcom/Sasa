package com.deliveryhero.adtechsdk.data.extension;

import Rh.C;
import android.net.Uri;
import com.huawei.hms.flutter.map.constants.Param;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.a;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toDownloadId", "", "Landroid/net/Uri;", "adtechsdk-video_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class UriExtensionsKt {
    public static final String toDownloadId(Uri uri) {
        Intrinsics.d(uri, "<this>");
        String uri2 = uri.toString();
        Intrinsics.c(uri2, "toString(...)");
        byte[] bytes = uri2.getBytes(a.f50919a);
        Intrinsics.c(bytes, "getBytes(...)");
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
        return String.format(C.j(digest.length << 1, "%0", Param.f34045X), Arrays.copyOf(new Object[]{new BigInteger(1, digest)}, 1));
    }
}
