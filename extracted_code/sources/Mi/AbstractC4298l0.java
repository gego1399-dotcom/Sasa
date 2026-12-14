package mi;

import android.webkit.WebResourceError;
import java.lang.reflect.Proxy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.support_lib_boundary.WebResourceErrorBoundaryInterface;

/* renamed from: mi.l0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4298l0 {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f52046a;

    public AbstractC4298l0(Gl.C c2) {
        this.f52046a = c2;
    }

    public final void a(C4.p pigeon_instanceArg, C4285f c4285f) {
        Intrinsics.d(pigeon_instanceArg, "pigeon_instanceArg");
        Gl.C c2 = this.f52046a;
        C4279c c4279c = (C4279c) c2.f5825c;
        if (c4279c.d(pigeon_instanceArg)) {
            Result.Companion companion = Result.INSTANCE;
            c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
            return;
        }
        long b7 = c4279c.b(pigeon_instanceArg);
        D4.v vVar = (D4.v) pigeon_instanceArg;
        WebResourceErrorBoundaryInterface webResourceErrorBoundaryInterface = vVar.f3334b;
        if (vVar.f3333a == null) {
            vVar.f3333a = (WebResourceError) D4.A.f3291a.f3301a.convertWebResourceError(Proxy.getInvocationHandler(webResourceErrorBoundaryInterface));
        }
        long errorCode = vVar.f3333a.getErrorCode();
        if (vVar.f3333a == null) {
            vVar.f3333a = (WebResourceError) D4.A.f3291a.f3301a.convertWebResourceError(Proxy.getInvocationHandler(webResourceErrorBoundaryInterface));
        }
        new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebResourceErrorCompat.pigeon_newInstance", c2.e(), null, 3).p(CollectionsKt.listOf(Long.valueOf(b7), Long.valueOf(errorCode), vVar.f3333a.getDescription().toString()), new io.sentry.android.replay.capture.i(23, c4285f));
    }
}
