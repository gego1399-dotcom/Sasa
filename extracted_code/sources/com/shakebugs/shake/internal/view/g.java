package com.shakebugs.shake.internal.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.shakebugs.shake.internal.view.PaletteView;

/* loaded from: classes4.dex */
public final class g extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaletteView f41350a;

    public g(PaletteView paletteView) {
        this.f41350a = paletteView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        PaletteView.i iVar;
        PaletteView.i iVar2;
        PaletteView.i iVar3;
        super.onAnimationEnd(animator);
        PaletteView paletteView = this.f41350a;
        paletteView.setVisibility(8);
        iVar = paletteView.f41329g;
        if (iVar != null) {
            iVar2 = paletteView.f41329g;
            iVar2.a(false);
            iVar3 = paletteView.f41329g;
            iVar3.a(true);
        }
    }
}
