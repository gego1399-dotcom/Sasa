package com.shakebugs.shake.internal.helpers;

import T2.p;
import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.C0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.T;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/shakebugs/shake/internal/helpers/SpeedyLinearLayoutManager;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "Landroid/content/Context;", "context", "", "orientation", "", "reverseLayout", "<init>", "(Landroid/content/Context;IZ)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroidx/recyclerview/widget/C0;", "state", Param.POSITION, "", "smoothScrollToPosition", "(Landroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/C0;I)V", "a", "shake_productionRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class SpeedyLinearLayoutManager extends LinearLayoutManager {

    public static final class b extends T {
        public b(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.T
        public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
            Intrinsics.d(displayMetrics, "displayMetrics");
            return 150.0f / displayMetrics.densityDpi;
        }
    }

    public SpeedyLinearLayoutManager(Context context, int i10, boolean z5) {
        super(i10, z5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a(SpeedyLinearLayoutManager this$0, T linearSmoothScroller) {
        Intrinsics.d(this$0, "this$0");
        Intrinsics.d(linearSmoothScroller, "$linearSmoothScroller");
        this$0.startSmoothScroll(linearSmoothScroller);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.AbstractC1381o0
    public void smoothScrollToPosition(RecyclerView recyclerView, C0 state, int position) {
        Intrinsics.d(recyclerView, "recyclerView");
        Intrinsics.d(state, "state");
        b bVar = new b(recyclerView.getContext());
        bVar.setTargetPosition(position);
        recyclerView.postDelayed(new p(24, this, bVar), 500L);
    }
}
