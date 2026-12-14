package ci;

import a.AbstractC1046a;
import c6.C1595h;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ci.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1658z {

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy f24094c = LazyKt.lazy(new C1595h(2));

    /* renamed from: a, reason: collision with root package name */
    public final Sh.f f24095a;

    /* renamed from: b, reason: collision with root package name */
    public final String f24096b;

    public C1658z(Sh.f binaryMessenger, String messageChannelSuffix) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        Intrinsics.d(messageChannelSuffix, "messageChannelSuffix");
        this.f24095a = binaryMessenger;
        this.f24096b = messageChannelSuffix;
    }

    public final void a(String markerIdArg, Function1 function1) {
        Intrinsics.d(markerIdArg, "markerIdArg");
        String str = this.f24096b;
        String p10 = Rh.C.p("dev.flutter.pigeon.google_maps_flutter_android.MapsCallbackApi.onInfoWindowTap", str.length() > 0 ? ".".concat(str) : "");
        new Em.X(this.f24095a, p10, AbstractC1046a.D(), null, 3).p(kotlin.collections.o.h(markerIdArg), new C1657y(function1, p10, 0));
    }
}
