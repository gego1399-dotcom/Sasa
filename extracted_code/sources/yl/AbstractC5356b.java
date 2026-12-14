package yl;

import com.adjust.sdk.Constants;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import nc.C4417u;
import pi.AbstractC4599j;
import pj.AbstractC4600a;
import r3.AbstractC4694c;
import sl.InterfaceC4815a;
import vl.InterfaceC5072a;
import wl.AbstractC5140b;
import wl.C5137J;
import wl.C5165n0;
import xl.AbstractC5231E;
import xl.AbstractC5236d;
import xl.C5227A;
import xl.C5238f;

/* renamed from: yl.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC5356b implements xl.l, Decoder, InterfaceC5072a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f58599a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f58600b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC5236d f58601c;

    /* renamed from: d, reason: collision with root package name */
    public final String f58602d;

    /* renamed from: e, reason: collision with root package name */
    public final xl.k f58603e;

    public AbstractC5356b(AbstractC5236d abstractC5236d, String str) {
        this.f58601c = abstractC5236d;
        this.f58602d = str;
        this.f58603e = abstractC5236d.f57786a;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Object A(InterfaceC4815a deserializer) {
        Intrinsics.d(deserializer, "deserializer");
        if (!(deserializer instanceof AbstractC5140b)) {
            return deserializer.deserialize(this);
        }
        AbstractC5236d abstractC5236d = this.f58601c;
        xl.k kVar = abstractC5236d.f57786a;
        AbstractC5140b abstractC5140b = (AbstractC5140b) deserializer;
        String e10 = AbstractC4599j.e(abstractC5140b.getDescriptor(), abstractC5236d);
        xl.n q5 = q();
        String h6 = abstractC5140b.getDescriptor().h();
        if (!(q5 instanceof C5227A)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(C5227A.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(q5.getClass()).v());
            sb2.append(" as the serialized body of ");
            sb2.append(h6);
            sb2.append(" at element: ");
            sb2.append(V());
            throw AbstractC4694c.d(-1, q5.toString(), sb2.toString());
        }
        C5227A c5227a = (C5227A) q5;
        xl.n nVar = (xl.n) c5227a.get(e10);
        String str = null;
        if (nVar != null) {
            AbstractC5231E b7 = xl.o.b(nVar);
            if (!(b7 instanceof xl.x)) {
                str = b7.f();
            }
        }
        try {
            return AbstractC4600a.h(abstractC5236d, e10, c5227a, r0.j.c((AbstractC5140b) deserializer, this, str));
        } catch (sl.h e11) {
            String message = e11.getMessage();
            Intrinsics.checkNotNull(message);
            throw AbstractC4694c.d(-1, c5227a.toString(), message);
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final String B() {
        return Q(U());
    }

    @Override // vl.InterfaceC5072a
    public final boolean C(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return v(S(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public boolean D() {
        return !(q() instanceof xl.x);
    }

    @Override // vl.InterfaceC5072a
    public final Object E(SerialDescriptor descriptor, int i10, InterfaceC4815a deserializer, Object obj) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(deserializer, "deserializer");
        this.f58599a.add(S(descriptor, i10));
        Object u = (deserializer.getDescriptor().b() || D()) ? u(deserializer) : null;
        if (!this.f58600b) {
            U();
        }
        this.f58600b = false;
        return u;
    }

    @Override // vl.InterfaceC5072a
    public final double F(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return K(S(descriptor, i10));
    }

    @Override // vl.InterfaceC5072a
    public final Object G(SerialDescriptor descriptor, int i10, InterfaceC4815a deserializer, Object obj) {
        Intrinsics.d(descriptor, "descriptor");
        Intrinsics.d(deserializer, "deserializer");
        this.f58599a.add(S(descriptor, i10));
        Object u = u(deserializer);
        if (!this.f58600b) {
            U();
        }
        this.f58600b = false;
        return u;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final byte H() {
        return z(U());
    }

    @Override // vl.InterfaceC5072a
    public final byte I(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return z(S(descriptor, i10));
    }

    public final char J(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (!(o3 instanceof AbstractC5231E)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(AbstractC5231E.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(o3.getClass()).v());
            sb2.append(" as the serialized body of char at element: ");
            sb2.append(W(tag));
            throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
        }
        AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
        try {
            String f6 = abstractC5231E.f();
            Intrinsics.d(f6, "<this>");
            int length = f6.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return f6.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            X(abstractC5231E, "char", tag);
            throw null;
        }
    }

    public final double K(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (o3 instanceof AbstractC5231E) {
            AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
            try {
                C5137J c5137j = xl.o.f57813a;
                double parseDouble = Double.parseDouble(abstractC5231E.f());
                if (this.f58601c.f57786a.f57810i || Math.abs(parseDouble) <= Double.MAX_VALUE) {
                    return parseDouble;
                }
                throw AbstractC4694c.a(Double.valueOf(parseDouble), tag, q().toString());
            } catch (IllegalArgumentException unused) {
                X(abstractC5231E, "double", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        sb2.append(xVar.b(AbstractC5231E.class).v());
        sb2.append(", but had ");
        sb2.append(xVar.b(o3.getClass()).v());
        sb2.append(" as the serialized body of double at element: ");
        sb2.append(W(tag));
        throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
    }

    public final float L(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (o3 instanceof AbstractC5231E) {
            AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
            try {
                C5137J c5137j = xl.o.f57813a;
                float parseFloat = Float.parseFloat(abstractC5231E.f());
                if (this.f58601c.f57786a.f57810i || Math.abs(parseFloat) <= Float.MAX_VALUE) {
                    return parseFloat;
                }
                throw AbstractC4694c.a(Float.valueOf(parseFloat), tag, q().toString());
            } catch (IllegalArgumentException unused) {
                X(abstractC5231E, "float", tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        sb2.append(xVar.b(AbstractC5231E.class).v());
        sb2.append(", but had ");
        sb2.append(xVar.b(o3.getClass()).v());
        sb2.append(" as the serialized body of float at element: ");
        sb2.append(W(tag));
        throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
    }

    public final Decoder M(Object obj, SerialDescriptor inlineDescriptor) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        Intrinsics.d(inlineDescriptor, "inlineDescriptor");
        if (!D.b(inlineDescriptor)) {
            this.f58599a.add(tag);
            return this;
        }
        xl.n o3 = o(tag);
        String h6 = inlineDescriptor.h();
        if (o3 instanceof AbstractC5231E) {
            String source = ((AbstractC5231E) o3).f();
            AbstractC5236d json = this.f58601c;
            Intrinsics.d(json, "json");
            Intrinsics.d(source, "source");
            return new l(new E(source), json);
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        sb2.append(xVar.b(AbstractC5231E.class).v());
        sb2.append(", but had ");
        sb2.append(xVar.b(o3.getClass()).v());
        sb2.append(" as the serialized body of ");
        sb2.append(h6);
        sb2.append(" at element: ");
        sb2.append(W(tag));
        throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
    }

    public final int N(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (!(o3 instanceof AbstractC5231E)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(AbstractC5231E.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(o3.getClass()).v());
            sb2.append(" as the serialized body of int at element: ");
            sb2.append(W(tag));
            throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
        }
        AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
        try {
            long c2 = xl.o.c(abstractC5231E);
            Integer valueOf = (-2147483648L > c2 || c2 > 2147483647L) ? null : Integer.valueOf((int) c2);
            if (valueOf != null) {
                return valueOf.intValue();
            }
            X(abstractC5231E, "int", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(abstractC5231E, "int", tag);
            throw null;
        }
    }

    public final long O(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (o3 instanceof AbstractC5231E) {
            AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
            try {
                return xl.o.c(abstractC5231E);
            } catch (IllegalArgumentException unused) {
                X(abstractC5231E, Constants.LONG, tag);
                throw null;
            }
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        sb2.append(xVar.b(AbstractC5231E.class).v());
        sb2.append(", but had ");
        sb2.append(xVar.b(o3.getClass()).v());
        sb2.append(" as the serialized body of long at element: ");
        sb2.append(W(tag));
        throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
    }

    public final short P(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (!(o3 instanceof AbstractC5231E)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(AbstractC5231E.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(o3.getClass()).v());
            sb2.append(" as the serialized body of short at element: ");
            sb2.append(W(tag));
            throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
        }
        AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
        try {
            long c2 = xl.o.c(abstractC5231E);
            Short valueOf = (-32768 > c2 || c2 > 32767) ? null : Short.valueOf((short) c2);
            if (valueOf != null) {
                return valueOf.shortValue();
            }
            X(abstractC5231E, "short", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(abstractC5231E, "short", tag);
            throw null;
        }
    }

    public final String Q(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (!(o3 instanceof AbstractC5231E)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(AbstractC5231E.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(o3.getClass()).v());
            sb2.append(" as the serialized body of string at element: ");
            sb2.append(W(tag));
            throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
        }
        AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
        if (!(abstractC5231E instanceof xl.t)) {
            StringBuilder v10 = Rh.C.v("Expected string value for a non-null key '", tag, "', got null literal instead at element: ");
            v10.append(W(tag));
            throw AbstractC4694c.d(-1, q().toString(), v10.toString());
        }
        xl.t tVar = (xl.t) abstractC5231E;
        if (tVar.f57817a || this.f58601c.f57786a.f57804c) {
            return tVar.f57818b;
        }
        StringBuilder v11 = Rh.C.v("String literal for key '", tag, "' should be quoted at element: ");
        v11.append(W(tag));
        v11.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw AbstractC4694c.d(-1, q().toString(), v11.toString());
    }

    public String R(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return descriptor.e(i10);
    }

    public final String S(SerialDescriptor serialDescriptor, int i10) {
        Intrinsics.d(serialDescriptor, "<this>");
        String nestedName = R(serialDescriptor, i10);
        Intrinsics.d(nestedName, "nestedName");
        return nestedName;
    }

    public abstract xl.n T();

    public final Object U() {
        ArrayList arrayList = this.f58599a;
        Object remove = arrayList.remove(CollectionsKt.O(arrayList));
        this.f58600b = true;
        return remove;
    }

    public final String V() {
        ArrayList arrayList = this.f58599a;
        return arrayList.isEmpty() ? "$" : CollectionsKt.T(arrayList, ".", "$.", null, null, 60);
    }

    public final String W(String currentTag) {
        Intrinsics.d(currentTag, "currentTag");
        return V() + '.' + currentTag;
    }

    public final void X(AbstractC5231E abstractC5231E, String str, String str2) {
        throw AbstractC4694c.d(-1, q().toString(), "Failed to parse literal '" + abstractC5231E + "' as " + (kotlin.text.p.m1(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + W(str2));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public InterfaceC5072a a(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        xl.n q5 = q();
        P4.y l10 = descriptor.l();
        boolean areEqual = Intrinsics.areEqual(l10, ul.k.f56474l);
        AbstractC5236d abstractC5236d = this.f58601c;
        if (areEqual || (l10 instanceof ul.d)) {
            String h6 = descriptor.h();
            if (q5 instanceof C5238f) {
                return new w(abstractC5236d, (C5238f) q5);
            }
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(C5238f.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(q5.getClass()).v());
            sb2.append(" as the serialized body of ");
            sb2.append(h6);
            sb2.append(" at element: ");
            sb2.append(V());
            throw AbstractC4694c.d(-1, q5.toString(), sb2.toString());
        }
        if (!Intrinsics.areEqual(l10, ul.k.m)) {
            String h10 = descriptor.h();
            if (q5 instanceof C5227A) {
                return new v(abstractC5236d, (C5227A) q5, this.f58602d, 8);
            }
            StringBuilder sb3 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar2 = kotlin.jvm.internal.w.f50902a;
            sb3.append(xVar2.b(C5227A.class).v());
            sb3.append(", but had ");
            sb3.append(xVar2.b(q5.getClass()).v());
            sb3.append(" as the serialized body of ");
            sb3.append(h10);
            sb3.append(" at element: ");
            sb3.append(V());
            throw AbstractC4694c.d(-1, q5.toString(), sb3.toString());
        }
        SerialDescriptor a2 = s.a(descriptor.g(0), abstractC5236d.f57787b);
        P4.y l11 = a2.l();
        if ((l11 instanceof ul.g) || Intrinsics.areEqual(l11, ul.j.f56472k)) {
            String h11 = descriptor.h();
            if (q5 instanceof C5227A) {
                return new x(abstractC5236d, (C5227A) q5);
            }
            StringBuilder sb4 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar3 = kotlin.jvm.internal.w.f50902a;
            sb4.append(xVar3.b(C5227A.class).v());
            sb4.append(", but had ");
            sb4.append(xVar3.b(q5.getClass()).v());
            sb4.append(" as the serialized body of ");
            sb4.append(h11);
            sb4.append(" at element: ");
            sb4.append(V());
            throw AbstractC4694c.d(-1, q5.toString(), sb4.toString());
        }
        if (!abstractC5236d.f57786a.f57805d) {
            throw AbstractC4694c.c(a2);
        }
        String h12 = descriptor.h();
        if (q5 instanceof C5238f) {
            return new w(abstractC5236d, (C5238f) q5);
        }
        StringBuilder sb5 = new StringBuilder("Expected ");
        kotlin.jvm.internal.x xVar4 = kotlin.jvm.internal.w.f50902a;
        sb5.append(xVar4.b(C5238f.class).v());
        sb5.append(", but had ");
        sb5.append(xVar4.b(q5.getClass()).v());
        sb5.append(" as the serialized body of ");
        sb5.append(h12);
        sb5.append(" at element: ");
        sb5.append(V());
        throw AbstractC4694c.d(-1, q5.toString(), sb5.toString());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int b(SerialDescriptor enumDescriptor) {
        Intrinsics.d(enumDescriptor, "enumDescriptor");
        String tag = (String) U();
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        String h6 = enumDescriptor.h();
        if (o3 instanceof AbstractC5231E) {
            return s.d(enumDescriptor, this.f58601c, ((AbstractC5231E) o3).f(), "");
        }
        StringBuilder sb2 = new StringBuilder("Expected ");
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        sb2.append(xVar.b(AbstractC5231E.class).v());
        sb2.append(", but had ");
        sb2.append(xVar.b(o3.getClass()).v());
        sb2.append(" as the serialized body of ");
        sb2.append(h6);
        sb2.append(" at element: ");
        sb2.append(W(tag));
        throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
    }

    @Override // vl.InterfaceC5072a
    public void c(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
    }

    @Override // vl.InterfaceC5072a
    public final C4417u d() {
        return this.f58601c.f57787b;
    }

    @Override // vl.InterfaceC5072a
    public final long e(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return O(S(descriptor, i10));
    }

    @Override // vl.InterfaceC5072a
    public final short f(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return P(S(descriptor, i10));
    }

    @Override // xl.l
    public final xl.n g() {
        return q();
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final int h() {
        return N(U());
    }

    @Override // vl.InterfaceC5072a
    public final int i(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return N(S(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final long j() {
        return O(U());
    }

    @Override // vl.InterfaceC5072a
    public final String k(SerialDescriptor descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return Q(S(descriptor, i10));
    }

    @Override // vl.InterfaceC5072a
    public final float m(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return L(S(descriptor, i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final Decoder n(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        if (CollectionsKt.W(this.f58599a) != null) {
            return M(U(), descriptor);
        }
        return new u(this.f58601c, T(), this.f58602d).n(descriptor);
    }

    public abstract xl.n o(String str);

    @Override // kotlinx.serialization.encoding.Decoder
    public final short p() {
        return P(U());
    }

    public final xl.n q() {
        xl.n o3;
        String str = (String) CollectionsKt.W(this.f58599a);
        return (str == null || (o3 = o(str)) == null) ? T() : o3;
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final float r() {
        return L(U());
    }

    @Override // vl.InterfaceC5072a
    public final Decoder s(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return M(S(descriptor, i10), descriptor.g(i10));
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final double t() {
        return K(U());
    }

    public final Object u(InterfaceC4815a deserializer) {
        Intrinsics.d(deserializer, "deserializer");
        return A(deserializer);
    }

    public final boolean v(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (!(o3 instanceof AbstractC5231E)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(AbstractC5231E.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(o3.getClass()).v());
            sb2.append(" as the serialized body of boolean at element: ");
            sb2.append(W(tag));
            throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
        }
        AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
        try {
            C5137J c5137j = xl.o.f57813a;
            String f6 = abstractC5231E.f();
            String[] strArr = F.f58585a;
            Intrinsics.d(f6, "<this>");
            Boolean bool = f6.equalsIgnoreCase("true") ? Boolean.TRUE : f6.equalsIgnoreCase("false") ? Boolean.FALSE : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            X(abstractC5231E, "boolean", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(abstractC5231E, "boolean", tag);
            throw null;
        }
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final boolean w() {
        return v(U());
    }

    @Override // kotlinx.serialization.encoding.Decoder
    public final char x() {
        return J(U());
    }

    @Override // vl.InterfaceC5072a
    public final char y(C5165n0 descriptor, int i10) {
        Intrinsics.d(descriptor, "descriptor");
        return J(S(descriptor, i10));
    }

    public final byte z(Object obj) {
        String tag = (String) obj;
        Intrinsics.d(tag, "tag");
        xl.n o3 = o(tag);
        if (!(o3 instanceof AbstractC5231E)) {
            StringBuilder sb2 = new StringBuilder("Expected ");
            kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
            sb2.append(xVar.b(AbstractC5231E.class).v());
            sb2.append(", but had ");
            sb2.append(xVar.b(o3.getClass()).v());
            sb2.append(" as the serialized body of byte at element: ");
            sb2.append(W(tag));
            throw AbstractC4694c.d(-1, o3.toString(), sb2.toString());
        }
        AbstractC5231E abstractC5231E = (AbstractC5231E) o3;
        try {
            long c2 = xl.o.c(abstractC5231E);
            Byte valueOf = (-128 > c2 || c2 > 127) ? null : Byte.valueOf((byte) c2);
            if (valueOf != null) {
                return valueOf.byteValue();
            }
            X(abstractC5231E, "byte", tag);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(abstractC5231E, "byte", tag);
            throw null;
        }
    }
}
