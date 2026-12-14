package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class c implements Animator.AnimatorListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f22533a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f22534b;

    public c(e eVar, d dVar) {
        this.f22534b = eVar;
        this.f22533a = dVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        e eVar = this.f22534b;
        d dVar = this.f22533a;
        eVar.a(1.0f, dVar, true);
        dVar.f22545k = dVar.f22539e;
        dVar.f22546l = dVar.f22540f;
        dVar.m = dVar.f22541g;
        dVar.a((dVar.f22544j + 1) % dVar.f22543i.length);
        if (!eVar.f22561f) {
            eVar.f22560e += 1.0f;
            return;
        }
        eVar.f22561f = false;
        animator.cancel();
        animator.setDuration(1332L);
        animator.start();
        if (dVar.n) {
            dVar.n = false;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.f22534b.f22560e = BitmapDescriptorFactory.HUE_RED;
    }
}
