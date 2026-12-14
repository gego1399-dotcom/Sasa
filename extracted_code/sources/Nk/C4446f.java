package nk;

import Qk.AbstractC0722c;
import Qk.AbstractC0744z;
import Qk.U;
import ak.InterfaceC1170N;
import ak.InterfaceC1173Q;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import bk.InterfaceC1530b;
import dc.C2914i0;
import dk.S;
import gk.AbstractC3410e;
import gk.C3403C;
import gk.C3411f;
import gk.C3413h;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import jk.AbstractC3960B;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import mk.C4327a;
import qk.InterfaceC4668a;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: nk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4446f implements InterfaceC1530b, lk.g {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ Rj.x[] f53227h;

    /* renamed from: a, reason: collision with root package name */
    public final Km.f f53228a;

    /* renamed from: b, reason: collision with root package name */
    public final C3411f f53229b;

    /* renamed from: c, reason: collision with root package name */
    public final Pk.h f53230c;

    /* renamed from: d, reason: collision with root package name */
    public final Pk.i f53231d;

    /* renamed from: e, reason: collision with root package name */
    public final fk.g f53232e;

    /* renamed from: f, reason: collision with root package name */
    public final Pk.i f53233f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f53234g;

    static {
        kotlin.jvm.internal.x xVar = kotlin.jvm.internal.w.f50902a;
        f53227h = new Rj.x[]{xVar.h(new kotlin.jvm.internal.p(xVar.b(C4446f.class), "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(C4446f.class), "type", "getType()Lorg/jetbrains/kotlin/types/SimpleType;")), xVar.h(new kotlin.jvm.internal.p(xVar.b(C4446f.class), "allValueArguments", "getAllValueArguments()Ljava/util/Map;"))};
    }

    public C4446f(Km.f c2, C3411f javaAnnotation, boolean z5) {
        Intrinsics.d(c2, "c");
        Intrinsics.d(javaAnnotation, "javaAnnotation");
        this.f53228a = c2;
        this.f53229b = javaAnnotation;
        C4327a c4327a = (C4327a) c2.f9360b;
        Pk.o oVar = c4327a.f52081a;
        C4445e c4445e = new C4445e(this, 1);
        Pk.l lVar = (Pk.l) oVar;
        lVar.getClass();
        this.f53230c = new Pk.h(lVar, c4445e);
        this.f53231d = ((Pk.l) oVar).b(new C4445e(this, 2));
        this.f53232e = c4327a.f52090j.c(javaAnnotation);
        this.f53233f = ((Pk.l) oVar).b(new C4445e(this, 0));
        this.f53234g = z5;
    }

    @Override // bk.InterfaceC1530b
    public final Map a() {
        return (Map) io.sentry.config.a.M(this.f53233f, f53227h[2]);
    }

    @Override // bk.InterfaceC1530b
    public final InterfaceC1170N b() {
        return this.f53232e;
    }

    @Override // bk.InterfaceC1530b
    public final C5432c c() {
        Rj.x p10 = f53227h[0];
        Pk.h hVar = this.f53230c;
        Intrinsics.d(hVar, "<this>");
        Intrinsics.d(p10, "p");
        return (C5432c) hVar.invoke();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Ek.g d(InterfaceC4668a interfaceC4668a) {
        AbstractC0744z h6;
        int collectionSizeOrDefault;
        if (interfaceC4668a instanceof gk.y) {
            return Ek.h.b(null, ((gk.y) interfaceC4668a).f45520b);
        }
        if (interfaceC4668a instanceof gk.w) {
            Enum r7 = ((gk.w) interfaceC4668a).f45518b;
            Class<?> enumClass = r7.getClass();
            if (!enumClass.isEnum()) {
                enumClass = enumClass.getEnclosingClass();
            }
            Intrinsics.c(enumClass, "enumClass");
            return new Ek.i(AbstractC3410e.a(enumClass), C5435f.e(r7.name()));
        }
        boolean z5 = interfaceC4668a instanceof gk.i;
        Km.f fVar = this.f53228a;
        if (z5) {
            gk.i iVar = (gk.i) interfaceC4668a;
            C5435f c5435f = iVar.f45500a;
            if (c5435f == null) {
                c5435f = AbstractC3960B.f50158b;
            }
            Intrinsics.c(c5435f, "argument.name ?: DEFAULT_ANNOTATION_MEMBER_NAME");
            ArrayList a2 = iVar.a();
            Qk.F type = (Qk.F) io.sentry.config.a.M(this.f53231d, f53227h[1]);
            Intrinsics.c(type, "type");
            if (!AbstractC0722c.j(type)) {
                InterfaceC1186e d7 = Gk.e.d(this);
                Intrinsics.checkNotNull(d7);
                S E10 = kotlin.jvm.internal.j.E(c5435f, d7);
                if (E10 == null || (h6 = E10.getType()) == null) {
                    h6 = ((C4327a) fVar.f9360b).f52093o.i().h(Sk.i.c(Sk.h.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]));
                }
                collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(a2, 10);
                ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                Iterator it = a2.iterator();
                while (it.hasNext()) {
                    Ek.g d8 = d((InterfaceC4668a) it.next());
                    if (d8 == null) {
                        d8 = new Ek.u(null);
                    }
                    arrayList.add(d8);
                }
                return new Ek.x(arrayList, h6);
            }
        } else {
            if (interfaceC4668a instanceof C3413h) {
                return new Ek.a((Object) new C4446f(fVar, new C3411f(((C3413h) interfaceC4668a).f45501b), false));
            }
            if (interfaceC4668a instanceof gk.s) {
                Class cls = ((gk.s) interfaceC4668a).f45514b;
                AbstractC0744z v10 = ((C2914i0) fVar.f9364f).v(cls.isPrimitive() ? new C3403C(cls) : ((cls instanceof GenericArrayType) || cls.isArray()) ? new gk.j(cls) : cls instanceof WildcardType ? new gk.H((WildcardType) cls) : new gk.t(cls), com.bumptech.glide.c.M(2, false, null, 7));
                if (!AbstractC0722c.j(v10)) {
                    AbstractC0744z abstractC0744z = v10;
                    int i10 = 0;
                    while (Xj.h.x(abstractC0744z)) {
                        abstractC0744z = ((U) CollectionsKt.r0(abstractC0744z.t())).b();
                        Intrinsics.c(abstractC0744z, "type.arguments.single().type");
                        i10++;
                    }
                    InterfaceC1188g j10 = abstractC0744z.x().j();
                    if (j10 instanceof InterfaceC1186e) {
                        C5431b f6 = Gk.e.f(j10);
                        return f6 == null ? new Ek.s(new Ek.p(v10)) : new Ek.s(f6, i10);
                    }
                    if (j10 instanceof InterfaceC1173Q) {
                        return new Ek.s(C5431b.j(Xj.m.f18451a.g()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // bk.InterfaceC1530b
    public final AbstractC0744z getType() {
        return (Qk.F) io.sentry.config.a.M(this.f53231d, f53227h[1]);
    }

    public final String toString() {
        return Bk.o.f2113a.x(this, null);
    }
}
