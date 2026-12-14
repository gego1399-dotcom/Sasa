package e;

import android.os.Build;
import android.window.BackEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3080a {

    /* renamed from: a, reason: collision with root package name */
    public final float f43059a;

    /* renamed from: b, reason: collision with root package name */
    public final float f43060b;

    /* renamed from: c, reason: collision with root package name */
    public final float f43061c;

    /* renamed from: d, reason: collision with root package name */
    public final int f43062d;

    /* renamed from: e, reason: collision with root package name */
    public final long f43063e;

    public C3080a(float f6, float f10, float f11, int i10, long j10) {
        this.f43059a = f6;
        this.f43060b = f10;
        this.f43061c = f11;
        this.f43062d = i10;
        this.f43063e = j10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BackEventCompat(touchX=");
        sb2.append(this.f43059a);
        sb2.append(", touchY=");
        sb2.append(this.f43060b);
        sb2.append(", progress=");
        sb2.append(this.f43061c);
        sb2.append(", swipeEdge=");
        sb2.append(this.f43062d);
        sb2.append(", frameTimeMillis=");
        return Rh.C.r(sb2, this.f43063e, ')');
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3080a(BackEvent backEvent) {
        this(backEvent.getTouchX(), backEvent.getTouchY(), backEvent.getProgress(), backEvent.getSwipeEdge(), Build.VERSION.SDK_INT >= 36 ? backEvent.getFrameTimeMillis() : 0L);
        Intrinsics.d(backEvent, "backEvent");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3080a(Y3.b navigationEvent) {
        this(navigationEvent.f18596c, navigationEvent.f18597d, navigationEvent.f18595b, navigationEvent.f18594a, navigationEvent.f18598e);
        Intrinsics.d(navigationEvent, "navigationEvent");
    }
}
