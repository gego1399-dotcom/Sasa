package Wc;

import android.view.View;
import com.shakebugs.shake.internal.f3;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements View.OnFocusChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f17859b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f17858a = i10;
        this.f17859b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z5) {
        switch (this.f17858a) {
            case 0:
                d dVar = (d) this.f17859b;
                dVar.s(dVar.t());
                break;
            case 1:
                j jVar = (j) this.f17859b;
                jVar.f17886l = z5;
                jVar.p();
                if (!z5) {
                    jVar.s(false);
                    jVar.m = false;
                    break;
                }
                break;
            default:
                f3.a((f3) this.f17859b, view, z5);
                break;
        }
    }
}
