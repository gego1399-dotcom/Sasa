package R1;

import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public class J0 extends A2.k {

    /* renamed from: g, reason: collision with root package name */
    public final WindowInsetsController f13105g;

    /* renamed from: h, reason: collision with root package name */
    public final Window f13106h;

    public J0(Window window, C3.c cVar) {
        this.f13105g = window.getInsetsController();
        this.f13106h = window;
    }

    @Override // A2.k
    public boolean G() {
        Window window = this.f13106h;
        if (window == null) {
            this.f13105g.setSystemBarsAppearance(0, 0);
            if ((this.f13105g.getSystemBarsAppearance() & 8) == 0) {
                return false;
            }
        } else if ((window.getDecorView().getSystemUiVisibility() & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 0) {
            return false;
        }
        return true;
    }

    @Override // A2.k
    public void W(boolean z5) {
        f0(16, 16, z5);
    }

    @Override // A2.k
    public void X(boolean z5) {
        f0(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE, 8, z5);
    }

    public final void f0(int i10, int i11, boolean z5) {
        Window window = this.f13106h;
        if (window == null) {
            if (z5) {
                this.f13105g.setSystemBarsAppearance(i11, i11);
                return;
            } else {
                this.f13105g.setSystemBarsAppearance(0, i11);
                return;
            }
        }
        if (z5) {
            View decorView = window.getDecorView();
            decorView.setSystemUiVisibility(i10 | decorView.getSystemUiVisibility());
        } else {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility((~i10) & decorView2.getSystemUiVisibility());
        }
    }
}
