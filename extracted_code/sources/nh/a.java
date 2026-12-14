package Nh;

import Vb.c;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import io.flutter.plugin.platform.l;
import mi.C4315u0;

/* loaded from: classes4.dex */
public final class a implements ViewTreeObserver.OnGlobalFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10839a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View.OnFocusChangeListener f10840b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f10841c;

    public a(View.OnFocusChangeListener onFocusChangeListener, b bVar) {
        this.f10840b = onFocusChangeListener;
        this.f10841c = bVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        switch (this.f10839a) {
            case 0:
                b bVar = (b) this.f10841c;
                this.f10840b.onFocusChange(bVar, c.V(bVar, new C4315u0(5)));
                break;
            default:
                l lVar = (l) this.f10841c;
                this.f10840b.onFocusChange(lVar, c.V(lVar, new C4315u0(5)));
                break;
        }
    }

    public a(l lVar, View.OnFocusChangeListener onFocusChangeListener) {
        this.f10841c = lVar;
        this.f10840b = onFocusChangeListener;
    }
}
