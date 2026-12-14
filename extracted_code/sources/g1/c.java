package g1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e1.AbstractC3169r;
import e1.C3167p;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z5, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i15)) != layout.getLineCount() - 1) {
            return;
        }
        C3167p c3167p = AbstractC3169r.f43902a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float w6 = AbstractC2083t.w(layout, lineForOffset, paint) + AbstractC2083t.v(layout, lineForOffset, paint);
            if (w6 == BitmapDescriptorFactory.HUE_RED) {
                return;
            }
            Intrinsics.checkNotNull(canvas);
            canvas.translate(w6, BitmapDescriptorFactory.HUE_RED);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z5) {
        return 0;
    }
}
