package nh;

import i3.RunnableC3658B;
import io.flutter.plugin.common.MethodCall;
import java.util.HashMap;
import java.util.Locale;

/* loaded from: classes4.dex */
public final /* synthetic */ class k implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53075a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodCall f53076b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f53077c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f53078d;

    public /* synthetic */ k(MethodCall methodCall, io.flutter.plugin.common.a aVar, e eVar) {
        this.f53076b = methodCall;
        this.f53078d = aVar;
        this.f53077c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f53075a;
        io.flutter.plugin.common.a aVar = this.f53078d;
        e eVar = this.f53077c;
        MethodCall methodCall = this.f53076b;
        switch (i10) {
            case 0:
                HashMap hashMap = p.f53098c;
                oh.c cVar = new oh.c(methodCall, aVar);
                eVar.l(cVar, new RunnableC3658B(23, eVar, cVar));
                break;
            default:
                HashMap hashMap2 = p.f53098c;
                try {
                    eVar.f53053i.setLocale(Locale.forLanguageTag((String) methodCall.a("locale")));
                    aVar.success(null);
                    break;
                } catch (Exception e10) {
                    aVar.error("sqlite_error", "Error calling setLocale: " + e10.getMessage(), null);
                }
        }
    }

    public /* synthetic */ k(MethodCall methodCall, e eVar, io.flutter.plugin.common.a aVar) {
        this.f53076b = methodCall;
        this.f53077c = eVar;
        this.f53078d = aVar;
    }
}
