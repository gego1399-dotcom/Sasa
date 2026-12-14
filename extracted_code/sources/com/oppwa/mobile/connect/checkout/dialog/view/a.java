package com.oppwa.mobile.connect.checkout.dialog.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;

/* loaded from: classes4.dex */
class a {
    public static Typeface a(Context context, AttributeSet attributeSet, int[] iArr, int i10) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        Typeface b7 = b.b(context, obtainStyledAttributes.getString(i10));
        obtainStyledAttributes.recycle();
        return b7;
    }
}
