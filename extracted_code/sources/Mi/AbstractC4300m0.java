package mi;

import android.webkit.WebResourceRequest;
import java.util.Collections;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.m0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4300m0 {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f52049a;

    public AbstractC4300m0(Gl.C c2) {
        this.f52049a = c2;
    }

    public final void a(WebResourceRequest pigeon_instanceArg, C4285f c4285f) {
        Intrinsics.d(pigeon_instanceArg, "pigeon_instanceArg");
        Gl.C c2 = ((Q0) this).f52049a;
        C4279c c4279c = (C4279c) c2.f5825c;
        if (c4279c.d(pigeon_instanceArg)) {
            Result.Companion companion = Result.INSTANCE;
            c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
            return;
        }
        long b7 = c4279c.b(pigeon_instanceArg);
        new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.WebResourceRequest.pigeon_newInstance", c2.e(), null, 3).p(CollectionsKt.listOf(Long.valueOf(b7), pigeon_instanceArg.getUrl().toString(), Boolean.valueOf(pigeon_instanceArg.isForMainFrame()), Boolean.valueOf(pigeon_instanceArg.isRedirect()), Boolean.valueOf(pigeon_instanceArg.hasGesture()), pigeon_instanceArg.getMethod(), pigeon_instanceArg.getRequestHeaders() == null ? Collections.EMPTY_MAP : pigeon_instanceArg.getRequestHeaders()), new io.sentry.android.replay.capture.i(24, c4285f));
    }
}
