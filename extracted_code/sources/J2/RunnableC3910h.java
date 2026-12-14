package j2;

import android.os.Handler;
import android.widget.EditText;
import h2.AbstractC3541g;
import java.lang.ref.WeakReference;

/* renamed from: j2.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC3910h extends AbstractC3541g implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f49762a;

    public RunnableC3910h(EditText editText) {
        this.f49762a = new WeakReference(editText);
    }

    @Override // h2.AbstractC3541g
    public final void b() {
        Handler handler;
        EditText editText = (EditText) this.f49762a.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3911i.a((EditText) this.f49762a.get(), 1);
    }
}
