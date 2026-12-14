package Qg;

import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.AndroidComposeView;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.Pair;
import kotlin.collections.z;

/* loaded from: classes4.dex */
public final /* synthetic */ class a implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f12914a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f12915b;

    public /* synthetic */ a(int i10, Object obj) {
        this.f12914a = i10;
        this.f12915b = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int i10 = this.f12914a;
        Object obj = this.f12915b;
        switch (i10) {
            case 0:
                b bVar = (b) obj;
                int height = bVar.f12917b.getHeight();
                if (height > 0) {
                    double d7 = height / bVar.f12917b.getResources().getDisplayMetrics().density;
                    if (Math.abs(d7 - bVar.f12918c) >= 0.5d) {
                        bVar.f12918c = d7;
                        i iVar = bVar.f12916a;
                        iVar.getClass();
                        if (d7 > 0.0d) {
                            iVar.c("onContentHeightChanged", z.m(new Pair(Param.HEIGHT, Double.valueOf(d7))));
                            break;
                        }
                    }
                }
                break;
            default:
                Class cls = AndroidComposeView.f21016w1;
                ((AndroidComposeView) obj).H();
                break;
        }
    }
}
