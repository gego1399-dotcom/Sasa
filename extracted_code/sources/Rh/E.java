package Rh;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class E implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3.c f14468a;

    public E(C3.c cVar) {
        this.f14468a = cVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        C3.c cVar = this.f14468a;
        if (((io.flutter.plugin.editing.h) cVar.f2418a) == null) {
            return;
        }
        String str = methodCall.f47337a;
        Object obj = methodCall.f47338b;
        str.getClass();
        if (!str.equals("SpellCheck.initiateSpellCheck")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        try {
            ArrayList arrayList = (ArrayList) obj;
            ((io.flutter.plugin.editing.h) cVar.f2418a).a((String) arrayList.get(0), (String) arrayList.get(1), (io.flutter.plugin.common.a) result);
        } catch (IllegalStateException e10) {
            ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null);
        }
    }
}
