package xi;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: xi.A, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5208A implements InterfaceC5216g {

    /* renamed from: a, reason: collision with root package name */
    public final int f57544a = 4000;

    /* renamed from: b, reason: collision with root package name */
    public final int f57545b = 3000;

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC5216g f57546c;

    public C5208A(InterfaceC5216g interfaceC5216g) {
        this.f57546c = interfaceC5216g;
    }

    @Override // xi.InterfaceC5216g, Ul.a
    public final void log(String message) {
        Intrinsics.d(message, "message");
        while (true) {
            int length = message.length();
            InterfaceC5216g interfaceC5216g = this.f57546c;
            int i10 = this.f57544a;
            if (length <= i10) {
                interfaceC5216g.log(message);
                return;
            }
            String substring = message.substring(0, i10);
            Intrinsics.c(substring, "substring(...)");
            int J1 = StringsKt.J1(substring, '\n', 0, 6);
            if (J1 >= this.f57545b) {
                substring = substring.substring(0, J1);
                Intrinsics.c(substring, "substring(...)");
                i10 = J1 + 1;
            }
            interfaceC5216g.log(substring);
            message = message.substring(i10);
            Intrinsics.c(message, "substring(...)");
        }
    }
}
