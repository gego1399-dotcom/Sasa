package androidx.fragment.app;

import android.animation.AnimatorSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1306h {

    /* renamed from: a, reason: collision with root package name */
    public static final C1306h f21505a = new C1306h();

    public final long a(AnimatorSet animatorSet) {
        Intrinsics.d(animatorSet, "animatorSet");
        return animatorSet.getTotalDuration();
    }
}
