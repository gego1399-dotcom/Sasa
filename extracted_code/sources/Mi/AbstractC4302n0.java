package mi;

import android.webkit.WebResourceResponse;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.n0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4302n0 {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f52050a;

    public AbstractC4302n0(Gl.C c2) {
        this.f52050a = c2;
    }

    public final void a(WebResourceResponse pigeon_instanceArg, C4285f c4285f) {
        Intrinsics.d(pigeon_instanceArg, "pigeon_instanceArg");
        Gl.C c2 = this.f52050a;
        C4279c c4279c = (C4279c) c2.f5825c;
        if (c4279c.d(pigeon_instanceArg)) {
            Result.Companion companion = Result.INSTANCE;
            c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
        } else {
            new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebResourceResponse.pigeon_newInstance", c2.e(), null, 3).p(CollectionsKt.listOf(Long.valueOf(c4279c.b(pigeon_instanceArg)), Long.valueOf(pigeon_instanceArg.getStatusCode())), new io.sentry.android.replay.capture.i(25, c4285f));
        }
    }
}
