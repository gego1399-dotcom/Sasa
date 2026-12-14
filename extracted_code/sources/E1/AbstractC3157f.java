package e1;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;

/* renamed from: e1.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3157f {
    public static boolean a(Canvas canvas, float f6, float f10, float f11, float f12) {
        return canvas.quickReject(f6, f10, f11, f12);
    }

    public static boolean b(Canvas canvas, Path path) {
        return canvas.quickReject(path);
    }

    public static boolean c(Canvas canvas, RectF rectF) {
        return canvas.quickReject(rectF);
    }
}
