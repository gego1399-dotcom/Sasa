package Wc;

import android.text.Editable;

/* loaded from: classes3.dex */
public final class k extends Nc.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f17891a;

    public k(m mVar) {
        this.f17891a = mVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f17891a.b().a();
    }

    @Override // Nc.i, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        this.f17891a.b().b();
    }
}
