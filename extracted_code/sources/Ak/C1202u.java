package ak;

import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: ak.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1202u extends AbstractC1177V {

    /* renamed from: a, reason: collision with root package name */
    public final C5435f f20054a;

    /* renamed from: b, reason: collision with root package name */
    public final Tk.d f20055b;

    public C1202u(C5435f c5435f, Tk.d underlyingType) {
        Intrinsics.d(underlyingType, "underlyingType");
        this.f20054a = c5435f;
        this.f20055b = underlyingType;
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f20054a + ", underlyingType=" + this.f20055b + ')';
    }
}
