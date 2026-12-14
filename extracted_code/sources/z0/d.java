package Z0;

import A.P;
import A0.M;
import B.C0134f;
import D.C0229b;
import R1.C0749c;
import a1.C1117q;
import android.graphics.Rect;
import android.os.CancellationSignal;
import android.view.ScrollCaptureCallback;
import android.view.ScrollCaptureSession;
import androidx.compose.ui.platform.AndroidComposeView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.A0;
import dl.E0;
import dl.J;
import h0.H0;
import h0.InterfaceC3475b0;
import java.util.function.Consumer;
import q1.p;

/* loaded from: classes3.dex */
public final class d implements ScrollCaptureCallback {

    /* renamed from: a, reason: collision with root package name */
    public final C1117q f19060a;

    /* renamed from: b, reason: collision with root package name */
    public final p f19061b;

    /* renamed from: c, reason: collision with root package name */
    public final C0749c f19062c;

    /* renamed from: d, reason: collision with root package name */
    public final AndroidComposeView f19063d;

    /* renamed from: e, reason: collision with root package name */
    public final il.d f19064e;

    /* renamed from: f, reason: collision with root package name */
    public final g f19065f;

    public d(C1117q c1117q, p pVar, il.d dVar, C0749c c0749c, AndroidComposeView androidComposeView) {
        this.f19060a = c1117q;
        this.f19061b = pVar;
        this.f19062c = c0749c;
        this.f19063d = androidComposeView;
        this.f19064e = new il.d(dVar.f47216a.plus(e.f19066a));
        this.f19065f = new g(pVar.b(), new c(this, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r4 == r1) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(Z0.d r10, android.view.ScrollCaptureSession r11, q1.p r12, Cj.c r13) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Z0.d.a(Z0.d, android.view.ScrollCaptureSession, q1.p, Cj.c):java.lang.Object");
    }

    public final void onScrollCaptureEnd(Runnable runnable) {
        J.x(this.f19064e, A0.f42924a, null, new C0229b(this, runnable, null, 24), 2);
    }

    public final void onScrollCaptureImageRequest(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Rect rect, Consumer consumer) {
        E0 x10 = J.x(this.f19064e, null, null, new C0134f(this, scrollCaptureSession, rect, consumer, null, 8), 3);
        x10.l(new P(24, cancellationSignal));
        cancellationSignal.setOnCancelListener(new Y.g(1, x10));
    }

    public final void onScrollCaptureSearch(CancellationSignal cancellationSignal, Consumer consumer) {
        consumer.accept(M.u(this.f19061b));
    }

    public final void onScrollCaptureStart(ScrollCaptureSession scrollCaptureSession, CancellationSignal cancellationSignal, Runnable runnable) {
        this.f19065f.f19071b = BitmapDescriptorFactory.HUE_RED;
        ((H0) ((InterfaceC3475b0) this.f19062c.f13135b)).setValue(Boolean.TRUE);
        runnable.run();
    }
}
