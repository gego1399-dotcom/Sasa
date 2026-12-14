package p;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import q.z;

/* renamed from: p.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4548f extends ActionMode {

    /* renamed from: a, reason: collision with root package name */
    public final Context f53732a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC4544b f53733b;

    public C4548f(Context context, AbstractC4544b abstractC4544b) {
        this.f53732a = context;
        this.f53733b = abstractC4544b;
    }

    @Override // android.view.ActionMode
    public final void finish() {
        this.f53733b.c();
    }

    @Override // android.view.ActionMode
    public final View getCustomView() {
        return this.f53733b.d();
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return new z(this.f53732a, this.f53733b.e());
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return this.f53733b.f();
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        return this.f53733b.g();
    }

    @Override // android.view.ActionMode
    public final Object getTag() {
        return this.f53733b.f53718a;
    }

    @Override // android.view.ActionMode
    public final CharSequence getTitle() {
        return this.f53733b.h();
    }

    @Override // android.view.ActionMode
    public final boolean getTitleOptionalHint() {
        return this.f53733b.f53719b;
    }

    @Override // android.view.ActionMode
    public final void invalidate() {
        this.f53733b.i();
    }

    @Override // android.view.ActionMode
    public final boolean isTitleOptional() {
        return this.f53733b.j();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
        this.f53733b.k(view);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
        this.f53733b.m(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTag(Object obj) {
        this.f53733b.f53718a = obj;
    }

    @Override // android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        this.f53733b.o(charSequence);
    }

    @Override // android.view.ActionMode
    public final void setTitleOptionalHint(boolean z5) {
        this.f53733b.p(z5);
    }

    @Override // android.view.ActionMode
    public final void setSubtitle(int i10) {
        this.f53733b.l(i10);
    }

    @Override // android.view.ActionMode
    public final void setTitle(int i10) {
        this.f53733b.n(i10);
    }
}
