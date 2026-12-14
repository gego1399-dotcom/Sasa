package Ye;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.google.android.gms.maps.model.LatLng;

/* loaded from: classes3.dex */
public final class d extends AnimatorListenerAdapter implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final h f18742a;

    /* renamed from: b, reason: collision with root package name */
    public final lc.f f18743b;

    /* renamed from: c, reason: collision with root package name */
    public final LatLng f18744c;

    /* renamed from: d, reason: collision with root package name */
    public final LatLng f18745d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f18746e;

    /* renamed from: f, reason: collision with root package name */
    public Ze.b f18747f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f18748g;

    public d(k kVar, h hVar, LatLng latLng, LatLng latLng2) {
        this.f18748g = kVar;
        this.f18742a = hVar;
        this.f18743b = hVar.f18765a;
        this.f18744c = latLng;
        this.f18745d = latLng2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.f18746e) {
            k kVar = this.f18748g;
            f fVar = kVar.f18789j;
            lc.f fVar2 = this.f18743b;
            fVar.a(fVar2);
            kVar.m.a(fVar2);
            this.f18747f.g(fVar2);
        }
        this.f18742a.f18766b = this.f18745d;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        LatLng latLng = this.f18745d;
        double d7 = latLng.f30723a;
        LatLng latLng2 = this.f18744c;
        double d8 = latLng2.f30723a;
        double d10 = animatedFraction;
        double d11 = ((d7 - d8) * d10) + d8;
        double d12 = latLng.f30724b - latLng2.f30724b;
        if (Math.abs(d12) > 180.0d) {
            d12 -= Math.signum(d12) * 360.0d;
        }
        this.f18743b.g(new LatLng(d11, (d12 * d10) + latLng2.f30724b));
    }
}
