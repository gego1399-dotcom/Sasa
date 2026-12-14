package androidx.appcompat.widget;

import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.widget.ListAdapter;
import androidx.appcompat.app.AlertController$RecycleListView;
import l.C4097d;
import l.C4100g;
import l.DialogInterfaceC4101h;

/* loaded from: classes3.dex */
public final class M implements T, DialogInterface.OnClickListener {

    /* renamed from: a, reason: collision with root package name */
    public DialogInterfaceC4101h f20413a;

    /* renamed from: b, reason: collision with root package name */
    public N f20414b;

    /* renamed from: c, reason: collision with root package name */
    public CharSequence f20415c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f20416d;

    public M(AppCompatSpinner appCompatSpinner) {
        this.f20416d = appCompatSpinner;
    }

    @Override // androidx.appcompat.widget.T
    public final boolean a() {
        DialogInterfaceC4101h dialogInterfaceC4101h = this.f20413a;
        if (dialogInterfaceC4101h != null) {
            return dialogInterfaceC4101h.isShowing();
        }
        return false;
    }

    @Override // androidx.appcompat.widget.T
    public final int c() {
        return 0;
    }

    @Override // androidx.appcompat.widget.T
    public final void d(int i10) {
        Log.e("AppCompatSpinner", "Cannot set horizontal offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.T
    public final void dismiss() {
        DialogInterfaceC4101h dialogInterfaceC4101h = this.f20413a;
        if (dialogInterfaceC4101h != null) {
            dialogInterfaceC4101h.dismiss();
            this.f20413a = null;
        }
    }

    @Override // androidx.appcompat.widget.T
    public final CharSequence e() {
        return this.f20415c;
    }

    @Override // androidx.appcompat.widget.T
    public final Drawable f() {
        return null;
    }

    @Override // androidx.appcompat.widget.T
    public final void g(CharSequence charSequence) {
        this.f20415c = charSequence;
    }

    @Override // androidx.appcompat.widget.T
    public final void h(int i10) {
        Log.e("AppCompatSpinner", "Cannot set vertical offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.T
    public final void i(int i10) {
        Log.e("AppCompatSpinner", "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
    }

    @Override // androidx.appcompat.widget.T
    public final void j(int i10, int i11) {
        if (this.f20414b == null) {
            return;
        }
        AppCompatSpinner appCompatSpinner = this.f20416d;
        C4100g c4100g = new C4100g(appCompatSpinner.getPopupContext());
        CharSequence charSequence = this.f20415c;
        if (charSequence != null) {
            c4100g.setTitle(charSequence);
        }
        N n = this.f20414b;
        int selectedItemPosition = appCompatSpinner.getSelectedItemPosition();
        C4097d c4097d = c4100g.f51108a;
        c4097d.m = n;
        c4097d.n = this;
        c4097d.f51078q = selectedItemPosition;
        c4097d.f51077p = true;
        DialogInterfaceC4101h create = c4100g.create();
        this.f20413a = create;
        AlertController$RecycleListView alertController$RecycleListView = create.f51110g.f51090f;
        alertController$RecycleListView.setTextDirection(i10);
        alertController$RecycleListView.setTextAlignment(i11);
        this.f20413a.show();
    }

    @Override // androidx.appcompat.widget.T
    public final int k() {
        return 0;
    }

    @Override // androidx.appcompat.widget.T
    public final void l(ListAdapter listAdapter) {
        this.f20414b = (N) listAdapter;
    }

    @Override // androidx.appcompat.widget.T
    public final void o(Drawable drawable) {
        Log.e("AppCompatSpinner", "Cannot set popup background for MODE_DIALOG, ignoring");
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i10) {
        AppCompatSpinner appCompatSpinner = this.f20416d;
        appCompatSpinner.setSelection(i10);
        if (appCompatSpinner.getOnItemClickListener() != null) {
            appCompatSpinner.performItemClick(null, i10, this.f20414b.getItemId(i10));
        }
        dismiss();
    }
}
