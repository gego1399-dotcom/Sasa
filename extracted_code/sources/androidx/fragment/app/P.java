package androidx.fragment.app;

import R1.ViewTreeObserverOnPreDrawListenerC0781z;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* loaded from: classes3.dex */
public final class P extends AnimationSet implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f21456a;

    /* renamed from: b, reason: collision with root package name */
    public final View f21457b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f21458c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f21459d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f21460e;

    public P(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f21460e = true;
        this.f21456a = viewGroup;
        this.f21457b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j10, Transformation transformation) {
        this.f21460e = true;
        if (this.f21458c) {
            return !this.f21459d;
        }
        if (!super.getTransformation(j10, transformation)) {
            this.f21458c = true;
            ViewTreeObserverOnPreDrawListenerC0781z.a(this.f21456a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5 = this.f21458c;
        ViewGroup viewGroup = this.f21456a;
        if (z5 || !this.f21460e) {
            viewGroup.endViewTransition(this.f21457b);
            this.f21459d = true;
        } else {
            this.f21460e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j10, Transformation transformation, float f6) {
        this.f21460e = true;
        if (this.f21458c) {
            return !this.f21459d;
        }
        if (!super.getTransformation(j10, transformation, f6)) {
            this.f21458c = true;
            ViewTreeObserverOnPreDrawListenerC0781z.a(this.f21456a, this);
        }
        return true;
    }
}
