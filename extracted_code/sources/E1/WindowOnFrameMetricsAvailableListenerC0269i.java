package E1;

import A0.C0065i;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;

/* renamed from: E1.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class WindowOnFrameMetricsAvailableListenerC0269i implements Window.OnFrameMetricsAvailableListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0065i f3694a;

    public WindowOnFrameMetricsAvailableListenerC0269i(C0065i c0065i) {
        this.f3694a = c0065i;
    }

    @Override // android.view.Window.OnFrameMetricsAvailableListener
    public final void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i10) {
        C0065i c0065i = this.f3694a;
        int i11 = c0065i.f303a;
        if ((i11 & 1) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[0], frameMetrics.getMetric(8));
        }
        if ((i11 & 2) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[1], frameMetrics.getMetric(1));
        }
        if ((i11 & 4) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[2], frameMetrics.getMetric(3));
        }
        if ((i11 & 8) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[3], frameMetrics.getMetric(4));
        }
        if ((i11 & 16) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[4], frameMetrics.getMetric(5));
        }
        if ((i11 & 64) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[6], frameMetrics.getMetric(7));
        }
        if ((i11 & 32) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[5], frameMetrics.getMetric(6));
        }
        if ((i11 & 128) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[7], frameMetrics.getMetric(0));
        }
        if ((i11 & 256) != 0) {
            C0065i.a(((SparseIntArray[]) c0065i.f304b)[8], frameMetrics.getMetric(2));
        }
    }
}
