package eh;

import C2.AbstractC0209b;
import android.view.Surface;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* renamed from: eh.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3214b {
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00bf, code lost:
    
        if (r0 == null) goto L49;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List a(android.content.Context r18) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eh.AbstractC3214b.a(android.content.Context):java.util.List");
    }

    public static void b(Surface surface, float f6) {
        try {
            surface.setFrameRate(f6, f6 == BitmapDescriptorFactory.HUE_RED ? 0 : 1);
        } catch (IllegalStateException e10) {
            AbstractC0209b.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e10);
        }
    }
}
