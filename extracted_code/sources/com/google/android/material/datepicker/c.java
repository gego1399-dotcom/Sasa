package com.google.android.material.datepicker;

import Rd.A0;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public final class c {
    public static c a(Context context, int i10) {
        A0.g("Cannot create a CalendarItemStyle with a styleResId of 0", i10 != 0);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(i10, AbstractC5339a.f58507p);
        Rect rect = new Rect(obtainStyledAttributes.getDimensionPixelOffset(0, 0), obtainStyledAttributes.getDimensionPixelOffset(2, 0), obtainStyledAttributes.getDimensionPixelOffset(1, 0), obtainStyledAttributes.getDimensionPixelOffset(3, 0));
        kotlin.jvm.internal.j.G(context, obtainStyledAttributes, 4);
        kotlin.jvm.internal.j.G(context, obtainStyledAttributes, 9);
        kotlin.jvm.internal.j.G(context, obtainStyledAttributes, 7);
        obtainStyledAttributes.getDimensionPixelSize(8, 0);
        Tc.j.a(context, obtainStyledAttributes.getResourceId(5, 0), obtainStyledAttributes.getResourceId(6, 0), new Tc.a(0)).a();
        obtainStyledAttributes.recycle();
        c cVar = new c();
        A0.j(rect.left);
        A0.j(rect.top);
        A0.j(rect.right);
        A0.j(rect.bottom);
        return cVar;
    }
}
