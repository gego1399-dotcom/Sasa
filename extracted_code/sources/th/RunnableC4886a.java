package th;

import Hh.n;
import Hh.w;
import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.Choreographer;
import android.view.PixelCopy;
import g2.ChoreographerFrameCallbackC3348a;
import io.sentry.android.core.internal.util.l;
import mi.K0;
import ug.h0;

/* renamed from: th.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class RunnableC4886a implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55226a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f55227b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f55228c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f55229d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f55230e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f55231f;

    public /* synthetic */ RunnableC4886a(h0 h0Var, String str, String str2, boolean z5, BluetoothDevice bluetoothDevice) {
        this.f55226a = 2;
        this.f55228c = h0Var;
        this.f55229d = str;
        this.f55230e = str2;
        this.f55227b = z5;
        this.f55231f = bluetoothDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f55226a) {
            case 0:
                Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC3348a(1, new RunnableC4886a(this.f55227b, (w) this.f55228c, (io.flutter.plugin.common.a) this.f55229d, (Handler) this.f55230e, (Handler) this.f55231f, 1)));
                break;
            case 1:
                w wVar = (w) this.f55228c;
                io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) this.f55229d;
                Handler handler = (Handler) this.f55230e;
                Handler handler2 = (Handler) this.f55231f;
                if (!this.f55227b) {
                    n nVar = wVar.f6620e;
                    Choreographer.getInstance().postFrameCallback(new ChoreographerFrameCallbackC3348a(1, new RunnableC4886a(nVar != null ? nVar.c() : false, wVar, aVar, handler, handler2, 0)));
                    break;
                } else {
                    Bitmap createBitmap = Bitmap.createBitmap(wVar.getWidth(), wVar.getHeight(), Bitmap.Config.ARGB_8888);
                    int[] iArr = new int[2];
                    wVar.getLocationInWindow(iArr);
                    int i10 = iArr[0];
                    int i11 = iArr[1];
                    PixelCopy.request(((Activity) wVar.getContext()).getWindow(), new Rect(i10, i11, wVar.getWidth() + i10, wVar.getHeight() + i11), createBitmap, new l(2, createBitmap, aVar), handler);
                    break;
                }
            default:
                h0 h0Var = (h0) this.f55228c;
                h0Var.f55670e.b((String) this.f55229d, (String) this.f55230e, this.f55227b, ((BluetoothDevice) this.f55231f).getName(), new K0(27));
                break;
        }
    }

    public /* synthetic */ RunnableC4886a(boolean z5, w wVar, io.flutter.plugin.common.a aVar, Handler handler, Handler handler2, int i10) {
        this.f55226a = i10;
        this.f55227b = z5;
        this.f55228c = wVar;
        this.f55229d = aVar;
        this.f55230e = handler;
        this.f55231f = handler2;
    }
}
