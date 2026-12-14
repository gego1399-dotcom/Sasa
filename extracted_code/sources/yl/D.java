package yl;

import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import wl.C0;
import wl.F0;
import wl.I0;
import wl.L0;

/* loaded from: classes4.dex */
public abstract class D {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f58583a = ArraysKt.o0(new SerialDescriptor[]{F0.f57146b, I0.f57154b, C0.f57138b, L0.f57163b});

    public static final boolean a(SerialDescriptor serialDescriptor) {
        Intrinsics.d(serialDescriptor, "<this>");
        return serialDescriptor.isInline() && Intrinsics.areEqual(serialDescriptor, xl.o.f57813a);
    }

    public static final boolean b(SerialDescriptor serialDescriptor) {
        Intrinsics.d(serialDescriptor, "<this>");
        return serialDescriptor.isInline() && f58583a.contains(serialDescriptor);
    }
}
