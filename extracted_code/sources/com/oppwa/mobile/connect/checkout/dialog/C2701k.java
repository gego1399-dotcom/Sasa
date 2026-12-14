package com.oppwa.mobile.connect.checkout.dialog;

import android.text.Editable;
import java.util.Calendar;

/* renamed from: com.oppwa.mobile.connect.checkout.dialog.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
class C2701k extends AbstractC2706p {

    /* renamed from: d, reason: collision with root package name */
    private final String f39192d;

    /* renamed from: e, reason: collision with root package name */
    private String f39193e = "";

    /* renamed from: f, reason: collision with root package name */
    private String f39194f = "";

    /* renamed from: g, reason: collision with root package name */
    private final int f39195g;

    public C2701k(Character ch2, int i10) {
        this.f39192d = String.valueOf(ch2);
        this.f39195g = i10;
    }

    private void c(Editable editable) {
        int length = editable.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (editable.charAt(i10) == this.f39192d.charAt(0)) {
                this.f39210a = true;
                editable.replace(i10, i10 + 1, "");
                return;
            }
        }
    }

    public String a() {
        return this.f39193e;
    }

    public String b() {
        return this.f39194f;
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.AbstractC2706p
    public void a(Editable editable) {
        b(editable.toString());
    }

    @Override // com.oppwa.mobile.connect.checkout.dialog.AbstractC2706p
    public Editable b(Editable editable) {
        c(editable);
        if (editable.length() < this.f39195g) {
            return editable;
        }
        int length = editable.length();
        int i10 = this.f39195g;
        if (length == i10) {
            this.f39210a = true;
            editable.append((CharSequence) this.f39192d);
        } else {
            this.f39210a = true;
            editable.insert(i10, this.f39192d);
        }
        b(editable.toString());
        return editable;
    }

    private String a(String str) {
        if (str.length() != 2) {
            return str;
        }
        return (Calendar.getInstance().get(1) / 100) + str;
    }

    private void b(String str) {
        if (str.contains(this.f39192d)) {
            String[] split = str.split(this.f39192d);
            if (split.length > 0) {
                this.f39193e = split[0];
            }
            if (split.length > 1) {
                this.f39194f = a(split[1]);
            }
        }
    }
}
