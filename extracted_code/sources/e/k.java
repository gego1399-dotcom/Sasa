package e;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.huawei.hms.android.HwBuildEx;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class k implements j, ViewTreeObserver.OnDrawListener, Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final long f43076a = SystemClock.uptimeMillis() + HwBuildEx.VersionCodes.CUR_DEVELOPMENT;

    /* renamed from: b, reason: collision with root package name */
    public Runnable f43077b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f43078c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f43079d;

    public k(n nVar) {
        this.f43079d = nVar;
    }

    public final void a(View view) {
        if (this.f43078c) {
            return;
        }
        this.f43078c = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Intrinsics.d(runnable, "runnable");
        this.f43077b = runnable;
        View decorView = this.f43079d.getWindow().getDecorView();
        Intrinsics.c(decorView, "getDecorView(...)");
        if (!this.f43078c) {
            decorView.postOnAnimation(new Ye.p(12, this));
        } else if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        Runnable runnable = this.f43077b;
        n nVar = this.f43079d;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f43076a) {
                this.f43078c = false;
                nVar.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f43077b = null;
        if (nVar.getFullyDrawnReporter().b()) {
            this.f43078c = false;
            nVar.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f43079d.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
