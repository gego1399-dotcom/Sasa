package Wh;

import C3.c;
import Rh.C;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.N;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public N f18026a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18027b;

    /* renamed from: c, reason: collision with root package name */
    public final c f18028c;

    public a(int i10, N n, c cVar) {
        this.f18026a = n;
        this.f18027b = i10;
        this.f18028c = cVar;
        cVar.f2418a = this;
    }

    public final int a() {
        if (Build.VERSION.SDK_INT < 35) {
            return 2;
        }
        N n = this.f18026a;
        int i10 = this.f18027b;
        View findViewById = n.findViewById(i10);
        if (findViewById != null) {
            return findViewById.getContentSensitivity();
        }
        throw new IllegalArgumentException(C.j(i10, "FlutterView with ID ", "not found"));
    }

    public final void b(int i10) {
        if (Build.VERSION.SDK_INT < 35) {
            throw new IllegalStateException("isSupported() should be called before attempting to set content sensitivity as it is not supported on this device.");
        }
        N n = this.f18026a;
        int i11 = this.f18027b;
        View findViewById = n.findViewById(i11);
        if (findViewById == null) {
            throw new IllegalArgumentException(C.j(i11, "FlutterView with ID ", "not found"));
        }
        if (findViewById.getContentSensitivity() == i10) {
            return;
        }
        findViewById.setContentSensitivity(i10);
        findViewById.invalidate();
    }
}
