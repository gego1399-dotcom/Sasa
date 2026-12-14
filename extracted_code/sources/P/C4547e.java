package p;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C1240m;
import com.google.android.recaptcha.internal.I7;
import java.lang.ref.WeakReference;

/* renamed from: p.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4547e extends AbstractC4544b implements q.i {

    /* renamed from: c, reason: collision with root package name */
    public Context f53726c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContextView f53727d;

    /* renamed from: e, reason: collision with root package name */
    public I7 f53728e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f53729f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f53730g;

    /* renamed from: h, reason: collision with root package name */
    public q.k f53731h;

    @Override // q.i
    public final boolean a(q.k kVar, MenuItem menuItem) {
        return ((InterfaceC4543a) this.f53728e.f31782a).f(this, menuItem);
    }

    @Override // q.i
    public final void b(q.k kVar) {
        i();
        C1240m c1240m = this.f53727d.f20266d;
        if (c1240m != null) {
            c1240m.l();
        }
    }

    @Override // p.AbstractC4544b
    public final void c() {
        if (this.f53730g) {
            return;
        }
        this.f53730g = true;
        this.f53728e.l(this);
    }

    @Override // p.AbstractC4544b
    public final View d() {
        WeakReference weakReference = this.f53729f;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // p.AbstractC4544b
    public final q.k e() {
        return this.f53731h;
    }

    @Override // p.AbstractC4544b
    public final MenuInflater f() {
        return new C4551i(this.f53727d.getContext());
    }

    @Override // p.AbstractC4544b
    public final CharSequence g() {
        return this.f53727d.getSubtitle();
    }

    @Override // p.AbstractC4544b
    public final CharSequence h() {
        return this.f53727d.getTitle();
    }

    @Override // p.AbstractC4544b
    public final void i() {
        this.f53728e.k(this, this.f53731h);
    }

    @Override // p.AbstractC4544b
    public final boolean j() {
        return this.f53727d.f20279s;
    }

    @Override // p.AbstractC4544b
    public final void k(View view) {
        this.f53727d.setCustomView(view);
        this.f53729f = view != null ? new WeakReference(view) : null;
    }

    @Override // p.AbstractC4544b
    public final void l(int i10) {
        m(this.f53726c.getString(i10));
    }

    @Override // p.AbstractC4544b
    public final void m(CharSequence charSequence) {
        this.f53727d.setSubtitle(charSequence);
    }

    @Override // p.AbstractC4544b
    public final void n(int i10) {
        o(this.f53726c.getString(i10));
    }

    @Override // p.AbstractC4544b
    public final void o(CharSequence charSequence) {
        this.f53727d.setTitle(charSequence);
    }

    @Override // p.AbstractC4544b
    public final void p(boolean z5) {
        this.f53719b = z5;
        this.f53727d.setTitleOptional(z5);
    }
}
