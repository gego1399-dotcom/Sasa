package B;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.m0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0149m0 implements A {

    /* renamed from: a, reason: collision with root package name */
    public final float f1231a;

    /* renamed from: b, reason: collision with root package name */
    public final float f1232b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f1233c;

    public C0149m0(float f6, float f10, Object obj) {
        this.f1231a = f6;
        this.f1232b = f10;
        this.f1233c = obj;
    }

    @Override // B.InterfaceC0148m
    public final R0 a(Q0 q02) {
        Object obj = this.f1233c;
        return new A.s0(this.f1231a, this.f1232b, obj == null ? null : (AbstractC0159s) q02.f1066a.invoke(obj));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0149m0) {
            C0149m0 c0149m0 = (C0149m0) obj;
            if (c0149m0.f1231a == this.f1231a && c0149m0.f1232b == this.f1232b && Intrinsics.areEqual(c0149m0.f1233c, this.f1233c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f1233c;
        return Float.hashCode(this.f1232b) + AbstractC0032a.c(this.f1231a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ C0149m0(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
