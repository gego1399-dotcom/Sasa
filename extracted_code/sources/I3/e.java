package I3;

import android.text.Layout;
import android.text.SpannableStringBuilder;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final d f7420c = new d(0);

    /* renamed from: a, reason: collision with root package name */
    public final B2.b f7421a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7422b;

    public e(SpannableStringBuilder spannableStringBuilder, Layout.Alignment alignment, float f6, int i10, float f10, int i11, boolean z5, int i12, int i13) {
        this.f7421a = new B2.b(spannableStringBuilder, alignment, null, null, f6, 0, i10, f10, i11, LinearLayoutManager.INVALID_OFFSET, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, z5, z5 ? i12 : -16777216, LinearLayoutManager.INVALID_OFFSET, BitmapDescriptorFactory.HUE_RED, 0);
        this.f7422b = i13;
    }
}
