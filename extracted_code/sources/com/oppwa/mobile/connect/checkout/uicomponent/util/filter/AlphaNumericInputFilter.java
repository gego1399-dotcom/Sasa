package com.oppwa.mobile.connect.checkout.uicomponent.util.filter;

import android.text.InputFilter;
import android.text.Spanned;

/* loaded from: classes4.dex */
public class AlphaNumericInputFilter implements InputFilter {

    /* renamed from: a, reason: collision with root package name */
    private final boolean f39419a;

    public AlphaNumericInputFilter(boolean z5) {
        this.f39419a = z5;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i10, int i11, Spanned spanned, int i12, int i13) {
        while (i10 < i11) {
            char charAt = charSequence.charAt(i10);
            if (!this.f39419a && charAt == ' ') {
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
