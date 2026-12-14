package Wc;

import android.view.MotionEvent;
import android.view.View;
import com.shakebugs.shake.internal.k9;

/* loaded from: classes3.dex */
public final /* synthetic */ class h implements View.OnTouchListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17876a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17877b;

    public /* synthetic */ h(int i10, Object obj) {
        this.f17876a = i10;
        this.f17877b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean a2;
        switch (this.f17876a) {
            case 0:
                j jVar = (j) this.f17877b;
                if (motionEvent.getAction() == 1) {
                    long currentTimeMillis = System.currentTimeMillis() - jVar.f17887o;
                    if (currentTimeMillis < 0 || currentTimeMillis > 300) {
                        jVar.m = false;
                    }
                    jVar.t();
                    jVar.m = true;
                    jVar.f17887o = System.currentTimeMillis();
                }
                return false;
            default:
                a2 = k9.a((k9) this.f17877b, view, motionEvent);
                return a2;
        }
    }
}
