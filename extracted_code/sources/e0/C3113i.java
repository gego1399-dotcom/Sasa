package e0;

import I.AbstractC0467j;
import I.C0460c;
import I.InterfaceC0466i;
import Q0.AbstractC0697c;
import Q0.C0707m;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import q1.C4631c;

/* renamed from: e0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3113i implements Q0.M {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m1 f43613a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0466i f43614b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f43615c;

    public C3113i(m1 m1Var, InterfaceC0466i interfaceC0466i, int i10) {
        C0460c c0460c = AbstractC0467j.f6825a;
        this.f43613a = m1Var;
        this.f43614b = interfaceC0466i;
        this.f43615c = i10;
    }

    @Override // Q0.M
    public final Q0.N f(Q0.O o3, List list, long j10) {
        int h6;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q0.L l10 = (Q0.L) list.get(i10);
            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a(l10), "navigationIcon")) {
                Q0.b0 L10 = l10.L(C4631c.a(j10, 0, 0, 0, 0, 14));
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    Q0.L l11 = (Q0.L) list.get(i11);
                    if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a(l11), "actionIcons")) {
                        Q0.b0 L11 = l11.L(C4631c.a(j10, 0, 0, 0, 0, 14));
                        if (C4631c.h(j10) == Integer.MAX_VALUE) {
                            h6 = C4631c.h(j10);
                        } else {
                            h6 = (C4631c.h(j10) - L10.f12597a) - L11.f12597a;
                            if (h6 < 0) {
                                h6 = 0;
                            }
                        }
                        int i12 = h6;
                        int size3 = list.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            Q0.L l12 = (Q0.L) list.get(i13);
                            if (Intrinsics.areEqual(androidx.compose.ui.layout.a.a(l12), "title")) {
                                Q0.b0 L12 = l12.L(C4631c.a(j10, 0, i12, 0, 0, 12));
                                C0707m c0707m = AbstractC0697c.f12603b;
                                int V10 = L12.V(c0707m) != Integer.MIN_VALUE ? L12.V(c0707m) : 0;
                                float a2 = this.f43613a.a();
                                int g8 = C4631c.g(j10) == Integer.MAX_VALUE ? C4631c.g(j10) : C4631c.g(j10) + (Float.isNaN(a2) ? 0 : Mj.a.R(a2));
                                int h10 = C4631c.h(j10);
                                C0460c c0460c = AbstractC0467j.f6825a;
                                return o3.Q(h10, g8, kotlin.collections.t.f50853a, new C3110h(L10, g8, L12, j10, L11, o3, this.f43614b, this.f43615c, V10));
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
