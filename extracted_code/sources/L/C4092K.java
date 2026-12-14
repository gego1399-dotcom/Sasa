package l;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C1240m;
import com.google.android.recaptcha.internal.I7;
import java.lang.ref.WeakReference;
import p.AbstractC4544b;
import p.C4551i;
import p.InterfaceC4543a;

/* renamed from: l.K, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4092K extends AbstractC4544b implements q.i {

    /* renamed from: c, reason: collision with root package name */
    public final Context f51033c;

    /* renamed from: d, reason: collision with root package name */
    public final q.k f51034d;

    /* renamed from: e, reason: collision with root package name */
    public I7 f51035e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f51036f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C4093L f51037g;

    public C4092K(C4093L c4093l, Context context, I7 i72) {
        this.f51037g = c4093l;
        this.f51033c = context;
        this.f51035e = i72;
        q.k kVar = new q.k(context);
        kVar.f54153l = 1;
        this.f51034d = kVar;
        kVar.f54146e = this;
    }

    @Override // q.i
    public final boolean a(q.k kVar, MenuItem menuItem) {
        I7 i72 = this.f51035e;
        if (i72 != null) {
            return ((InterfaceC4543a) i72.f31782a).f(this, menuItem);
        }
        return false;
    }

    @Override // q.i
    public final void b(q.k kVar) {
        if (this.f51035e == null) {
            return;
        }
        i();
        C1240m c1240m = this.f51037g.f51045f.f20266d;
        if (c1240m != null) {
            c1240m.l();
        }
    }

    @Override // p.AbstractC4544b
    public final void c() {
        C4093L c4093l = this.f51037g;
        if (c4093l.f51048i != this) {
            return;
        }
        boolean z5 = c4093l.f51053p;
        boolean z6 = c4093l.f51054q;
        if (z5 || z6) {
            c4093l.f51049j = this;
            c4093l.f51050k = this.f51035e;
        } else {
            this.f51035e.l(this);
        }
        this.f51035e = null;
        c4093l.x(false);
        ActionBarContextView actionBarContextView = c4093l.f51045f;
        if (actionBarContextView.f20273k == null) {
            actionBarContextView.e();
        }
        c4093l.f51042c.setHideOnContentScrollEnabled(c4093l.f51058v);
        c4093l.f51048i = null;
    }

    @Override // p.AbstractC4544b
    public final View d() {
        WeakReference weakReference = this.f51036f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p.AbstractC4544b
    public final q.k e() {
        return this.f51034d;
    }

    @Override // p.AbstractC4544b
    public final MenuInflater f() {
        return new C4551i(this.f51033c);
    }

    @Override // p.AbstractC4544b
    public final CharSequence g() {
        return this.f51037g.f51045f.getSubtitle();
    }

    @Override // p.AbstractC4544b
    public final CharSequence h() {
        return this.f51037g.f51045f.getTitle();
    }

    @Override // p.AbstractC4544b
    public final void i() {
        if (this.f51037g.f51048i != this) {
            return;
        }
        q.k kVar = this.f51034d;
        kVar.w();
        try {
            this.f51035e.k(this, kVar);
        } finally {
            kVar.v();
        }
    }

    @Override // p.AbstractC4544b
    public final boolean j() {
        return this.f51037g.f51045f.f20279s;
    }

    @Override // p.AbstractC4544b
    public final void k(View view) {
        this.f51037g.f51045f.setCustomView(view);
        this.f51036f = new WeakReference(view);
    }

    @Override // p.AbstractC4544b
    public final void l(int i10) {
        m(this.f51037g.f51040a.getResources().getString(i10));
    }

    @Override // p.AbstractC4544b
    public final void m(CharSequence charSequence) {
        this.f51037g.f51045f.setSubtitle(charSequence);
    }

    @Override // p.AbstractC4544b
    public final void n(int i10) {
        o(this.f51037g.f51040a.getResources().getString(i10));
    }

    @Override // p.AbstractC4544b
    public final void o(CharSequence charSequence) {
        this.f51037g.f51045f.setTitle(charSequence);
    }

    @Override // p.AbstractC4544b
    public final void p(boolean z5) {
        this.f53719b = z5;
        this.f51037g.f51045f.setTitleOptional(z5);
    }
}
