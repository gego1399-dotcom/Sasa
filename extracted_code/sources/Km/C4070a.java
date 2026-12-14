package km;

import Rj.InterfaceC0848d;
import Rj.J;
import cl.AbstractC1667a;
import cl.b;
import fm.C3322a;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: km.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4070a {

    /* renamed from: a, reason: collision with root package name */
    public final String f50794a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f50795b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f50796c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f50797d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f50798e;

    public C4070a() {
        byte[] bArr = new byte[16];
        AbstractC1667a.f24112a.nextBytes(bArr);
        byte b7 = (byte) (bArr[6] & 15);
        bArr[6] = b7;
        bArr[6] = (byte) (b7 | 64);
        byte b8 = (byte) (bArr[8] & 63);
        bArr[8] = b8;
        bArr[8] = (byte) (b8 | 128);
        long x10 = J.x(0, bArr);
        long x11 = J.x(8, bArr);
        this.f50794a = ((x10 == 0 && x11 == 0) ? b.f24113c : new b(x10, x11)).toString();
        this.f50795b = new LinkedHashSet();
        this.f50796c = new LinkedHashMap();
        this.f50797d = new LinkedHashSet();
        this.f50798e = new ArrayList();
    }

    public final void a(im.b bVar) {
        C3322a c3322a = bVar.f47266a;
        InterfaceC0848d interfaceC0848d = c3322a.f44851b;
        mm.a aVar = c3322a.f44852c;
        mm.a aVar2 = c3322a.f44850a;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(qm.a.a(interfaceC0848d));
        sb2.append(':');
        sb2.append(aVar != null ? aVar.f52112a : "");
        sb2.append(':');
        sb2.append(aVar2);
        String mapping = sb2.toString();
        Intrinsics.d(mapping, "mapping");
        this.f50796c.put(mapping, bVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4070a)) {
            return false;
        }
        return Intrinsics.areEqual(this.f50794a, ((C4070a) obj).f50794a);
    }

    public final int hashCode() {
        return this.f50794a.hashCode();
    }
}
