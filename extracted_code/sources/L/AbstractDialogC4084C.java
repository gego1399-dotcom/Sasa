package l;

import android.R;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import p.AbstractC4544b;
import p.InterfaceC4543a;

/* renamed from: l.C, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractDialogC4084C extends e.p implements InterfaceC4105l {

    /* renamed from: e, reason: collision with root package name */
    public LayoutInflaterFactory2C4082A f51007e;

    /* renamed from: f, reason: collision with root package name */
    public final C4083B f51008f;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r2v2, types: [l.B] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractDialogC4084C(android.view.ContextThemeWrapper r5, int r6) {
        /*
            r4 = this;
            r0 = 1
            r1 = 2130969022(0x7f0401be, float:1.7546714E38)
            if (r6 != 0) goto L15
            android.util.TypedValue r2 = new android.util.TypedValue
            r2.<init>()
            android.content.res.Resources$Theme r3 = r5.getTheme()
            r3.resolveAttribute(r1, r2, r0)
            int r2 = r2.resourceId
            goto L16
        L15:
            r2 = r6
        L16:
            r4.<init>(r5, r2)
            l.B r2 = new l.B
            r2.<init>()
            r4.f51008f = r2
            l.p r2 = r4.c()
            if (r6 != 0) goto L34
            android.util.TypedValue r6 = new android.util.TypedValue
            r6.<init>()
            android.content.res.Resources$Theme r5 = r5.getTheme()
            r5.resolveAttribute(r1, r6, r0)
            int r6 = r6.resourceId
        L34:
            r5 = r2
            l.A r5 = (l.LayoutInflaterFactory2C4082A) r5
            r5.f50984T = r6
            r2.e()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l.AbstractDialogC4084C.<init>(android.view.ContextThemeWrapper, int):void");
    }

    @Override // e.p, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) c();
        layoutInflaterFactory2C4082A.w();
        ((ViewGroup) layoutInflaterFactory2C4082A.f50960A.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C4082A.m.a(layoutInflaterFactory2C4082A.f50994l.getCallback());
    }

    public final AbstractC4109p c() {
        if (this.f51007e == null) {
            ExecutorC4108o executorC4108o = AbstractC4109p.f51118a;
            this.f51007e = new LayoutInflaterFactory2C4082A(getContext(), getWindow(), this, this);
        }
        return this.f51007e;
    }

    public final boolean d(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        c().f();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return za.i.t(this.f51008f, getWindow().getDecorView(), this, keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i10) {
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) c();
        layoutInflaterFactory2C4082A.w();
        return layoutInflaterFactory2C4082A.f50994l.findViewById(i10);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        c().c();
    }

    @Override // e.p, android.app.Dialog
    public void onCreate(Bundle bundle) {
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) c();
        LayoutInflater from = LayoutInflater.from(layoutInflaterFactory2C4082A.f50993k);
        if (from.getFactory() == null) {
            from.setFactory2(layoutInflaterFactory2C4082A);
        } else {
            from.getFactory2();
        }
        super.onCreate(bundle);
        c().e();
    }

    @Override // e.p, android.app.Dialog
    public final void onStop() {
        super.onStop();
        LayoutInflaterFactory2C4082A layoutInflaterFactory2C4082A = (LayoutInflaterFactory2C4082A) c();
        layoutInflaterFactory2C4082A.A();
        AbstractC4094a abstractC4094a = layoutInflaterFactory2C4082A.f50995o;
        if (abstractC4094a != null) {
            abstractC4094a.s(false);
        }
    }

    @Override // l.InterfaceC4105l
    public final void onSupportActionModeFinished(AbstractC4544b abstractC4544b) {
    }

    @Override // l.InterfaceC4105l
    public final void onSupportActionModeStarted(AbstractC4544b abstractC4544b) {
    }

    @Override // l.InterfaceC4105l
    public final AbstractC4544b onWindowStartingSupportActionMode(InterfaceC4543a interfaceC4543a) {
        return null;
    }

    @Override // e.p, android.app.Dialog
    public void setContentView(int i10) {
        b();
        c().i(i10);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        c().l(charSequence);
    }

    @Override // e.p, android.app.Dialog
    public void setContentView(View view) {
        b();
        c().j(view);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i10) {
        super.setTitle(i10);
        c().l(getContext().getString(i10));
    }

    @Override // e.p, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b();
        c().k(view, layoutParams);
    }
}
