package K;

import B.C0174z0;
import L.C0564g;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final s f8682a;

    /* renamed from: b, reason: collision with root package name */
    public final h f8683b;

    /* renamed from: c, reason: collision with root package name */
    public final d f8684c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.layout.e f8685d;

    public j(s sVar, h hVar, d dVar, androidx.compose.foundation.lazy.layout.e eVar) {
        this.f8682a = sVar;
        this.f8683b = hVar;
        this.f8684c = dVar;
        this.f8685d = eVar;
    }

    public final void a(int i10, Object obj, InterfaceC3500o interfaceC3500o, int i11) {
        int i12;
        Object obj2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-462424778);
        int i13 = (c3507s.d(i10) ? 4 : 2) | i11 | (c3507s.h(obj) ? 32 : 16) | (c3507s.f(this) ? 256 : 128);
        if (c3507s.N(i13 & 1, (i13 & 147) != 146)) {
            i12 = i10;
            obj2 = obj;
            L.s.b(obj2, i12, this.f8682a.f8762r, p0.h.d(-824725566, new i(this, i10), c3507s), c3507s, ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & 112));
        } else {
            i12 = i10;
            obj2 = obj;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(this, i12, obj2, i11);
        }
    }

    public final Object b(int i10) {
        h hVar = this.f8683b;
        hVar.getClass();
        C0564g h6 = hVar.f8679a.h(i10);
        return ((Function1) h6.f9466c.f56856b).invoke(Integer.valueOf(i10 - h6.f9464a));
    }

    public final int c() {
        h hVar = this.f8683b;
        hVar.getClass();
        return hVar.f8679a.f4070a;
    }

    public final Object d(int i10) {
        androidx.compose.foundation.lazy.layout.e eVar = this.f8685d;
        Object[] objArr = eVar.f20770b;
        int i11 = i10 - eVar.f20771c;
        Object obj = (i11 < 0 || i11 >= objArr.length) ? null : objArr[i11];
        return obj == null ? this.f8683b.a(i10) : obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        return Intrinsics.areEqual(this.f8683b, ((j) obj).f8683b);
    }

    public final int hashCode() {
        return this.f8683b.hashCode();
    }
}
