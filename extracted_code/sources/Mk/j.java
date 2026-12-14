package Mk;

import Qk.AbstractC0744z;
import Qk.F;
import ak.InterfaceC1184c;
import ak.InterfaceC1186e;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import uk.EnumC4980A;
import uk.Q;

/* loaded from: classes4.dex */
public final class j implements m, l {

    /* renamed from: b, reason: collision with root package name */
    public static final j f10390b = new j();

    /* renamed from: c, reason: collision with root package name */
    public static final j f10391c = new j();

    /* renamed from: d, reason: collision with root package name */
    public static final j f10392d = new j();

    public static int d(EnumC4980A enumC4980A) {
        int i10 = enumC4980A == null ? -1 : w.f10431a[enumC4980A.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return 3;
            }
            if (i10 == 3) {
                return 4;
            }
            if (i10 == 4) {
                return 2;
            }
        }
        return 1;
    }

    @Override // Mk.l
    public void a(InterfaceC1186e interfaceC1186e, ArrayList arrayList) {
    }

    @Override // Mk.l
    public void b(InterfaceC1184c interfaceC1184c) {
        if (interfaceC1184c == null) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "descriptor", "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1", "reportCannotInferVisibility"));
        }
    }

    @Override // Mk.m
    public AbstractC0744z c(Q proto, String flexibleId, F lowerBound, F upperBound) {
        Intrinsics.d(proto, "proto");
        Intrinsics.d(flexibleId, "flexibleId");
        Intrinsics.d(lowerBound, "lowerBound");
        Intrinsics.d(upperBound, "upperBound");
        throw new IllegalArgumentException("This method should not be used.");
    }
}
