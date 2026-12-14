package wb;

import android.net.Uri;
import com.google.android.gms.common.internal.ImagesContract;
import com.huawei.hms.flutter.map.constants.Param;

/* loaded from: classes3.dex */
public final class e implements k {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f56992a;

    static {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(Param.URI);
        builder.authority(ImagesContract.LOCAL);
        f56992a = builder.build();
    }

    @Override // wb.k
    public final Uri e0() {
        return f56992a;
    }
}
