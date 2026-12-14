package k5;

import a.AbstractC1046a;
import android.view.ViewTreeObserver;
import dl.C3056n;
import kotlin.Result;

/* loaded from: classes3.dex */
public final class h implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: a, reason: collision with root package name */
    public boolean f50534a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f50535b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ViewTreeObserver f50536c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C3056n f50537d;

    public h(e eVar, ViewTreeObserver viewTreeObserver, C3056n c3056n) {
        this.f50535b = eVar;
        this.f50536c = viewTreeObserver;
        this.f50537d = c3056n;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        e eVar = this.f50535b;
        f H4 = AbstractC1046a.H(eVar);
        if (H4 != null) {
            ViewTreeObserver viewTreeObserver = this.f50536c;
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            } else {
                eVar.f50530a.getViewTreeObserver().removeOnPreDrawListener(this);
            }
            if (!this.f50534a) {
                this.f50534a = true;
                this.f50537d.resumeWith(Result.m66constructorimpl(H4));
            }
        }
        return true;
    }
}
