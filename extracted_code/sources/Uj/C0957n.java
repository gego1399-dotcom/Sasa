package Uj;

import Ak.C0119p;
import ak.AbstractC1196o;
import ak.InterfaceC1160D;
import ak.InterfaceC1168L;
import ak.InterfaceC1191j;
import jk.AbstractC3959A;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r2.AbstractC4687a;
import sk.C4811g;
import uk.C4991j;
import wk.InterfaceC5126e;
import zk.AbstractC5436g;
import zk.C5435f;

/* renamed from: Uj.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0957n extends Hf.c {

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC1168L f16348c;

    /* renamed from: d, reason: collision with root package name */
    public final uk.G f16349d;

    /* renamed from: e, reason: collision with root package name */
    public final xk.e f16350e;

    /* renamed from: f, reason: collision with root package name */
    public final InterfaceC5126e f16351f;

    /* renamed from: g, reason: collision with root package name */
    public final I3.k f16352g;

    /* renamed from: h, reason: collision with root package name */
    public final String f16353h;

    public C0957n(InterfaceC1168L interfaceC1168L, uk.G proto, xk.e eVar, InterfaceC5126e nameResolver, I3.k typeTable) {
        String str;
        String u;
        Intrinsics.d(proto, "proto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        this.f16348c = interfaceC1168L;
        this.f16349d = proto;
        this.f16350e = eVar;
        this.f16351f = nameResolver;
        this.f16352g = typeTable;
        if ((eVar.f57716b & 4) == 4) {
            u = nameResolver.getString(eVar.f57719e.f57703c).concat(nameResolver.getString(eVar.f57719e.f57704d));
        } else {
            yk.d b7 = yk.h.b(proto, nameResolver, typeTable, true);
            if (b7 == null) {
                throw new r0("No field signature for property: " + interfaceC1168L);
            }
            String str2 = b7.f58551b;
            String str3 = b7.f58552c;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(AbstractC3959A.a(str2));
            InterfaceC1191j j10 = interfaceC1168L.j();
            Intrinsics.c(j10, "descriptor.containingDeclaration");
            if (Intrinsics.areEqual(interfaceC1168L.getVisibility(), AbstractC1196o.f20041d) && (j10 instanceof Ok.j)) {
                C4991j c4991j = ((Ok.j) j10).f11502e;
                C0119p classModuleName = xk.k.f57767i;
                Intrinsics.c(classModuleName, "classModuleName");
                Integer num = (Integer) AbstractC4687a.f(c4991j, classModuleName);
                str = "$".concat(AbstractC5436g.f59217a.d(num != null ? nameResolver.getString(num.intValue()) : "main", "_"));
            } else {
                if (Intrinsics.areEqual(interfaceC1168L.getVisibility(), AbstractC1196o.f20038a) && (j10 instanceof InterfaceC1160D)) {
                    Ok.k kVar = ((Ok.r) interfaceC1168L).f11546E;
                    if (kVar instanceof C4811g) {
                        C4811g c4811g = (C4811g) kVar;
                        if (c4811g.f54923b != null) {
                            StringBuilder sb3 = new StringBuilder("$");
                            String e10 = c4811g.f54922a.e();
                            Intrinsics.c(e10, "className.internalName");
                            sb3.append(C5435f.e(StringsKt.Y1('/', e10, e10)).b());
                            str = sb3.toString();
                        }
                    }
                }
                str = "";
            }
            u = Rh.C.u(sb2, str, "()", str3);
        }
        this.f16353h = u;
    }

    public final InterfaceC1168L Y() {
        return this.f16348c;
    }

    public final InterfaceC5126e Z() {
        return this.f16351f;
    }

    public final uk.G a0() {
        return this.f16349d;
    }

    public final xk.e b0() {
        return this.f16350e;
    }

    public final I3.k c0() {
        return this.f16352g;
    }

    @Override // Hf.c
    public final String o() {
        return this.f16353h;
    }
}
