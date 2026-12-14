package Rh;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: Rh.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0839e implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public Map f14495a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3.c f14496b;

    public C0839e(C3.c cVar) {
        this.f14496b = cVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        C3.c cVar = this.f14496b;
        if (((Bd.o) cVar.f2418a) == null) {
            ((io.flutter.plugin.common.a) result).success(this.f14495a);
            return;
        }
        String str = methodCall.f47337a;
        str.getClass();
        if (!str.equals("getKeyboardState")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        try {
            this.f14495a = Collections.unmodifiableMap(((Hh.B) ((Hh.D[]) ((Bd.o) cVar.f2418a).f1973b)[0]).f6524b);
        } catch (IllegalStateException e10) {
            ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null);
        }
        ((io.flutter.plugin.common.a) result).success(this.f14495a);
    }
}
