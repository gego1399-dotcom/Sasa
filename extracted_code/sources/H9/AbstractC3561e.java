package h9;

import am.C1213b;
import am.y;
import d9.C2876h;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p0.h;
import t0.InterfaceC4837r;

/* renamed from: h9.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3561e {

    /* renamed from: a, reason: collision with root package name */
    public static final List f46187a = CollectionsKt.listOf(new Triple((C1213b) W8.b.f17759a.getValue(), (y) W8.d.f17797z.getValue(), (y) W8.d.f17796y.getValue()), new Triple((C1213b) W8.b.f17764f.getValue(), (y) W8.d.f17771B.getValue(), (y) W8.d.f17770A.getValue()), new Triple((C1213b) W8.b.f17763e.getValue(), (y) W8.d.f17773D.getValue(), (y) W8.d.f17772C.getValue()));

    public static final void a(int i10, c9.c designTokens, C2876h resourceProvider, InterfaceC3500o interfaceC3500o, Function0 function0, InterfaceC4837r interfaceC4837r) {
        int i11;
        Intrinsics.d(designTokens, "designTokens");
        Intrinsics.d(resourceProvider, "resourceProvider");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1626265385);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(designTokens) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(resourceProvider) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(function0) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            Zl.b.b(h.d(518330027, new C3558b(interfaceC4837r, designTokens, resourceProvider, function0), c3507s), c3507s, 6);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3559c(interfaceC4837r, designTokens, resourceProvider, function0, i10);
        }
    }
}
