package Ok;

import ak.C1197p;
import ak.InterfaceC1184c;
import dk.AbstractC3023t;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class f extends Ck.n {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f11491b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractCollection f11492c;

    public /* synthetic */ f(AbstractCollection abstractCollection, int i10) {
        this.f11491b = i10;
        this.f11492c = abstractCollection;
    }

    public static /* synthetic */ void a(int i10) {
        Object[] objArr = new Object[3];
        if (i10 == 1) {
            objArr[0] = "fromSuper";
        } else if (i10 != 2) {
            objArr[0] = "fakeOverride";
        } else {
            objArr[0] = "fromCurrent";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope$4";
        if (i10 == 1 || i10 == 2) {
            objArr[2] = "conflict";
        } else {
            objArr[2] = "addFakeOverride";
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    @Override // Ck.n
    public final void b(InterfaceC1184c fakeOverride) {
        switch (this.f11491b) {
            case 0:
                Intrinsics.d(fakeOverride, "fakeOverride");
                Ck.m.r(fakeOverride, null);
                ((ArrayList) this.f11492c).add(fakeOverride);
                return;
            default:
                if (fakeOverride == null) {
                    a(0);
                    throw null;
                }
                Ck.m.r(fakeOverride, null);
                ((LinkedHashSet) this.f11492c).add(fakeOverride);
                return;
        }
    }

    @Override // Ck.n
    public final void d(InterfaceC1184c interfaceC1184c, InterfaceC1184c fromCurrent) {
        switch (this.f11491b) {
            case 0:
                Intrinsics.d(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof AbstractC3023t) {
                    ((AbstractC3023t) fromCurrent).k3(C1197p.f20051a, interfaceC1184c);
                    return;
                }
                return;
            default:
                if (fromCurrent != null) {
                    return;
                }
                a(2);
                throw null;
        }
    }
}
