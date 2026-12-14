package com.shakebugs.shake.internal;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w3 {

    /* renamed from: a, reason: collision with root package name */
    private final int f41370a;

    /* renamed from: b, reason: collision with root package name */
    private final String f41371b;

    /* renamed from: c, reason: collision with root package name */
    private final Drawable f41372c;

    public w3(int i10, String text, Drawable drawable) {
        Intrinsics.d(text, "text");
        this.f41370a = i10;
        this.f41371b = text;
        this.f41372c = drawable;
    }

    public final Drawable a() {
        return this.f41372c;
    }

    public final int b() {
        return this.f41370a;
    }

    public final String c() {
        return this.f41371b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3)) {
            return false;
        }
        w3 w3Var = (w3) obj;
        return this.f41370a == w3Var.f41370a && Intrinsics.areEqual(this.f41371b, w3Var.f41371b) && Intrinsics.areEqual(this.f41372c, w3Var.f41372c);
    }

    public int hashCode() {
        int e10 = Rh.C.e(Integer.hashCode(this.f41370a) * 31, 31, this.f41371b);
        Drawable drawable = this.f41372c;
        return e10 + (drawable == null ? 0 : drawable.hashCode());
    }

    public String toString() {
        return "ListDialogItem(id=" + this.f41370a + ", text=" + this.f41371b + ", icon=" + this.f41372c + ')';
    }
}
