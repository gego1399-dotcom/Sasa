package androidx.recyclerview.widget;

import android.util.Log;
import android.view.animation.Interpolator;

/* loaded from: classes3.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public int f22342a;

    /* renamed from: b, reason: collision with root package name */
    public int f22343b;

    /* renamed from: c, reason: collision with root package name */
    public int f22344c;

    /* renamed from: d, reason: collision with root package name */
    public int f22345d;

    /* renamed from: e, reason: collision with root package name */
    public Interpolator f22346e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f22347f;

    /* renamed from: g, reason: collision with root package name */
    public int f22348g;

    public final void a(RecyclerView recyclerView) {
        int i10 = this.f22345d;
        if (i10 >= 0) {
            this.f22345d = -1;
            recyclerView.O(i10);
            this.f22347f = false;
            return;
        }
        if (!this.f22347f) {
            this.f22348g = 0;
            return;
        }
        Interpolator interpolator = this.f22346e;
        if (interpolator != null && this.f22344c < 1) {
            throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
        }
        int i11 = this.f22344c;
        if (i11 < 1) {
            throw new IllegalStateException("Scroll duration must be a positive number");
        }
        recyclerView.f22116T0.c(this.f22342a, this.f22343b, i11, interpolator);
        int i12 = this.f22348g + 1;
        this.f22348g = i12;
        if (i12 > 10) {
            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
        }
        this.f22347f = false;
    }
}
