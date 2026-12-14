package Mk;

import ak.InterfaceC1170N;
import kotlin.jvm.internal.Intrinsics;
import uk.C4991j;
import uk.EnumC4990i;
import wk.AbstractC5125d;
import wk.InterfaceC5126e;
import zk.C5431b;
import zk.C5432c;

/* loaded from: classes4.dex */
public final class t extends v {

    /* renamed from: e, reason: collision with root package name */
    public final C4991j f10421e;

    /* renamed from: f, reason: collision with root package name */
    public final t f10422f;

    /* renamed from: g, reason: collision with root package name */
    public final C5431b f10423g;

    /* renamed from: h, reason: collision with root package name */
    public final EnumC4990i f10424h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f10425i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(C4991j classProto, InterfaceC5126e nameResolver, I3.k typeTable, InterfaceC1170N interfaceC1170N, t tVar) {
        super(nameResolver, typeTable, interfaceC1170N, 0);
        Intrinsics.d(classProto, "classProto");
        Intrinsics.d(nameResolver, "nameResolver");
        Intrinsics.d(typeTable, "typeTable");
        this.f10421e = classProto;
        this.f10422f = tVar;
        this.f10423g = jc.g.w(nameResolver, classProto.f56309e);
        EnumC4990i enumC4990i = (EnumC4990i) AbstractC5125d.f57108f.e(classProto.f56308d);
        this.f10424h = enumC4990i == null ? EnumC4990i.CLASS : enumC4990i;
        this.f10425i = AbstractC5125d.f57109g.e(classProto.f56308d).booleanValue();
    }

    @Override // Mk.v
    public final C5432c a() {
        return this.f10423g.b();
    }
}
