package m2;

import androidx.fragment.app.I;
import androidx.fragment.app.k0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: m2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4195c {

    /* renamed from: a, reason: collision with root package name */
    public static final C4194b f51596a = C4194b.f51595a;

    public static C4194b a(I i10) {
        while (i10 != null) {
            if (i10.isAdded()) {
                Intrinsics.c(i10.getParentFragmentManager(), "declaringFragment.parentFragmentManager");
            }
            i10 = i10.getParentFragment();
        }
        return f51596a;
    }

    public static void b(AbstractC4205m abstractC4205m) {
        if (k0.L(3)) {
            abstractC4205m.f51597a.getClass();
        }
    }
}
