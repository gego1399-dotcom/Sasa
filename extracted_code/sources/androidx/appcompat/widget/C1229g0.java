package androidx.appcompat.widget;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: androidx.appcompat.widget.g0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1229g0 extends C1227f0 {
    @Override // androidx.appcompat.widget.C1227f0, androidx.appcompat.widget.AbstractC1231h0
    public void a(StaticLayout.Builder builder, TextView textView) {
        builder.setTextDirection(textView.getTextDirectionHeuristic());
    }

    @Override // androidx.appcompat.widget.AbstractC1231h0
    public boolean b(TextView textView) {
        return textView.isHorizontallyScrollable();
    }
}
