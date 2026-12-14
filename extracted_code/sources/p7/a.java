package p7;

import A.B;
import G7.e;
import M7.b;
import N7.g;
import n7.InterfaceC4343a;
import n7.InterfaceC4344b;
import o7.C4491b;
import t7.d;

/* loaded from: classes3.dex */
public final class a implements InterfaceC4344b {

    /* renamed from: a, reason: collision with root package name */
    public final C4491b f53853a;

    /* renamed from: b, reason: collision with root package name */
    public d f53854b;

    public a(C4491b c4491b) {
        this.f53853a = c4491b;
    }

    public final void a(InterfaceC4343a interfaceC4343a) {
        if (interfaceC4343a instanceof F7.a) {
            return;
        }
        boolean z5 = interfaceC4343a instanceof b;
        C4491b c4491b = this.f53853a;
        if (z5) {
            ((b) interfaceC4343a).f10211b = c4491b.f53424q;
            return;
        }
        if (interfaceC4343a instanceof K7.a) {
            ((K7.a) interfaceC4343a).f9091b = c4491b.f53425r;
            return;
        }
        if (interfaceC4343a instanceof e) {
            ((e) interfaceC4343a).f5594b = c4491b.f53430x;
            return;
        }
        if (interfaceC4343a instanceof t7.b) {
            ((t7.b) interfaceC4343a).f55134a = c4491b.f53431y;
        } else if (interfaceC4343a instanceof N7.d) {
            ((N7.d) interfaceC4343a).f10580b = c4491b.f53407A;
        } else {
            if (!(interfaceC4343a instanceof g)) {
                throw new IllegalArgumentException(B.m("Invalid injection request for ", interfaceC4343a.getClass().getName(), "."));
            }
            ((g) interfaceC4343a).f10592b = c4491b.f53408B;
        }
    }
}
