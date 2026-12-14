package com.oppwa.mobile.connect.checkout.dialog;

import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
abstract class AbstractC2706p implements TextWatcher {

    /* renamed from: a, reason: collision with root package name */
    boolean f39210a = false;

    /* renamed from: b, reason: collision with root package name */
    private final InputFilter[] f39211b = new InputFilter[0];

    /* renamed from: c, reason: collision with root package name */
    private int f39212c;

    public abstract void a(Editable editable);

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        if (this.f39210a) {
            this.f39210a = false;
            this.f39212c = editable.length();
        } else if (editable.length() - this.f39212c == -1) {
            this.f39212c = editable.length();
            a(editable);
        } else {
            this.f39212c = editable.length();
            InputFilter[] filters = editable.getFilters();
            editable.setFilters(this.f39211b);
            b(editable).setFilters(filters);
        }
    }

    public abstract Editable b(Editable editable);

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}
