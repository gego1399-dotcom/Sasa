package Gl;

import Vl.C1019j;
import Vl.InterfaceC1020k;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Gl.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0417n extends G {

    /* renamed from: c, reason: collision with root package name */
    public static final w f5961c;

    /* renamed from: a, reason: collision with root package name */
    public final List f5962a;

    /* renamed from: b, reason: collision with root package name */
    public final List f5963b;

    static {
        Pattern pattern = w.f5991d;
        f5961c = androidx.room.I.f1("application/x-www-form-urlencoded");
    }

    public C0417n(ArrayList encodedNames, ArrayList encodedValues) {
        Intrinsics.d(encodedNames, "encodedNames");
        Intrinsics.d(encodedValues, "encodedValues");
        this.f5962a = Hl.b.x(encodedNames);
        this.f5963b = Hl.b.x(encodedValues);
    }

    @Override // Gl.G
    public final long a() {
        return d(null, true);
    }

    @Override // Gl.G
    public final w b() {
        return f5961c;
    }

    @Override // Gl.G
    public final void c(InterfaceC1020k interfaceC1020k) {
        d(interfaceC1020k, false);
    }

    public final long d(InterfaceC1020k interfaceC1020k, boolean z5) {
        C1019j y6;
        if (z5) {
            y6 = new C1019j();
        } else {
            Intrinsics.checkNotNull(interfaceC1020k);
            y6 = interfaceC1020k.y();
        }
        List list = this.f5962a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (i10 > 0) {
                y6.v(38);
            }
            y6.i0((String) list.get(i10));
            y6.v(61);
            y6.i0((String) this.f5963b.get(i10));
        }
        if (!z5) {
            return 0L;
        }
        long j10 = y6.f17162b;
        y6.a();
        return j10;
    }
}
