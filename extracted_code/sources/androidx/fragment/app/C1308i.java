package androidx.fragment.app;

import android.animation.AnimatorSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1308i {

    /* renamed from: a, reason: collision with root package name */
    public static final C1308i f21506a = new C1308i();

    public final void a(AnimatorSet animatorSet) {
        Intrinsics.d(animatorSet, "animatorSet");
        animatorSet.reverse();
    }

    public final void b(AnimatorSet animatorSet, long j10) {
        Intrinsics.d(animatorSet, "animatorSet");
        animatorSet.setCurrentPlayTime(j10);
    }
}
