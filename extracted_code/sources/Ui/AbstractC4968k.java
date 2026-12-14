package ui;

import Rj.InterfaceC0848d;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ug.n0;
import v6.C5027a;
import vi.C5066c;

/* renamed from: ui.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4968k {

    /* renamed from: a, reason: collision with root package name */
    public static final Mi.a f55912a;

    /* renamed from: b, reason: collision with root package name */
    public static final Mi.a f55913b;

    /* renamed from: c, reason: collision with root package name */
    public static final Lazy f55914c;

    /* renamed from: d, reason: collision with root package name */
    public static final C5066c f55915d;

    static {
        Rj.y yVar;
        InterfaceC0848d b7 = kotlin.jvm.internal.w.f50902a.b(Unit.class);
        Rj.y yVar2 = null;
        try {
            yVar = kotlin.jvm.internal.w.a(Unit.class);
        } catch (Throwable unused) {
            yVar = null;
        }
        f55912a = new Mi.a("SkipSaveBody", new Qi.a(b7, yVar));
        InterfaceC0848d b8 = kotlin.jvm.internal.w.f50902a.b(Unit.class);
        try {
            yVar2 = kotlin.jvm.internal.w.a(Unit.class);
        } catch (Throwable unused2) {
        }
        f55913b = new Mi.a("ResponseBodySaved", new Qi.a(b8, yVar2));
        f55914c = LazyKt.lazy(new t6.e(19));
        f55915d = q1.z.b("SaveBody", new C5027a(9), new n0(9));
        q1.z.b("DoubleReceivePlugin", C4967j.f55911a, new n0(10));
    }

    public static final Am.b a() {
        return (Am.b) f55914c.getValue();
    }

    public static final boolean b(Ci.c cVar) {
        Intrinsics.d(cVar, "<this>");
        return cVar.b().getAttributes().b(f55913b);
    }
}
