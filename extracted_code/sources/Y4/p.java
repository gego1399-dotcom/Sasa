package y4;

import android.animation.Animator;
import android.animation.AnimatorSet;

/* loaded from: classes3.dex */
public abstract class p {
    public static long a(Animator animator) {
        return animator.getTotalDuration();
    }

    public static void b(Animator animator, long j10) {
        ((AnimatorSet) animator).setCurrentPlayTime(j10);
    }
}
