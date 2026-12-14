package Dc;

import R1.AbstractC0752d0;
import R1.H0;
import R1.m0;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.util.Iterator;
import java.util.List;
import zc.AbstractC5415a;

/* loaded from: classes3.dex */
public final class n extends AbstractC0752d0 {

    /* renamed from: c, reason: collision with root package name */
    public final View f3527c;

    /* renamed from: d, reason: collision with root package name */
    public int f3528d;

    /* renamed from: e, reason: collision with root package name */
    public int f3529e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f3530f;

    public n(View view) {
        super(0);
        this.f3530f = new int[2];
        this.f3527c = view;
    }

    @Override // R1.AbstractC0752d0
    public final void d(m0 m0Var) {
        this.f3527c.setTranslationY(BitmapDescriptorFactory.HUE_RED);
    }

    @Override // R1.AbstractC0752d0
    public final void e(m0 m0Var) {
        View view = this.f3527c;
        int[] iArr = this.f3530f;
        view.getLocationOnScreen(iArr);
        this.f3528d = iArr[1];
    }

    @Override // R1.AbstractC0752d0
    public final H0 f(H0 h02, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((m0) it.next()).f13183a.d() & 8) != 0) {
                this.f3527c.setTranslationY(AbstractC5415a.c(r0.f13183a.c(), this.f3529e, 0));
                break;
            }
        }
        return h02;
    }

    @Override // R1.AbstractC0752d0
    public final io.sentry.internal.debugmeta.b g(m0 m0Var, io.sentry.internal.debugmeta.b bVar) {
        View view = this.f3527c;
        int[] iArr = this.f3530f;
        view.getLocationOnScreen(iArr);
        int i10 = this.f3528d - iArr[1];
        this.f3529e = i10;
        view.setTranslationY(i10);
        return bVar;
    }
}
