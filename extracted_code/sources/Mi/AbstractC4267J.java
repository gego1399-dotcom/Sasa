package mi;

import android.webkit.ConsoleMessage;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: mi.J, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4267J {

    /* renamed from: a, reason: collision with root package name */
    public final Gl.C f51941a;

    public AbstractC4267J(Gl.C c2) {
        this.f51941a = c2;
    }

    public final void a(ConsoleMessage pigeon_instanceArg, C4285f c4285f) {
        Intrinsics.d(pigeon_instanceArg, "pigeon_instanceArg");
        Gl.C c2 = this.f51941a;
        C4279c c4279c = (C4279c) c2.f5825c;
        if (c4279c.d(pigeon_instanceArg)) {
            Result.Companion companion = Result.INSTANCE;
            c4285f.invoke(Result.m65boximpl(Result.m66constructorimpl(Unit.INSTANCE)));
            return;
        }
        long b7 = c4279c.b(pigeon_instanceArg);
        long lineNumber = pigeon_instanceArg.lineNumber();
        String message = pigeon_instanceArg.message();
        int i10 = AbstractC4295k.f52044a[pigeon_instanceArg.messageLevel().ordinal()];
        new Em.X((Sh.f) c2.f5824b, "dev.flutter.pigeon.webview_flutter_android.ConsoleMessage.pigeon_newInstance", c2.e(), null, 3).p(CollectionsKt.listOf(Long.valueOf(b7), Long.valueOf(lineNumber), message, i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? EnumC4293j.f52040h : EnumC4293j.f52035c : EnumC4293j.f52036d : EnumC4293j.f52039g : EnumC4293j.f52037e : EnumC4293j.f52038f, pigeon_instanceArg.sourceId()), new io.sentry.android.replay.capture.i(8, c4285f));
    }
}
