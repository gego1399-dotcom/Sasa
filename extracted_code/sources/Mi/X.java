package mi;

import java.security.PrivateKey;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class X {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f51976a;

    public X(Gl.C c2) {
        this.f51976a = c2;
    }

    public final void a(PrivateKey pigeon_instanceArg, C4285f c4285f) {
        Intrinsics.d(pigeon_instanceArg, "pigeon_instanceArg");
        Gl.C c2 = this.f51976a;
        C4279c c4279c = (C4279c) c2.f5825c;
        if (c4279c.d(pigeon_instanceArg)) {
            Result.Companion companion = Result.INSTANCE;
            c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } else {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.PrivateKey.pigeon_newInstance", c2.e(), null, 3).p(kotlin.collections.o.h(Long.valueOf(c4279c.b(pigeon_instanceArg))), new io.sentry.android.replay.capture.i(16, c4285f));
        }
    }
}
