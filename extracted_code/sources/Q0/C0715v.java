package Q0;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* renamed from: Q0.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0715v implements O, r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f12687a;

    /* renamed from: b, reason: collision with root package name */
    public final q1.t f12688b;

    public C0715v(r rVar, q1.t tVar) {
        this.f12687a = rVar;
        this.f12688b = tVar;
    }

    @Override // Q0.r
    public final boolean B() {
        return this.f12687a.B();
    }

    @Override // q1.InterfaceC4633e
    public final int F(float f6) {
        return this.f12687a.F(f6);
    }

    @Override // q1.InterfaceC4633e
    public final float G(long j10) {
        return this.f12687a.G(j10);
    }

    @Override // q1.InterfaceC4633e
    public final float a0(int i10) {
        return this.f12687a.a0(i10);
    }

    @Override // q1.InterfaceC4633e
    public final float b0(float f6) {
        return this.f12687a.b0(f6);
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return this.f12687a.f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return this.f12687a.getDensity();
    }

    @Override // Q0.r
    public final q1.t getLayoutDirection() {
        return this.f12688b;
    }

    @Override // q1.InterfaceC4633e
    public final float i0(float f6) {
        return this.f12687a.i0(f6);
    }

    @Override // q1.InterfaceC4633e
    public final long k(float f6) {
        return this.f12687a.k(f6);
    }

    @Override // q1.InterfaceC4633e
    public final long l(long j10) {
        return this.f12687a.l(j10);
    }

    @Override // Q0.O
    public final N l0(int i10, int i11, Map map, Function1 function1, Function1 function12) {
        if (i10 < 0) {
            i10 = 0;
        }
        if (i11 < 0) {
            i11 = 0;
        }
        if ((i10 & (-16777216)) != 0 || ((-16777216) & i11) != 0) {
            P0.a.b("Size(" + i10 + " x " + i11 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new C0714u(i10, i11, map, function1);
    }

    @Override // q1.InterfaceC4633e
    public final float m(long j10) {
        return this.f12687a.m(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long r0(long j10) {
        return this.f12687a.r0(j10);
    }

    @Override // q1.InterfaceC4633e
    public final long s(float f6) {
        return this.f12687a.s(f6);
    }
}
