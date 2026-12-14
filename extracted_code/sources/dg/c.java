package Dg;

import com.shakebugs.shake.report.ShakeDismissListener;
import com.shakebugs.shake.report.ShakeOpenListener;
import com.shakebugs.shake.report.ShakeSubmitListener;
import io.flutter.plugin.common.MethodChannel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c implements ShakeOpenListener, ShakeDismissListener, ShakeSubmitListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f3555a;

    @Override // com.shakebugs.shake.report.ShakeDismissListener
    public void onShakeDismiss() {
        MethodChannel methodChannel = this.f3555a.f3559c;
        if (methodChannel != null) {
            methodChannel.a("onShakeDismiss", null, null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // com.shakebugs.shake.report.ShakeOpenListener
    public void onShakeOpen() {
        MethodChannel methodChannel = this.f3555a.f3559c;
        if (methodChannel != null) {
            methodChannel.a("onShakeOpen", null, null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // com.shakebugs.shake.report.ShakeSubmitListener
    public void onShakeSubmit(String reportType, Map fields) {
        Intrinsics.d(reportType, "reportType");
        Intrinsics.d(fields, "fields");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", reportType);
        linkedHashMap.put("fields", fields);
        MethodChannel methodChannel = this.f3555a.f3559c;
        if (methodChannel != null) {
            methodChannel.a("onShakeSubmit", linkedHashMap, null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }
}
