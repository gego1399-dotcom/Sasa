package androidx.appcompat.widget;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class W extends H1.b {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f20458h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f20459i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ WeakReference f20460j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C1217a0 f20461k;

    public W(C1217a0 c1217a0, int i10, int i11, WeakReference weakReference) {
        this.f20461k = c1217a0;
        this.f20458h = i10;
        this.f20459i = i11;
        this.f20460j = weakReference;
    }

    @Override // H1.b
    public final void k(int i10) {
    }

    @Override // H1.b
    public final void l(Typeface typeface) {
        int i10;
        if (Build.VERSION.SDK_INT >= 28 && (i10 = this.f20458h) != -1) {
            typeface = Z.a(typeface, i10, (this.f20459i & 2) != 0);
        }
        C1217a0 c1217a0 = this.f20461k;
        if (c1217a0.m) {
            c1217a0.f20489l = typeface;
            TextView textView = (TextView) this.f20460j.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new Dc.a(textView, typeface, c1217a0.f20487j));
                } else {
                    textView.setTypeface(typeface, c1217a0.f20487j);
                }
            }
        }
    }
}
