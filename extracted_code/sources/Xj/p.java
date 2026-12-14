package Xj;

import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public enum p {
    UBYTEARRAY(C5431b.e("kotlin/UByteArray", false)),
    USHORTARRAY(C5431b.e("kotlin/UShortArray", false)),
    UINTARRAY(C5431b.e("kotlin/UIntArray", false)),
    ULONGARRAY(C5431b.e("kotlin/ULongArray", false));


    /* renamed from: a, reason: collision with root package name */
    public final C5435f f18494a;

    p(C5431b c5431b) {
        C5435f i10 = c5431b.i();
        Intrinsics.c(i10, "classId.shortClassName");
        this.f18494a = i10;
    }
}
