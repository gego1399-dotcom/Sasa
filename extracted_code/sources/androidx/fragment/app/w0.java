package androidx.fragment.app;

import android.graphics.Rect;
import android.transition.Transition;

/* loaded from: classes3.dex */
public final class w0 extends Transition.EpicenterCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21638a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Rect f21639b;

    public /* synthetic */ w0(int i10, Rect rect) {
        this.f21638a = i10;
        this.f21639b = rect;
    }

    @Override // android.transition.Transition.EpicenterCallback
    public final Rect onGetEpicenter(Transition transition) {
        switch (this.f21638a) {
            case 0:
                return this.f21639b;
            default:
                Rect rect = this.f21639b;
                if (rect == null || rect.isEmpty()) {
                    return null;
                }
                return rect;
        }
    }
}
