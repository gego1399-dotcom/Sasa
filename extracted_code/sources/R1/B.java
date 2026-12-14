package R1;

import android.view.ScrollFeedbackProvider;
import androidx.core.widget.NestedScrollView;

/* loaded from: classes3.dex */
public final class B implements C {

    /* renamed from: a, reason: collision with root package name */
    public final ScrollFeedbackProvider f13084a;

    public B(NestedScrollView nestedScrollView) {
        this.f13084a = ScrollFeedbackProvider.createProvider(nestedScrollView);
    }

    @Override // R1.C
    public final void onScrollLimit(int i10, int i11, int i12, boolean z5) {
        this.f13084a.onScrollLimit(i10, i11, i12, z5);
    }

    @Override // R1.C
    public final void onScrollProgress(int i10, int i11, int i12, int i13) {
        this.f13084a.onScrollProgress(i10, i11, i12, i13);
    }
}
