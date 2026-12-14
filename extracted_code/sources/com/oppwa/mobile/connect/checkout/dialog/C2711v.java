package com.oppwa.mobile.connect.checkout.dialog;

import android.text.Editable;
import com.oppwa.mobile.connect.utils.StringUtils;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.v, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2711v extends AbstractC2706p {

    /* renamed from: d, reason: collision with root package name */
    private final String f39254d;

    /* renamed from: e, reason: collision with root package name */
    private final String f39255e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f39256f = false;

    public C2711v(Character ch2, String str) {
        this.f39254d = String.valueOf(ch2);
        if (str != null) {
            this.f39255e = str;
        } else {
            this.f39255e = "#### #### #### #### ###";
        }
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.AbstractC2706p
    public void a(Editable editable) {
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.AbstractC2706p
    public Editable b(Editable editable) {
        if (this.f39256f && StringUtils.stringHasNonstandardDigits(editable)) {
            return editable;
        }
        int i10 = 0;
        while (i10 < editable.length()) {
            if (editable.charAt(i10) == this.f39254d.charAt(0)) {
                this.f39210a = true;
                editable.replace(i10, i10 + 1, "");
            }
            if (i10 < this.f39255e.length() && this.f39255e.charAt(i10) == this.f39254d.charAt(0)) {
                this.f39210a = true;
                editable.insert(i10, this.f39254d);
                i10++;
            }
            i10++;
        }
        return editable;
    }

    public String a() {
        return this.f39254d;
    }

    public void a(boolean z5) {
        this.f39256f = z5;
    }

    public String a(String str) {
        return str.replace(this.f39254d, "");
    }
}
