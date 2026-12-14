package R1;

import android.graphics.Insets;
import android.view.WindowInsetsAnimation;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;

/* renamed from: R1.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0762i0 {
    public static /* synthetic */ WindowInsetsAnimation.Bounds a(Insets insets, Insets insets2) {
        return new WindowInsetsAnimation.Bounds(insets, insets2);
    }

    public static /* synthetic */ WindowInsetsAnimation b(int i10, Interpolator interpolator, long j10) {
        return new WindowInsetsAnimation(i10, interpolator, j10);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo c(int i10) {
        return new AccessibilityNodeInfo.CollectionInfo(i10, 1, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo d(int i10, boolean z5) {
        return new AccessibilityNodeInfo.CollectionItemInfo(i10, 1, 0, 1, z5);
    }

    public static /* synthetic */ void e() {
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionInfo f(int i10) {
        return new AccessibilityNodeInfo.CollectionInfo(1, i10, false);
    }

    public static /* synthetic */ AccessibilityNodeInfo.CollectionItemInfo g(int i10, boolean z5) {
        return new AccessibilityNodeInfo.CollectionItemInfo(0, 1, i10, 1, z5);
    }
}
