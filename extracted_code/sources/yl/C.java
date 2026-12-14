package yl;

import Hh.H;
import ci.C1636m;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;
import nc.C4417u;
import r3.AbstractC4694c;
import vl.InterfaceC5073b;
import xl.AbstractC5236d;

/* loaded from: classes.dex */
public final class C extends za.f {

    /* renamed from: c, reason: collision with root package name */
    public final C1636m f58574c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC5236d f58575d;

    /* renamed from: e, reason: collision with root package name */
    public final G f58576e;

    /* renamed from: f, reason: collision with root package name */
    public final C[] f58577f;

    /* renamed from: g, reason: collision with root package name */
    public final C4417u f58578g;

    /* renamed from: h, reason: collision with root package name */
    public final xl.k f58579h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f58580i;

    /* renamed from: j, reason: collision with root package name */
    public String f58581j;

    /* renamed from: k, reason: collision with root package name */
    public String f58582k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(C1636m composer, AbstractC5236d abstractC5236d, G g8, C[] cArr) {
        super(27);
        Intrinsics.d(composer, "composer");
        this.f58574c = composer;
        this.f58575d = abstractC5236d;
        this.f58576e = g8;
        this.f58577f = cArr;
        this.f58578g = abstractC5236d.f57787b;
        this.f58579h = abstractC5236d.f57786a;
        int ordinal = g8.ordinal();
        if (cArr != null) {
            C c2 = cArr[ordinal];
            if (c2 == null && c2 == this) {
                return;
            }
            cArr[ordinal] = this;
        }
    }

    @Override // za.f
    public final void G(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        int ordinal = this.f58576e.ordinal();
        C1636m c1636m = this.f58574c;
        boolean z5 = true;
        if (ordinal == 1) {
            if (!c1636m.f23980b) {
                c1636m.f(',');
            }
            c1636m.c();
            return;
        }
        if (ordinal == 2) {
            if (c1636m.f23980b) {
                this.f58580i = true;
                c1636m.c();
                return;
            }
            if (i10 % 2 == 0) {
                c1636m.f(',');
                c1636m.c();
            } else {
                c1636m.f(':');
                c1636m.l();
                z5 = false;
            }
            this.f58580i = z5;
            return;
        }
        if (ordinal != 3) {
            if (!c1636m.f23980b) {
                c1636m.f(',');
            }
            c1636m.c();
            s.f(descriptor, this.f58575d);
            t(descriptor.e(i10));
            c1636m.f(':');
            c1636m.l();
            return;
        }
        if (i10 == 0) {
            this.f58580i = true;
        }
        if (i10 == 1) {
            c1636m.f(',');
            c1636m.l();
            this.f58580i = false;
        }
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final InterfaceC5073b a(SerialDescriptor descriptor) {
        C c2;
        Intrinsics.d(descriptor, "descriptor");
        AbstractC5236d abstractC5236d = this.f58575d;
        G g8 = s.g(descriptor, abstractC5236d);
        char c4 = g8.f58593a;
        C1636m c1636m = this.f58574c;
        c1636m.f(c4);
        c1636m.f23980b = true;
        String str = this.f58581j;
        if (str != null) {
            String str2 = this.f58582k;
            if (str2 == null) {
                str2 = descriptor.h();
            }
            c1636m.c();
            t(str);
            c1636m.f(':');
            t(str2);
            this.f58581j = null;
            this.f58582k = null;
        }
        if (this.f58576e == g8) {
            return this;
        }
        C[] cArr = this.f58577f;
        return (cArr == null || (c2 = cArr[g8.ordinal()]) == null) ? new C(c1636m, abstractC5236d, g8, cArr) : c2;
    }

    @Override // za.f, vl.InterfaceC5073b
    public final void c(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        C1636m c1636m = this.f58574c;
        c1636m.getClass();
        c1636m.f23980b = false;
        c1636m.f(this.f58576e.f58594b);
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final C4417u d() {
        return this.f58578g;
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void e(double d7) {
        boolean z5 = this.f58580i;
        C1636m c1636m = this.f58574c;
        if (z5) {
            t(String.valueOf(d7));
        } else {
            ((H) c1636m.f23981c).h(String.valueOf(d7));
        }
        if (this.f58579h.f57810i || Math.abs(d7) <= Double.MAX_VALUE) {
            return;
        }
        throw AbstractC4694c.b(((H) c1636m.f23981c).toString(), Double.valueOf(d7));
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void f(byte b7) {
        if (this.f58580i) {
            t(String.valueOf((int) b7));
        } else {
            this.f58574c.e(b7);
        }
    }

    @Override // za.f, vl.InterfaceC5073b
    public final void g(SerialDescriptor descriptor, int i10, sl.i serializer, Object obj) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(serializer, "serializer");
        if (obj != null || this.f58579h.f57806e) {
            super.g(descriptor, i10, serializer, obj);
        }
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void h(SerialDescriptor enumDescriptor, int i10) {
        Intrinsics.d(enumDescriptor, "enumDescriptor");
        t(enumDescriptor.e(i10));
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final Encoder i(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        boolean b7 = D.b(descriptor);
        G g8 = this.f58576e;
        AbstractC5236d abstractC5236d = this.f58575d;
        C1636m c1636m = this.f58574c;
        if (b7) {
            if (!(c1636m instanceof j)) {
                c1636m = new j((H) c1636m.f23981c, this.f58580i);
            }
            return new C(c1636m, abstractC5236d, g8, null);
        }
        if (D.a(descriptor)) {
            if (!(c1636m instanceof i)) {
                c1636m = new i((H) c1636m.f23981c, this.f58580i);
            }
            return new C(c1636m, abstractC5236d, g8, null);
        }
        if (this.f58581j != null) {
            this.f58582k = descriptor.h();
        }
        return this;
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void j(long j10) {
        if (this.f58580i) {
            t(String.valueOf(j10));
        } else {
            this.f58574c.h(j10);
        }
    }

    @Override // vl.InterfaceC5073b
    public final boolean k(SerialDescriptor serialDescriptor) {
        return this.f58579h.f57802a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x003d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, ul.l.f56475k) == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r1 != xl.EnumC5233a.f57779a) goto L20;
     */
    @Override // kotlinx.serialization.encoding.Encoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(java.lang.Object r5, sl.i r6) {
        /*
            r4 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.Intrinsics.d(r6, r0)
            xl.d r0 = r4.f58575d
            xl.k r1 = r0.f57786a
            xl.a r1 = r1.f57812k
            boolean r2 = r6 instanceof wl.AbstractC5140b
            if (r2 == 0) goto L14
            xl.a r3 = xl.EnumC5233a.f57779a
            if (r1 == r3) goto L48
            goto L3f
        L14:
            int r1 = r1.ordinal()
            if (r1 == 0) goto L48
            r3 = 1
            if (r1 == r3) goto L27
            r0 = 2
            if (r1 != r0) goto L21
            goto L48
        L21:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        L27:
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r6.getDescriptor()
            P4.y r1 = r1.l()
            ul.k r3 = ul.k.f56473k
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r3 != 0) goto L3f
            ul.l r3 = ul.l.f56475k
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L48
        L3f:
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r6.getDescriptor()
            java.lang.String r0 = pi.AbstractC4599j.e(r1, r0)
            goto L49
        L48:
            r0 = 0
        L49:
            if (r2 == 0) goto L87
            r1 = r6
            wl.b r1 = (wl.AbstractC5140b) r1
            if (r5 == 0) goto L66
            sl.i r1 = r0.j.d(r1, r4, r5)
            if (r0 == 0) goto L64
            pi.AbstractC4599j.a(r6, r1, r0)
            kotlinx.serialization.descriptors.SerialDescriptor r6 = r1.getDescriptor()
            P4.y r6 = r6.l()
            pi.AbstractC4599j.d(r6)
        L64:
            r6 = r1
            goto L87
        L66:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Value for serializer "
            r5.<init>(r6)
            kotlinx.serialization.descriptors.SerialDescriptor r6 = r1.getDescriptor()
            r5.append(r6)
            java.lang.String r6 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r5 = r5.toString()
            r6.<init>(r5)
            throw r6
        L87:
            if (r0 == 0) goto L95
            kotlinx.serialization.descriptors.SerialDescriptor r1 = r6.getDescriptor()
            java.lang.String r1 = r1.h()
            r4.f58581j = r0
            r4.f58582k = r1
        L95:
            r6.serialize(r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.C.l(java.lang.Object, sl.i):void");
    }

    @Override // kotlinx.serialization.encoding.Encoder
    public final void m() {
        this.f58574c.i("null");
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void n(short s6) {
        if (this.f58580i) {
            t(String.valueOf((int) s6));
        } else {
            this.f58574c.j(s6);
        }
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void o(boolean z5) {
        if (this.f58580i) {
            t(String.valueOf(z5));
        } else {
            ((H) this.f58574c.f23981c).h(String.valueOf(z5));
        }
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void p(float f6) {
        boolean z5 = this.f58580i;
        C1636m c1636m = this.f58574c;
        if (z5) {
            t(String.valueOf(f6));
        } else {
            ((H) c1636m.f23981c).h(String.valueOf(f6));
        }
        if (this.f58579h.f57810i || Math.abs(f6) <= Float.MAX_VALUE) {
            return;
        }
        throw AbstractC4694c.b(((H) c1636m.f23981c).toString(), Float.valueOf(f6));
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void q(char c2) {
        t(String.valueOf(c2));
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void r(int i10) {
        if (this.f58580i) {
            t(String.valueOf(i10));
        } else {
            this.f58574c.g(i10);
        }
    }

    @Override // za.f, kotlinx.serialization.encoding.Encoder
    public final void t(String value) {
        Intrinsics.d(value, "value");
        this.f58574c.k(value);
    }
}
