package Hh;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.Window;
import android.view.WindowInsets;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public final class x {
    public static void a(Context context, io.flutter.embedding.engine.renderer.h hVar) {
        Window window;
        Activity w6 = Vb.c.w(context);
        WindowInsets windowInsets = null;
        if (w6 != null && (window = w6.getWindow()) != null) {
            windowInsets = window.getDecorView().getRootWindowInsets();
        }
        List boundingRects = windowInsets == null ? Collections.EMPTY_LIST : windowInsets.getBoundingRects(WindowInsets.Type.captionBar());
        int i10 = hVar.f47309h;
        Iterator it = boundingRects.iterator();
        while (it.hasNext()) {
            i10 = Math.max(i10, ((Rect) it.next()).bottom);
        }
        hVar.f47309h = i10;
    }
}
