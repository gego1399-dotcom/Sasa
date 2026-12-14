package W0;

import P2.u;
import android.os.Build;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Object f17213a;

    /* renamed from: b, reason: collision with root package name */
    public final View f17214b;

    public a(ContentCaptureSession contentCaptureSession, View view) {
        this.f17213a = contentCaptureSession;
        this.f17214b = view;
    }

    public final void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            Sd.a.g(this.f17213a).notifyViewsDisappeared(this.f17214b.getAutofillId(), new long[]{Long.MIN_VALUE});
        }
    }

    public final AutofillId b(long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            return Sd.a.g(this.f17213a).newAutofillId(this.f17214b.getAutofillId(), j10);
        }
        return null;
    }

    public final u c(AutofillId autofillId, long j10) {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        return new u(28, Sd.a.g(this.f17213a).newVirtualViewStructure(autofillId, j10));
    }

    public final void d(ViewStructure viewStructure) {
        if (Build.VERSION.SDK_INT >= 29) {
            Sd.a.g(this.f17213a).notifyViewAppeared(viewStructure);
        }
    }

    public final void e(AutofillId autofillId) {
        if (Build.VERSION.SDK_INT >= 29) {
            Sd.a.g(this.f17213a).notifyViewDisappeared(autofillId);
        }
    }

    public final void f(AutofillId autofillId, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            ((ContentCaptureSession) this.f17213a).notifyViewTextChanged(autofillId, str);
        }
    }
}
