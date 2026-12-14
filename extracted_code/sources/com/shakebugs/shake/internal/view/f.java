package com.shakebugs.shake.internal.view;

import android.animation.Animator;
import android.view.View;
import com.shakebugs.shake.internal.view.PaletteView;
import java.util.List;

/* loaded from: classes4.dex */
public final class f implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41348a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ PaletteView f41349b;

    public f(PaletteView paletteView, int i10) {
        this.f41349b = paletteView;
        this.f41348a = i10;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i10;
        Animator animator;
        Animator b7;
        Animator animator2;
        PaletteView.i iVar;
        PaletteView.i iVar2;
        int i11;
        List list;
        int i12;
        Animator animator3;
        PaletteView paletteView = this.f41349b;
        i10 = paletteView.f41328f;
        int i13 = this.f41348a;
        if (i10 == i13) {
            paletteView.c();
            return;
        }
        animator = paletteView.f41332j;
        if (animator != null) {
            animator3 = paletteView.f41332j;
            if (animator3.isRunning()) {
                return;
            }
        }
        b7 = paletteView.b(i13);
        paletteView.f41332j = b7;
        animator2 = paletteView.f41332j;
        animator2.start();
        paletteView.f41328f = i13;
        iVar = paletteView.f41329g;
        if (iVar != null) {
            iVar2 = paletteView.f41329g;
            i11 = paletteView.f41328f;
            list = paletteView.f41325c;
            i12 = paletteView.f41328f;
            iVar2.a(i11, ((Integer) list.get(i12)).intValue());
        }
    }
}
