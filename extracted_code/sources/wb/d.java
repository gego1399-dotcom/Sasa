package wb;

import B.O0;
import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import com.huawei.hms.flutter.map.constants.Param;
import dc.C2907f;

/* loaded from: classes3.dex */
public final class d extends O0 implements k {

    /* renamed from: b, reason: collision with root package name */
    public final Uri f56991b;

    public d(C2907f c2907f, String str) {
        super(c2907f);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str);
        Uri.Builder builder = new Uri.Builder();
        builder.scheme(Param.URI);
        builder.authority("google-analytics.com");
        builder.path(str);
        this.f56991b = builder.build();
    }

    @Override // wb.k
    public final Uri e0() {
        return this.f56991b;
    }
}
