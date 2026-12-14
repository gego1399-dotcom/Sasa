package androidx.lifecycle;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/lifecycle/ProcessLifecycleOwner;", "Landroidx/lifecycle/x;", "<init>", "()V", "androidx/lifecycle/M", "lifecycle-process_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* loaded from: classes.dex */
public final class ProcessLifecycleOwner implements InterfaceC1349x {

    /* renamed from: i, reason: collision with root package name */
    public static final ProcessLifecycleOwner f21678i = new ProcessLifecycleOwner();

    /* renamed from: a, reason: collision with root package name */
    public int f21679a;

    /* renamed from: b, reason: collision with root package name */
    public int f21680b;

    /* renamed from: e, reason: collision with root package name */
    public Handler f21683e;

    /* renamed from: c, reason: collision with root package name */
    public boolean f21681c = true;

    /* renamed from: d, reason: collision with root package name */
    public boolean f21682d = true;

    /* renamed from: f, reason: collision with root package name */
    public final C1351z f21684f = new C1351z(this, true);

    /* renamed from: g, reason: collision with root package name */
    public final A2.a f21685g = new A2.a(9, this);

    /* renamed from: h, reason: collision with root package name */
    public final C1328b f21686h = new C1328b(this);

    private ProcessLifecycleOwner() {
    }

    public final void a() {
        int i10 = this.f21680b + 1;
        this.f21680b = i10;
        if (i10 == 1) {
            if (this.f21681c) {
                this.f21684f.f(EnumC1342p.ON_RESUME);
                this.f21681c = false;
            } else {
                Handler handler = this.f21683e;
                Intrinsics.checkNotNull(handler);
                handler.removeCallbacks(this.f21685g);
            }
        }
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public final r getLifecycle() {
        return this.f21684f;
    }
}
