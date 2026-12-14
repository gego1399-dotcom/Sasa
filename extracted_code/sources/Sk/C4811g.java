package sk;

import Ak.C0119p;
import gk.AbstractC3410e;
import h1.AbstractC3533l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import r2.AbstractC4687a;
import tk.EnumC4889a;
import uk.C;
import zk.C5431b;
import zk.C5432c;
import zk.C5435f;

/* renamed from: sk.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4811g implements Ok.k {

    /* renamed from: a, reason: collision with root package name */
    public final Hk.b f54922a;

    /* renamed from: b, reason: collision with root package name */
    public final Hk.b f54923b;

    /* renamed from: c, reason: collision with root package name */
    public final fk.c f54924c;

    public C4811g(fk.c kotlinClass, C packageProto, yk.g nameResolver, int i10) {
        Intrinsics.d(kotlinClass, "kotlinClass");
        Intrinsics.d(packageProto, "packageProto");
        Intrinsics.d(nameResolver, "nameResolver");
        AbstractC3533l.p(i10, "abiStability");
        Hk.b b7 = Hk.b.b(AbstractC3410e.a(kotlinClass.f44780a));
        Ml.g gVar = kotlinClass.f44781b;
        Hk.b bVar = null;
        String str = ((EnumC4889a) gVar.f10458c) != EnumC4889a.MULTIFILE_CLASS_PART ? null : (String) gVar.f10463h;
        if (str != null && str.length() > 0) {
            bVar = Hk.b.d(str);
        }
        this.f54922a = b7;
        this.f54923b = bVar;
        this.f54924c = kotlinClass;
        C0119p packageModuleName = xk.k.m;
        Intrinsics.c(packageModuleName, "packageModuleName");
        Integer num = (Integer) AbstractC4687a.f(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    public final C5431b a() {
        C5432c c5432c;
        Hk.b bVar = this.f54922a;
        String str = bVar.f6682a;
        int lastIndexOf = str.lastIndexOf("/");
        if (lastIndexOf == -1) {
            c5432c = C5432c.f59205c;
            if (c5432c == null) {
                Hk.b.a(7);
                throw null;
            }
        } else {
            c5432c = new C5432c(str.substring(0, lastIndexOf).replace('/', '.'));
        }
        String e10 = bVar.e();
        Intrinsics.c(e10, "className.internalName");
        return new C5431b(c5432c, C5435f.e(StringsKt.Y1('/', e10, e10)));
    }

    @Override // Ok.k
    public final String f() {
        return "Class '" + a().b().b() + '\'';
    }

    public final String toString() {
        return C4811g.class.getSimpleName() + ": " + this.f54922a;
    }
}
