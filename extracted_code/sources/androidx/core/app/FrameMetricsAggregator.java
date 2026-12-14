package androidx.core.app;

import A0.C0065i;
import E1.WindowOnFrameMetricsAvailableListenerC0269i;
import android.util.SparseIntArray;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class FrameMetricsAggregator {

    /* renamed from: a, reason: collision with root package name */
    public final C0065i f21151a;

    public FrameMetricsAggregator() {
        this(1);
    }

    public final SparseIntArray[] a() {
        return (SparseIntArray[]) this.f21151a.f304b;
    }

    public final void b() {
        C0065i c0065i = this.f21151a;
        Object obj = c0065i.f304b;
        c0065i.f304b = new SparseIntArray[9];
    }

    public FrameMetricsAggregator(int i10) {
        C0065i c0065i = new C0065i();
        c0065i.f304b = new SparseIntArray[9];
        c0065i.f305c = new ArrayList();
        c0065i.f306d = new WindowOnFrameMetricsAvailableListenerC0269i(c0065i);
        c0065i.f303a = i10;
        this.f21151a = c0065i;
    }
}
