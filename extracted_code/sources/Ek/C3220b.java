package ek;

import ak.C1181Z;
import ak.c0;
import ak.d0;
import ak.e0;
import ak.h0;
import ak.i0;
import kotlin.jvm.internal.Intrinsics;
import xj.C5222f;

/* renamed from: ek.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3220b extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3220b f44240c = new C3220b("protected_and_package", true);

    @Override // ak.i0
    public final Integer a(i0 visibility) {
        Intrinsics.d(visibility, "visibility");
        if (Intrinsics.areEqual(this, visibility)) {
            return 0;
        }
        if (visibility == C1181Z.f20022c) {
            return null;
        }
        C5222f c5222f = h0.f20033a;
        return (visibility == c0.f20025c || visibility == d0.f20029c) ? 1 : -1;
    }

    @Override // ak.i0
    public final String b() {
        return "protected/*protected and package*/";
    }

    @Override // ak.i0
    public final i0 c() {
        return e0.f20030c;
    }
}
