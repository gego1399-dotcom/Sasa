package T0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* renamed from: T0.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0928t extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f15456c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AndroidComposeView f15457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0928t(AndroidComposeView androidComposeView, int i10) {
        super(0);
        this.f15456c = i10;
        this.f15457d = androidComposeView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Activity activity;
        int round;
        long j10;
        int actionMasked;
        C0913l c0913l;
        switch (this.f15456c) {
            case 0:
                Context context = this.f15457d.getContext();
                Context context2 = context;
                while (true) {
                    if (context2 instanceof Activity) {
                        activity = (Activity) context2;
                    } else if (context2 instanceof ContextWrapper) {
                        context2 = ((ContextWrapper) context2).getBaseContext();
                    } else {
                        activity = null;
                    }
                }
                if (activity != null) {
                    int i10 = Build.VERSION.SDK_INT;
                    Rect a2 = (i10 >= 30 ? C0912k0.f15391a : i10 >= 29 ? C0908i0.f15381c : i10 >= 28 ? C0910j0.f15387a : C0908i0.f15380b).a(activity);
                    int width = a2.width();
                    round = a2.height();
                    j10 = width;
                } else {
                    Configuration configuration = context.getResources().getConfiguration();
                    float f6 = context.getResources().getDisplayMetrics().density;
                    int round2 = Math.round(configuration.screenWidthDp * f6);
                    round = Math.round(configuration.screenHeightDp * f6);
                    j10 = round2;
                }
                return new q1.r((round & 4294967295L) | (j10 << 32));
            case 1:
                AndroidComposeView androidComposeView = this.f15457d;
                MotionEvent motionEvent = androidComposeView.f21068h1;
                if (motionEvent != null && ((actionMasked = motionEvent.getActionMasked()) == 7 || actionMasked == 9)) {
                    androidComposeView.f21070i1 = SystemClock.uptimeMillis();
                    androidComposeView.post(androidComposeView.f21078n1);
                }
                return Unit.INSTANCE;
            default:
                c0913l = this.f15457d.get_viewTreeOwners();
                return c0913l;
        }
    }
}
