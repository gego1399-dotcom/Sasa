package androidx.appcompat.widget;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;
import o2.C4479d;

/* loaded from: classes3.dex */
public final class O0 extends J0 implements K0 {

    /* renamed from: D, reason: collision with root package name */
    public static final Method f20422D;

    /* renamed from: C, reason: collision with root package name */
    public C4479d f20423C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                f20422D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
        }
    }

    @Override // androidx.appcompat.widget.K0
    public final void m(q.k kVar, MenuItem menuItem) {
        C4479d c4479d = this.f20423C;
        if (c4479d != null) {
            c4479d.m(kVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.K0
    public final void p(q.k kVar, q.m mVar) {
        C4479d c4479d = this.f20423C;
        if (c4479d != null) {
            c4479d.p(kVar, mVar);
        }
    }

    @Override // androidx.appcompat.widget.J0
    public final C1262x0 q(Context context, boolean z5) {
        N0 n02 = new N0(context, z5);
        n02.setHoverListener(this);
        return n02;
    }
}
