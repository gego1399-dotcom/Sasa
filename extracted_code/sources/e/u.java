package e;

import android.view.Window;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public class u extends t {
    @Override // e.s, e.r
    public void a(Window window) {
        Intrinsics.d(window, "window");
        window.getAttributes().layoutInDisplayCutoutMode = 3;
    }
}
