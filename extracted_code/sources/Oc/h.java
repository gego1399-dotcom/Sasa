package Oc;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class h extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f11278a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11279b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f11280c;

    public h(i iVar, boolean z5, int i10) {
        this.f11280c = iVar;
        this.f11278a = z5;
        this.f11279b = i10;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        i iVar = this.f11280c;
        iVar.f11266b.setTranslationX(BitmapDescriptorFactory.HUE_RED);
        iVar.a(BitmapDescriptorFactory.HUE_RED, this.f11278a, this.f11279b);
    }
}
