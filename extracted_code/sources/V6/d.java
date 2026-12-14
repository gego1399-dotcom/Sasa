package V6;

import C1.f;
import Y6.g;
import android.content.Context;
import android.graphics.Point;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.widget.ImageView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: d, reason: collision with root package name */
    public static Integer f16767d;

    /* renamed from: a, reason: collision with root package name */
    public final ImageView f16768a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f16769b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public f f16770c;

    public d(ImageView imageView) {
        this.f16768a = imageView;
    }

    public final int a(int i10, int i11, int i12) {
        int i13 = i11 - i12;
        if (i13 > 0) {
            return i13;
        }
        int i14 = i10 - i12;
        if (i14 > 0) {
            return i14;
        }
        ImageView imageView = this.f16768a;
        if (imageView.isLayoutRequested() || i11 != -2) {
            return 0;
        }
        Log.isLoggable("ViewTarget", 4);
        Context context = imageView.getContext();
        if (f16767d == null) {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            g.c(windowManager, "Argument must not be null");
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            f16767d = Integer.valueOf(Math.max(point.x, point.y));
        }
        return f16767d.intValue();
    }
}
