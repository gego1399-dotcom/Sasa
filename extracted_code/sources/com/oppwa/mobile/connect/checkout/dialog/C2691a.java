package com.oppwa.mobile.connect.checkout.dialog;

import android.text.InputFilter;
import android.text.Spanned;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2691a implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f39073a;

    public C2691a(boolean z5) {
        this.f39073a = z5;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        while (i10 < i11) {
            char charAt = charSequence.charAt(i10);
            if (!this.f39073a && charAt == ' ') {
                return "";
            }
            if (charAt != ' ' && !Character.isLetterOrDigit(charAt)) {
                return "";
            }
            i10++;
        }
        return null;
    }
}
