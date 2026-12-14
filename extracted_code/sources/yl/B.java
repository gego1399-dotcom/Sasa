package yl;

import androidx.appcompat.widget.C1216a;
import androidx.room.I;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import nc.C4417u;
import r3.AbstractC4694c;
import sl.InterfaceC4815a;
import vl.InterfaceC5072a;
import xl.AbstractC5236d;

/* loaded from: classes.dex */
public final class B extends I implements xl.l {

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC5236d f58566b;

    /* renamed from: c, reason: collision with root package name */
    public final G f58567c;

    /* renamed from: d, reason: collision with root package name */
    public final AbstractC5355a f58568d;

    /* renamed from: e, reason: collision with root package name */
    public final C4417u f58569e;

    /* renamed from: f, reason: collision with root package name */
    public int f58570f;

    /* renamed from: g, reason: collision with root package name */
    public Od.w f58571g;

    /* renamed from: h, reason: collision with root package name */
    public final xl.k f58572h;

    /* renamed from: i, reason: collision with root package name */
    public final n f58573i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(AbstractC5236d abstractC5236d, G g8, AbstractC5355a abstractC5355a, SerialDescriptor descriptor, Od.w wVar) {
        super(27);
        Intrinsics.d(descriptor, "descriptor");
        this.f58566b = abstractC5236d;
        this.f58567c = g8;
        this.f58568d = abstractC5355a;
        this.f58569e = abstractC5236d.f57787b;
        this.f58570f = -1;
        this.f58571g = wVar;
        xl.k kVar = abstractC5236d.f57786a;
        this.f58572h = kVar;
        this.f58573i = kVar.f57806e ? null : new n(descriptor);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011b  */
    @Override // kotlinx.serialization.encoding.Decoder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object A(sl.InterfaceC4815a r11) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.B.A(sl.a):java.lang.Object");
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final String B() {
        boolean z5 = this.f58572h.f57804c;
        AbstractC5355a abstractC5355a = this.f58568d;
        return z5 ? abstractC5355a.m() : abstractC5355a.j();
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final boolean D() {
        n nVar = this.f58573i;
        return ((nVar != null ? nVar.f58622b : false) || this.f58568d.C(true)) ? false : true;
    }

    @Override // androidx.room.I, vl.InterfaceC5072a
    public final Object G(SerialDescriptor descriptor, int i10, InterfaceC4815a deserializer, Object obj) {
        Ll.g gVar = this.f58568d.f58596b;
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(deserializer, "deserializer");
        boolean z5 = this.f58567c == G.f58589e && (i10 & 1) == 0;
        if (z5) {
            int[] iArr = (int[]) gVar.f9911d;
            int i11 = gVar.f9909b;
            if (iArr[i11] == -2) {
                ((Object[]) gVar.f9910c)[i11] = t.f58632a;
            }
        }
        Object G5 = super.G(descriptor, i10, deserializer, obj);
        if (z5) {
            int[] iArr2 = (int[]) gVar.f9911d;
            int i12 = gVar.f9909b;
            if (iArr2[i12] != -2) {
                int i13 = i12 + 1;
                gVar.f9909b = i13;
                Object[] objArr = (Object[]) gVar.f9910c;
                if (i13 == objArr.length) {
                    int i14 = i13 * 2;
                    Object[] copyOf = Arrays.copyOf(objArr, i14);
                    Intrinsics.c(copyOf, "copyOf(...)");
                    gVar.f9910c = copyOf;
                    int[] copyOf2 = Arrays.copyOf((int[]) gVar.f9911d, i14);
                    Intrinsics.c(copyOf2, "copyOf(...)");
                    gVar.f9911d = copyOf2;
                }
            }
            Object[] objArr2 = (Object[]) gVar.f9910c;
            int i15 = gVar.f9909b;
            objArr2[i15] = G5;
            ((int[]) gVar.f9911d)[i15] = -2;
        }
        return G5;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final byte H() {
        AbstractC5355a abstractC5355a = this.f58568d;
        long i10 = abstractC5355a.i();
        byte b7 = (byte) i10;
        if (i10 == b7) {
            return b7;
        }
        AbstractC5355a.r(abstractC5355a, "Failed to parse byte for input '" + i10 + '\'', 0, null, 6);
        throw null;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final InterfaceC5072a a(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        AbstractC5236d abstractC5236d = this.f58566b;
        G g8 = s.g(descriptor, abstractC5236d);
        AbstractC5355a abstractC5355a = this.f58568d;
        Ll.g gVar = abstractC5355a.f58596b;
        int i10 = gVar.f9909b + 1;
        gVar.f9909b = i10;
        Object[] objArr = (Object[]) gVar.f9910c;
        if (i10 == objArr.length) {
            int i11 = i10 * 2;
            Object[] copyOf = Arrays.copyOf(objArr, i11);
            Intrinsics.c(copyOf, "copyOf(...)");
            gVar.f9910c = copyOf;
            int[] copyOf2 = Arrays.copyOf((int[]) gVar.f9911d, i11);
            Intrinsics.c(copyOf2, "copyOf(...)");
            gVar.f9911d = copyOf2;
        }
        ((Object[]) gVar.f9910c)[i10] = descriptor;
        abstractC5355a.h(g8.f58593a);
        if (abstractC5355a.w() != 4) {
            int ordinal = g8.ordinal();
            return (ordinal == 1 || ordinal == 2 || ordinal == 3) ? new B(abstractC5236d, g8, abstractC5355a, descriptor, this.f58571g) : (this.f58567c == g8 && abstractC5236d.f57786a.f57806e) ? this : new B(abstractC5236d, g8, abstractC5355a, descriptor, this.f58571g);
        }
        AbstractC5355a.r(abstractC5355a, "Unexpected leading comma", 0, null, 6);
        throw null;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final int b(SerialDescriptor enumDescriptor) {
        Intrinsics.d(enumDescriptor, "enumDescriptor");
        return s.d(enumDescriptor, this.f58566b, B(), " at path " + this.f58568d.f58596b.f());
    }

    @Override // androidx.room.I, vl.InterfaceC5072a
    public final void c(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        if (descriptor.d() == 0 && s.e(descriptor, this.f58566b)) {
            while (l(descriptor) != -1) {
            }
        }
        AbstractC5355a abstractC5355a = this.f58568d;
        if (abstractC5355a.B()) {
            AbstractC4694c.g(abstractC5355a, "");
            throw null;
        }
        abstractC5355a.h(this.f58567c.f58594b);
        Ll.g gVar = abstractC5355a.f58596b;
        int i10 = gVar.f9909b;
        int[] iArr = (int[]) gVar.f9911d;
        if (iArr[i10] == -2) {
            iArr[i10] = -1;
            gVar.f9909b = i10 - 1;
        }
        int i11 = gVar.f9909b;
        if (i11 != -1) {
            gVar.f9909b = i11 - 1;
        }
    }

    @Override // vl.InterfaceC5072a
    public final C4417u d() {
        return this.f58569e;
    }

    @Override // xl.l
    public final xl.n g() {
        return new C1216a(this.f58566b.f57786a, this.f58568d).c();
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final int h() {
        AbstractC5355a abstractC5355a = this.f58568d;
        long i10 = abstractC5355a.i();
        int i11 = (int) i10;
        if (i10 == i11) {
            return i11;
        }
        AbstractC5355a.r(abstractC5355a, "Failed to parse int for input '" + i10 + '\'', 0, null, 6);
        throw null;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final long j() {
        return this.f58568d.i();
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0116, code lost:
    
        r13.f58621a.a(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013c, code lost:
    
        r1 = r3.f9909b;
        r4 = (int[]) r3.f9911d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0145, code lost:
    
        if (r4[r1] != (-2)) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0147, code lost:
    
        r4[r1] = r16;
        r3.f9909b = r1 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014d, code lost:
    
        r1 = r3.f9909b;
        r6 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0151, code lost:
    
        if (r1 == r6) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0153, code lost:
    
        r3.f9909b = r1 + r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0156, code lost:
    
        r1 = kotlin.text.StringsKt.I1(6, r2.A(0, r2.f58595a), r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0198, code lost:
    
        throw new yl.m("Encountered an unknown key '" + r14 + "' at offset " + r1 + " at path: " + r3.f() + "\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: " + ((java.lang.Object) r3.AbstractC4694c.i(r2.t(), r1)));
     */
    @Override // vl.InterfaceC5072a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int l(kotlinx.serialization.descriptors.SerialDescriptor r20) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yl.B.l(kotlinx.serialization.descriptors.SerialDescriptor):int");
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final Decoder n(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        return D.b(descriptor) ? new l(this.f58568d, this.f58566b) : this;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final short p() {
        AbstractC5355a abstractC5355a = this.f58568d;
        long i10 = abstractC5355a.i();
        short s6 = (short) i10;
        if (i10 == s6) {
            return s6;
        }
        AbstractC5355a.r(abstractC5355a, "Failed to parse short for input '" + i10 + '\'', 0, null, 6);
        throw null;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final float r() {
        AbstractC5355a abstractC5355a = this.f58568d;
        String l10 = abstractC5355a.l();
        try {
            float parseFloat = Float.parseFloat(l10);
            if (this.f58566b.f57786a.f57810i || Math.abs(parseFloat) <= Float.MAX_VALUE) {
                return parseFloat;
            }
            AbstractC4694c.o(abstractC5355a, Float.valueOf(parseFloat));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5355a.r(abstractC5355a, Rh.C.i('\'', "Failed to parse type 'float' for input '", l10), 0, null, 6);
            throw null;
        }
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final double t() {
        AbstractC5355a abstractC5355a = this.f58568d;
        String l10 = abstractC5355a.l();
        try {
            double parseDouble = Double.parseDouble(l10);
            if (this.f58566b.f57786a.f57810i || Math.abs(parseDouble) <= Double.MAX_VALUE) {
                return parseDouble;
            }
            AbstractC4694c.o(abstractC5355a, Double.valueOf(parseDouble));
            throw null;
        } catch (IllegalArgumentException unused) {
            AbstractC5355a.r(abstractC5355a, Rh.C.i('\'', "Failed to parse type 'double' for input '", l10), 0, null, 6);
            throw null;
        }
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final boolean w() {
        boolean z5;
        boolean z6;
        AbstractC5355a abstractC5355a = this.f58568d;
        int z10 = abstractC5355a.z();
        if (z10 == abstractC5355a.t().length()) {
            AbstractC5355a.r(abstractC5355a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC5355a.t().charAt(z10) == '\"') {
            z10++;
            z5 = true;
        } else {
            z5 = false;
        }
        int y6 = abstractC5355a.y(z10);
        if (y6 >= abstractC5355a.t().length() || y6 == -1) {
            AbstractC5355a.r(abstractC5355a, "EOF", 0, null, 6);
            throw null;
        }
        int i10 = y6 + 1;
        int charAt = abstractC5355a.t().charAt(y6) | ' ';
        if (charAt == 102) {
            abstractC5355a.d(i10, "alse");
            z6 = false;
        } else {
            if (charAt != 116) {
                AbstractC5355a.r(abstractC5355a, "Expected valid boolean literal prefix, but had '" + abstractC5355a.l() + '\'', 0, null, 6);
                throw null;
            }
            abstractC5355a.d(i10, "rue");
            z6 = true;
        }
        if (!z5) {
            return z6;
        }
        if (abstractC5355a.f58595a == abstractC5355a.t().length()) {
            AbstractC5355a.r(abstractC5355a, "EOF", 0, null, 6);
            throw null;
        }
        if (abstractC5355a.t().charAt(abstractC5355a.f58595a) == '\"') {
            abstractC5355a.f58595a++;
            return z6;
        }
        AbstractC5355a.r(abstractC5355a, "Expected closing quotation mark", 0, null, 6);
        throw null;
    }

    @Override // androidx.room.I, kotlinx.serialization.encoding.Decoder
    public final char x() {
        AbstractC5355a abstractC5355a = this.f58568d;
        String l10 = abstractC5355a.l();
        if (l10.length() == 1) {
            return l10.charAt(0);
        }
        AbstractC5355a.r(abstractC5355a, Rh.C.i('\'', "Expected single char, but got '", l10), 0, null, 6);
        throw null;
    }
}
