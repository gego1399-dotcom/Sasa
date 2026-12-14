package com.shakebugs.shake.internal;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.view.View;
import android.view.WindowManager;
import com.google.android.gms.internal.auth.AbstractC2083t;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public abstract class m7 {
    private static Bitmap a(Activity activity) {
        Bitmap bitmap = null;
        try {
            View decorView = activity.getWindow().getDecorView();
            bitmap = Bitmap.createBitmap(decorView.getWidth(), decorView.getHeight(), Bitmap.Config.ARGB_8888);
            ArrayList d7 = AbstractC2083t.d(activity);
            E2 e22 = (E2) d7.remove(0);
            if (Build.VERSION.SDK_INT > 26) {
                a(activity, bitmap);
            } else {
                a(e22, bitmap);
            }
            Iterator it = d7.iterator();
            while (it.hasNext()) {
                a((E2) it.next(), bitmap);
            }
            return bitmap;
        } catch (IllegalArgumentException e10) {
            d4.a("Failed to take screenshot.", e10);
            return bitmap;
        }
    }

    public static Bitmap b(Activity activity) {
        C2760l c2760l = new C2760l();
        c2760l.b(activity);
        if (c2760l.a() == null) {
            throw new RuntimeException("Activity not running");
        }
        Bitmap a2 = a(activity);
        if (a2 != null) {
            return a2;
        }
        throw new RuntimeException("Failed to capture screenshot");
    }

    private static void a(E2 e22, Bitmap bitmap) {
        try {
            WindowManager.LayoutParams layoutParams = e22.f40076b;
            View view = e22.f40075a;
            if (layoutParams != null && (layoutParams.flags & 2) == 2) {
                new Canvas(bitmap).drawARGB((int) (e22.f40076b.dimAmount * 255.0f), 0, 0, 0);
            }
            View rootView = view.getRootView();
            Canvas canvas = new Canvas(bitmap);
            canvas.translate(e22.f40078d, e22.f40077c);
            view.draw(canvas);
            a(rootView, canvas);
        } catch (Exception e10) {
            d4.a("Failed to capture root view.", e10);
        }
    }

    private static void a(Activity activity, Bitmap bitmap) {
        try {
            new y8().a(activity.getWindow(), bitmap);
            a(activity.getWindow().getDecorView(), new Canvas(bitmap));
        } catch (Exception e10) {
            d4.a("Failed to capture root view.", e10);
        }
    }

    private static void a(View view, Canvas canvas) {
        AbstractC2789s1.a(ua.b(view), canvas);
        AbstractC2789s1.b(ua.c(view), canvas);
        AbstractC2789s1.c(ua.d(view), canvas);
    }
}
