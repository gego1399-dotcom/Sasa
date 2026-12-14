package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import k.AbstractC3997a;

/* loaded from: classes3.dex */
public class AlertController$RecycleListView extends ListView {

    /* renamed from: a, reason: collision with root package name */
    public final int f20212a;

    /* renamed from: b, reason: collision with root package name */
    public final int f20213b;

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC3997a.f50297t);
        this.f20213b = obtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f20212a = obtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
