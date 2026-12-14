package R1;

import android.view.View;
import android.view.Window;
import androidx.recyclerview.widget.LinearLayoutManager;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes3.dex */
public final class I0 extends A2.k {

    /* renamed from: g, reason: collision with root package name */
    public final Window f13099g;

    public I0(Window window, C3.c cVar) {
        this.f13099g = window;
    }

    @Override // A2.k
    public final boolean G() {
        return (this.f13099g.getDecorView().getSystemUiVisibility() & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 0;
    }

    @Override // A2.k
    public final void W(boolean z5) {
        if (!z5) {
            f0(16);
            return;
        }
        Window window = this.f13099g;
        window.clearFlags(134217728);
        window.addFlags(LinearLayoutManager.INVALID_OFFSET);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(16 | decorView.getSystemUiVisibility());
    }

    @Override // A2.k
    public final void X(boolean z5) {
        if (!z5) {
            f0(JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
            return;
        }
        Window window = this.f13099g;
        window.clearFlags(67108864);
        window.addFlags(LinearLayoutManager.INVALID_OFFSET);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(8192 | decorView.getSystemUiVisibility());
    }

    public final void f0(int i10) {
        View decorView = this.f13099g.getDecorView();
        decorView.setSystemUiVisibility((~i10) & decorView.getSystemUiVisibility());
    }
}
