package i0;

import h0.A0;
import h0.C3472a;
import h0.InterfaceC3476c;
import wk.C5123b;

/* loaded from: classes3.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46519a;

    /* renamed from: b, reason: collision with root package name */
    public final int f46520b;

    /* renamed from: c, reason: collision with root package name */
    public final int f46521c;

    public /* synthetic */ J(int i10, int i11, int i12, byte b7) {
        this.f46519a = i12;
        this.f46520b = i10;
        this.f46521c = i11;
    }

    public static C5123b a(J j10) {
        return new C5123b(j10.f46520b + j10.f46521c, 1, 1, (byte) 0);
    }

    public static C5123b b() {
        return new C5123b(0, 1, 1, (byte) 0);
    }

    public abstract void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10);

    public C3472a d(Ac.h hVar) {
        return null;
    }

    public String toString() {
        switch (this.f46519a) {
            case 0:
                String v10 = kotlin.jvm.internal.w.f50902a.b(getClass()).v();
                return v10 == null ? "" : v10;
            default:
                return super.toString();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ J(int i10, int i11, int i12) {
        this((i12 & 1) != 0 ? 0 : i10, (i12 & 2) != 0 ? 0 : i11, 0, (byte) 0);
        this.f46519a = 0;
    }
}
