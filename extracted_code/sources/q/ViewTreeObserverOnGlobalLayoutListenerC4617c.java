package q;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.widget.O0;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: q.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC4617c implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54100a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f54101b;

    public /* synthetic */ ViewTreeObserverOnGlobalLayoutListenerC4617c(s sVar, int i10) {
        this.f54100a = i10;
        this.f54101b = sVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        switch (this.f54100a) {
            case 0:
                e eVar = (e) this.f54101b;
                ArrayList arrayList = eVar.f54111h;
                if (eVar.a() && arrayList.size() > 0 && !((d) arrayList.get(0)).f54102a.f20396y) {
                    View view = eVar.f54116o;
                    if (view != null && view.isShown()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ((d) it.next()).f54102a.b();
                        }
                        break;
                    } else {
                        eVar.dismiss();
                        break;
                    }
                }
                break;
            default:
                ViewOnKeyListenerC4613B viewOnKeyListenerC4613B = (ViewOnKeyListenerC4613B) this.f54101b;
                O0 o02 = viewOnKeyListenerC4613B.f54073h;
                if (viewOnKeyListenerC4613B.a() && !o02.f20396y) {
                    View view2 = viewOnKeyListenerC4613B.m;
                    if (view2 != null && view2.isShown()) {
                        o02.b();
                        break;
                    } else {
                        viewOnKeyListenerC4613B.dismiss();
                        break;
                    }
                }
                break;
        }
    }
}
