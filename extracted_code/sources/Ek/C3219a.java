package ek;

import ak.c0;
import ak.d0;
import ak.e0;
import ak.h0;
import ak.i0;
import kotlin.jvm.internal.Intrinsics;
import xj.C5222f;

/* renamed from: ek.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3219a extends i0 {

    /* renamed from: c, reason: collision with root package name */
    public static final C3219a f44239c = new C3219a("package", false);

    @Override // ak.i0
    public final Integer a(i0 visibility) {
        Intrinsics.d(visibility, "visibility");
        if (this == visibility) {
            return 0;
        }
        C5222f c5222f = h0.f20033a;
        return (visibility == c0.f20025c || visibility == d0.f20029c) ? 1 : -1;
    }

    @Override // ak.i0
    public final String b() {
        return "public/*package*/";
    }

    @Override // ak.i0
    public final i0 c() {
        return e0.f20030c;
    }
}
