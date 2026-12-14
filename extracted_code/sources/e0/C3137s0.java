package e0;

import B.C0128c;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import kotlin.jvm.functions.Function0;

/* renamed from: e0.s0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3137s0 implements OnBackAnimationCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ dl.G f43744a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0128c f43745b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f43746c;

    public C3137s0(Function0 function0, C0128c c0128c, dl.G g8) {
        this.f43744a = g8;
        this.f43745b = c0128c;
        this.f43746c = function0;
    }

    public final void onBackCancelled() {
        dl.J.x(this.f43744a, null, null, new C3134q0(this.f43745b, null, 0), 3);
    }

    public final void onBackInvoked() {
        this.f43746c.invoke();
    }

    public final void onBackProgressed(BackEvent backEvent) {
        dl.J.x(this.f43744a, null, null, new C3135r0(this.f43745b, backEvent, null, 0), 3);
    }

    public final void onBackStarted(BackEvent backEvent) {
        dl.J.x(this.f43744a, null, null, new C3135r0(this.f43745b, backEvent, null, 1), 3);
    }
}
