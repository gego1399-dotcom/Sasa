package zc;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import java.util.ArrayList;
import y.U;

/* renamed from: zc.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5416b {

    /* renamed from: a, reason: collision with root package name */
    public final U f59148a = new U(0);

    /* renamed from: b, reason: collision with root package name */
    public final U f59149b = new U(0);

    public static C5416b a(Context context, int i10) {
        try {
            Animator loadAnimator = AnimatorInflater.loadAnimator(context, i10);
            if (loadAnimator instanceof AnimatorSet) {
                return b(((AnimatorSet) loadAnimator).getChildAnimations());
            }
            if (loadAnimator == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(loadAnimator);
            return b(arrayList);
        } catch (Exception e10) {
            Log.w("MotionSpec", "Can't load animation resource ID #0x" + Integer.toHexString(i10), e10);
            return null;
        }
    }

    public static C5416b b(ArrayList arrayList) {
        C5416b c5416b = new C5416b();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Animator animator = (Animator) arrayList.get(i10);
            if (!(animator instanceof ObjectAnimator)) {
                throw new IllegalArgumentException("Animator must be an ObjectAnimator: " + animator);
            }
            ObjectAnimator objectAnimator = (ObjectAnimator) animator;
            c5416b.f59149b.put(objectAnimator.getPropertyName(), objectAnimator.getValues());
            String propertyName = objectAnimator.getPropertyName();
            long startDelay = objectAnimator.getStartDelay();
            long duration = objectAnimator.getDuration();
            TimeInterpolator interpolator = objectAnimator.getInterpolator();
            if ((interpolator instanceof AccelerateDecelerateInterpolator) || interpolator == null) {
                interpolator = AbstractC5415a.f59144b;
            } else if (interpolator instanceof AccelerateInterpolator) {
                interpolator = AbstractC5415a.f59145c;
            } else if (interpolator instanceof DecelerateInterpolator) {
                interpolator = AbstractC5415a.f59146d;
            }
            C5417c c5417c = new C5417c();
            c5417c.f59153d = 0;
            c5417c.f59154e = 1;
            c5417c.f59150a = startDelay;
            c5417c.f59151b = duration;
            c5417c.f59152c = interpolator;
            c5417c.f59153d = objectAnimator.getRepeatCount();
            c5417c.f59154e = objectAnimator.getRepeatMode();
            c5416b.f59148a.put(propertyName, c5417c);
        }
        return c5416b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C5416b) {
            return this.f59148a.equals(((C5416b) obj).f59148a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f59148a.hashCode();
    }

    public final String toString() {
        return "\n" + C5416b.class.getName() + '{' + Integer.toHexString(System.identityHashCode(this)) + " timings: " + this.f59148a + "}\n";
    }
}
