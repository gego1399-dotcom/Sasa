package ug;

import ci.C1657y;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t6.C4860c;

/* loaded from: classes.dex */
public final class U {

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy f55598c = LazyKt.lazy(new C4860c(13));

    /* renamed from: a, reason: collision with root package name */
    public final Sh.f f55599a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55600b;

    public U(Sh.f binaryMessenger) {
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        this.f55599a = binaryMessenger;
        this.f55600b = "";
    }

    public final void a(EnumC4949v enumC4949v, String str, Function1 function1) {
        String str2 = this.f55600b;
        String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onAdvertisingStateChange", str2.length() > 0 ? ".".concat(str2) : "");
        new Em.X(this.f55599a, p10, A2.k.u(), null, 3).p(CollectionsKt.listOf(enumC4949v, str), new C1657y(function1, p10, 6));
    }

    public final void b(String deviceIdArg, String characteristicIdArg, boolean z5, String str, Function1 function1) {
        Intrinsics.d(deviceIdArg, "deviceIdArg");
        Intrinsics.d(characteristicIdArg, "characteristicIdArg");
        String str2 = this.f55600b;
        String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBlePeripheralCallback.onCharacteristicSubscriptionChange", str2.length() > 0 ? ".".concat(str2) : "");
        new Em.X(this.f55599a, p10, A2.k.u(), null, 3).p(CollectionsKt.listOf(deviceIdArg, characteristicIdArg, Boolean.valueOf(z5), str), new C1657y(function1, p10, 7));
    }
}
