package b2;

import dl.C3067t;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* renamed from: b2.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1429B extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public static final C1429B f22634c = new C1429B(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        S msg = (S) obj;
        Throwable th2 = (Throwable) obj2;
        Intrinsics.d(msg, "msg");
        C3067t c3067t = msg.f22687b;
        if (th2 == null) {
            th2 = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        c3067t.h0(th2);
        return Unit.INSTANCE;
    }
}
