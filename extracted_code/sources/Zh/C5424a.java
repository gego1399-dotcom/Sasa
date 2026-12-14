package zh;

import Gl.C;
import dev.fluttercommunity.plus.share.SharePlusPendingIntent;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5424a implements d {

    /* renamed from: a, reason: collision with root package name */
    public final C f59190a;

    /* renamed from: b, reason: collision with root package name */
    public final C5426c f59191b;

    public C5424a(C c2, C5426c manager) {
        Intrinsics.d(manager, "manager");
        this.f59190a = c2;
        this.f59191b = manager;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        Object obj = call.f47338b;
        if (!(obj instanceof Map)) {
            throw new IllegalArgumentException("Map arguments expected");
        }
        C5426c c5426c = this.f59191b;
        c5426c.getClass();
        AtomicBoolean atomicBoolean = c5426c.f59196b;
        if (atomicBoolean.compareAndSet(true, false)) {
            String str = SharePlusPendingIntent.f42469a;
            q7.b.i();
            atomicBoolean.set(false);
            c5426c.f59195a = (io.flutter.plugin.common.a) result;
        } else {
            io.flutter.plugin.common.a aVar = c5426c.f59195a;
            if (aVar != null) {
                aVar.success("dev.fluttercommunity.plus/share/unavailable");
            }
            String str2 = SharePlusPendingIntent.f42469a;
            q7.b.i();
            atomicBoolean.set(false);
            c5426c.f59195a = (io.flutter.plugin.common.a) result;
        }
        try {
            if (!Intrinsics.areEqual(call.f47337a, "share")) {
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
            }
            C c2 = this.f59190a;
            Intrinsics.checkNotNull(obj);
            c2.m((Map) obj);
        } catch (Throwable th2) {
            atomicBoolean.set(true);
            c5426c.f59195a = null;
            ((io.flutter.plugin.common.a) result).error("Share failed", th2.getMessage(), th2);
        }
    }
}
