package Ye;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes3.dex */
public final class m extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final o f18798a;

    /* renamed from: b, reason: collision with root package name */
    public final lc.f f18799b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f18800c;

    /* renamed from: d, reason: collision with root package name */
    public final LatLng f18801d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f18802e;

    /* renamed from: f, reason: collision with root package name */
    public Ze.b f18803f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f18804g;

    public m(q qVar, o oVar, LatLng latLng, LatLng latLng2) {
        this.f18804g = qVar;
        this.f18798a = oVar;
        this.f18799b = oVar.f18809a;
        this.f18800c = latLng;
        this.f18801d = latLng2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f18802e) {
            q qVar = this.f18804g;
            Ve.a aVar = qVar.f18824j;
            lc.f fVar = this.f18799b;
            aVar.k(fVar);
            qVar.m.k(fVar);
            this.f18803f.g(fVar);
        }
        this.f18798a.f18810b = this.f18801d;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        LatLng latLng;
        lc.f fVar;
        LatLng latLng2 = this.f18801d;
        if (latLng2 == null || (latLng = this.f18800c) == null || (fVar = this.f18799b) == null) {
            return;
        }
        float animatedFraction = valueAnimator.getAnimatedFraction();
        double d7 = latLng2.f30723a;
        double d8 = latLng.f30723a;
        double d10 = animatedFraction;
        double d11 = ((d7 - d8) * d10) + d8;
        double d12 = latLng2.f30724b - latLng.f30724b;
        if (Math.abs(d12) > 180.0d) {
            d12 -= Math.signum(d12) * 360.0d;
        }
        fVar.g(new LatLng(d11, (d12 * d10) + latLng.f30724b));
    }
}
