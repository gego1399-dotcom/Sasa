package T0;

import android.os.Build;
import android.view.ViewConfiguration;

/* renamed from: T0.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0894b0 implements c1 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewConfiguration f15359a;

    public C0894b0(ViewConfiguration viewConfiguration) {
        this.f15359a = viewConfiguration;
    }

    @Override // T0.c1
    public final long a() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // T0.c1
    public final long b() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // T0.c1
    public final float c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC0896c0.b(this.f15359a);
        }
        return 2.0f;
    }

    @Override // T0.c1
    public final float e() {
        return this.f15359a.getScaledMaximumFlingVelocity();
    }

    @Override // T0.c1
    public final float f() {
        return this.f15359a.getScaledTouchSlop();
    }

    @Override // T0.c1
    public final float g() {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC0896c0.a(this.f15359a);
        }
        return 16.0f;
    }
}
