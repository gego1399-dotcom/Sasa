package Bc;

import Oc.g;
import Wc.j;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.res.ColorStateList;
import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.shakebugs.shake.internal.view.PaletteView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import y4.u;
import z4.e;

/* loaded from: classes3.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1929a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1930b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f1929a = i10;
        this.f1930b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        switch (this.f1929a) {
            case 5:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1930b;
                actionBarOverlayLayout.f20305w = null;
                actionBarOverlayLayout.f20295j = false;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        switch (this.f1929a) {
            case 0:
                ((HideBottomViewOnScrollBehavior) this.f1930b).f31135h = null;
                break;
            case 1:
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) this.f1930b;
                bottomSheetBehavior.K(5);
                WeakReference weakReference = bottomSheetBehavior.f31163U;
                if (weakReference != null && weakReference.get() != null) {
                    ((View) bottomSheetBehavior.f31163U.get()).requestLayout();
                    break;
                }
                break;
            case 2:
                g gVar = (g) this.f1930b;
                gVar.f11266b.setTranslationY(BitmapDescriptorFactory.HUE_RED);
                gVar.b(BitmapDescriptorFactory.HUE_RED);
                break;
            case 3:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f1930b;
                sideSheetBehavior.x(5);
                WeakReference weakReference2 = sideSheetBehavior.f31375p;
                if (weakReference2 != null && weakReference2.get() != null) {
                    ((View) sideSheetBehavior.f31375p.get()).requestLayout();
                    break;
                }
                break;
            case 4:
                j jVar = (j) this.f1930b;
                jVar.p();
                jVar.f17890r.start();
                break;
            case 5:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f1930b;
                actionBarOverlayLayout.f20305w = null;
                actionBarOverlayLayout.f20295j = false;
                break;
            case 6:
            default:
                super.onAnimationEnd(animator);
                break;
            case 7:
                ((u) this.f1930b).m();
                animator.removeListener(this);
                break;
            case 8:
                e eVar = (e) this.f1930b;
                ArrayList arrayList = new ArrayList(eVar.f59000e);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ColorStateList colorStateList = ((Hc.a) arrayList.get(i10)).f6320b.f31228o;
                    if (colorStateList != null) {
                        eVar.setTintList(colorStateList);
                    }
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        switch (this.f1929a) {
            case 6:
                super.onAnimationStart(animator);
                PaletteView paletteView = (PaletteView) this.f1930b;
                paletteView.d();
                paletteView.setVisibility(0);
                break;
            case 7:
            default:
                super.onAnimationStart(animator);
                break;
            case 8:
                e eVar = (e) this.f1930b;
                ArrayList arrayList = new ArrayList(eVar.f59000e);
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    com.google.android.material.checkbox.b bVar = ((Hc.a) arrayList.get(i10)).f6320b;
                    ColorStateList colorStateList = bVar.f31228o;
                    if (colorStateList != null) {
                        eVar.setTint(colorStateList.getColorForState(bVar.f31232s, colorStateList.getDefaultColor()));
                    }
                }
                break;
        }
    }
}
