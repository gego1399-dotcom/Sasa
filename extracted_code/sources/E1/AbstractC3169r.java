package e1;

import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;

/* renamed from: e1.r, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3169r {

    /* renamed from: a, reason: collision with root package name */
    public static final C3167p f43902a = new C3167p();

    /* renamed from: b, reason: collision with root package name */
    public static final long f43903b;

    static {
        long j10 = 0;
        f43903b = (j10 & 4294967295L) | (j10 << 32);
    }

    public static final TextDirectionHeuristic a(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.LOCALE : TextDirectionHeuristics.ANYRTL_LTR : TextDirectionHeuristics.FIRSTSTRONG_RTL : TextDirectionHeuristics.FIRSTSTRONG_LTR : TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
    }
}
