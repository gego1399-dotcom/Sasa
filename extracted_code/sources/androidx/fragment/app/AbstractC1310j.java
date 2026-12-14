package androidx.fragment.app;

import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.fragment.app.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1310j {

    /* renamed from: a, reason: collision with root package name */
    public final H0 f21510a;

    public AbstractC1310j(H0 operation) {
        Intrinsics.d(operation, "operation");
        this.f21510a = operation;
    }

    public final H0 a() {
        return this.f21510a;
    }

    public final boolean b() {
        int i10;
        H0 h02 = this.f21510a;
        View view = h02.f21437c.mView;
        if (view != null) {
            i10 = 4;
            if (view.getAlpha() != BitmapDescriptorFactory.HUE_RED || view.getVisibility() != 0) {
                int visibility = view.getVisibility();
                if (visibility == 0) {
                    i10 = 2;
                } else if (visibility != 4) {
                    if (visibility != 8) {
                        throw new IllegalArgumentException(j0.f.f(visibility, "Unknown visibility "));
                    }
                    i10 = 3;
                }
            }
        } else {
            i10 = 0;
        }
        int i11 = h02.f21435a;
        if (i10 != i11) {
            return (i10 == 2 || i11 == 2) ? false : true;
        }
        return true;
    }
}
