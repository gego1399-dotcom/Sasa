package A0;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: A0.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0064h {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f300a;

    public C0064h(Bitmap bitmap) {
        this.f300a = bitmap;
    }

    public final int a() {
        Bitmap.Config config = this.f300a.getConfig();
        Intrinsics.checkNotNull(config);
        if (config == Bitmap.Config.ALPHA_8) {
            return 1;
        }
        if (config == Bitmap.Config.RGB_565) {
            return 2;
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return 0;
        }
        if (config == Bitmap.Config.RGBA_F16) {
            return 3;
        }
        return config == Bitmap.Config.HARDWARE ? 4 : 0;
    }
}
