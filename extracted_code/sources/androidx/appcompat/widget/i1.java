package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import q.C4615a;

/* loaded from: classes3.dex */
public final class i1 implements View.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public final C4615a f20519a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k1 f20520b;

    public i1(k1 k1Var) {
        this.f20520b = k1Var;
        Context context = k1Var.f20532a.getContext();
        CharSequence charSequence = k1Var.f20539h;
        C4615a c4615a = new C4615a();
        c4615a.f54090e = 4096;
        c4615a.f54092g = 4096;
        c4615a.f54097l = null;
        c4615a.m = null;
        c4615a.n = false;
        c4615a.f54098o = false;
        c4615a.f54099p = 16;
        c4615a.f54094i = context;
        c4615a.f54086a = charSequence;
        this.f20519a = c4615a;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        k1 k1Var = this.f20520b;
        Window.Callback callback = k1Var.f20542k;
        if (callback == null || !k1Var.f20543l) {
            return;
        }
        callback.onMenuItemSelected(0, this.f20519a);
    }
}
