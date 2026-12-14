package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.talabat.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1300e extends AbstractC1310j {

    /* renamed from: b, reason: collision with root package name */
    public final boolean f21491b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f21492c;

    /* renamed from: d, reason: collision with root package name */
    public O f21493d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1300e(H0 operation, boolean z5) {
        super(operation);
        Intrinsics.d(operation, "operation");
        this.f21491b = z5;
    }

    public final O c(Context context) {
        Animation loadAnimation;
        O o3;
        if (this.f21492c) {
            return this.f21493d;
        }
        H0 h02 = this.f21510a;
        I i10 = h02.f21437c;
        boolean z5 = h02.f21435a == 2;
        int nextTransition = i10.getNextTransition();
        int popEnterAnim = this.f21491b ? z5 ? i10.getPopEnterAnim() : i10.getPopExitAnim() : z5 ? i10.getEnterAnim() : i10.getExitAnim();
        i10.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = i10.mContainer;
        O o10 = null;
        if (viewGroup != null && viewGroup.getTag(R.id.visible_removing_fragment_view_tag) != null) {
            i10.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        }
        ViewGroup viewGroup2 = i10.mContainer;
        if (viewGroup2 == null || viewGroup2.getLayoutTransition() == null) {
            Animation onCreateAnimation = i10.onCreateAnimation(nextTransition, z5, popEnterAnim);
            if (onCreateAnimation != null) {
                o10 = new O(onCreateAnimation);
            } else {
                Animator onCreateAnimator = i10.onCreateAnimator(nextTransition, z5, popEnterAnim);
                if (onCreateAnimator != null) {
                    o10 = new O(onCreateAnimator);
                } else {
                    if (popEnterAnim == 0 && nextTransition != 0) {
                        popEnterAnim = nextTransition != 4097 ? nextTransition != 8194 ? nextTransition != 8197 ? nextTransition != 4099 ? nextTransition != 4100 ? -1 : z5 ? Qb.a.D(context, android.R.attr.activityOpenEnterAnimation) : Qb.a.D(context, android.R.attr.activityOpenExitAnimation) : z5 ? R.animator.fragment_fade_enter : R.animator.fragment_fade_exit : z5 ? Qb.a.D(context, android.R.attr.activityCloseEnterAnimation) : Qb.a.D(context, android.R.attr.activityCloseExitAnimation) : z5 ? R.animator.fragment_close_enter : R.animator.fragment_close_exit : z5 ? R.animator.fragment_open_enter : R.animator.fragment_open_exit;
                    }
                    if (popEnterAnim != 0) {
                        boolean equals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
                        try {
                            if (equals) {
                                try {
                                    loadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                                } catch (Resources.NotFoundException e10) {
                                    throw e10;
                                } catch (RuntimeException unused) {
                                }
                                if (loadAnimation != null) {
                                    o3 = new O(loadAnimation);
                                    o10 = o3;
                                }
                            }
                            Animator loadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                            if (loadAnimator != null) {
                                o3 = new O(loadAnimator);
                                o10 = o3;
                            }
                        } catch (RuntimeException e11) {
                            if (equals) {
                                throw e11;
                            }
                            Animation loadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                            if (loadAnimation2 != null) {
                                o10 = new O(loadAnimation2);
                            }
                        }
                    }
                }
            }
        }
        this.f21493d = o10;
        this.f21492c = true;
        return o10;
    }
}
