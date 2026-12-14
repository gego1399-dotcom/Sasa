package androidx.appcompat.widget;

import android.text.StaticLayout;
import android.widget.TextView;

/* renamed from: androidx.appcompat.widget.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1231h0 {
    public abstract void a(StaticLayout.Builder builder, TextView textView);

    public boolean b(TextView textView) {
        return ((Boolean) C1233i0.e(textView, Boolean.FALSE, "getHorizontallyScrolling")).booleanValue();
    }
}
