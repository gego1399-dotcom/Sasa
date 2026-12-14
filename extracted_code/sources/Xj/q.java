package Xj;

import kotlin.jvm.internal.Intrinsics;
import zk.C5431b;
import zk.C5435f;

/* loaded from: classes4.dex */
public enum q {
    /* JADX INFO: Fake field, exist only in values array */
    UBYTE(C5431b.e("kotlin/UByte", false)),
    /* JADX INFO: Fake field, exist only in values array */
    USHORT(C5431b.e("kotlin/UShort", false)),
    /* JADX INFO: Fake field, exist only in values array */
    UINT(C5431b.e("kotlin/UInt", false)),
    /* JADX INFO: Fake field, exist only in values array */
    ULONG(C5431b.e("kotlin/ULong", false));


    /* renamed from: a, reason: collision with root package name */
    public final C5431b f18496a;

    /* renamed from: b, reason: collision with root package name */
    public final C5435f f18497b;

    /* renamed from: c, reason: collision with root package name */
    public final C5431b f18498c;

    q(C5431b c5431b) {
        this.f18496a = c5431b;
        C5435f i10 = c5431b.i();
        Intrinsics.c(i10, "classId.shortClassName");
        this.f18497b = i10;
        this.f18498c = new C5431b(c5431b.g(), C5435f.e(i10.b() + "Array"));
    }
}
