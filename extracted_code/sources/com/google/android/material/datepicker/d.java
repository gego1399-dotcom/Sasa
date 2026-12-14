package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.talabat.R;
import yc.AbstractC5339a;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final c f31273a;

    /* renamed from: b, reason: collision with root package name */
    public final c f31274b;

    public d(Context context) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(kc.d.K(context, R.attr.materialCalendarStyle, k.class.getCanonicalName()).data, AbstractC5339a.f58506o);
        c.a(context, obtainStyledAttributes.getResourceId(4, 0));
        c.a(context, obtainStyledAttributes.getResourceId(2, 0));
        c.a(context, obtainStyledAttributes.getResourceId(3, 0));
        c.a(context, obtainStyledAttributes.getResourceId(5, 0));
        ColorStateList G5 = kotlin.jvm.internal.j.G(context, obtainStyledAttributes, 7);
        this.f31273a = c.a(context, obtainStyledAttributes.getResourceId(9, 0));
        c.a(context, obtainStyledAttributes.getResourceId(8, 0));
        this.f31274b = c.a(context, obtainStyledAttributes.getResourceId(10, 0));
        new Paint().setColor(G5.getDefaultColor());
        obtainStyledAttributes.recycle();
    }
}
