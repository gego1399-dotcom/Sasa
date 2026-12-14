package ak;

import bk.InterfaceC1536h;
import java.util.List;
import zk.C5435f;

/* renamed from: ak.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1185d implements InterfaceC1173Q {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1173Q f20026a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1189h f20027b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20028c;

    public C1185d(InterfaceC1173Q interfaceC1173Q, InterfaceC1189h interfaceC1189h, int i10) {
        this.f20026a = interfaceC1173Q;
        this.f20027b = interfaceC1189h;
        this.f20028c = i10;
    }

    @Override // ak.InterfaceC1173Q
    public final boolean E0() {
        return true;
    }

    @Override // ak.InterfaceC1191j
    public final Object F0(InterfaceC1193l interfaceC1193l, Object obj) {
        return this.f20026a.F0(interfaceC1193l, obj);
    }

    @Override // ak.InterfaceC1173Q
    public final boolean R() {
        return this.f20026a.R();
    }

    @Override // ak.InterfaceC1173Q
    public final int X() {
        return this.f20026a.X();
    }

    @Override // ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1188g c3() {
        return this.f20026a.c3();
    }

    @Override // ak.InterfaceC1192k
    public final InterfaceC1170N b() {
        return this.f20026a.b();
    }

    @Override // bk.InterfaceC1529a
    public final InterfaceC1536h getAnnotations() {
        return this.f20026a.getAnnotations();
    }

    @Override // ak.InterfaceC1173Q
    public final int getIndex() {
        return this.f20026a.getIndex() + this.f20028c;
    }

    @Override // ak.InterfaceC1191j
    public final C5435f getName() {
        return this.f20026a.getName();
    }

    @Override // ak.InterfaceC1173Q
    public final List getUpperBounds() {
        return this.f20026a.getUpperBounds();
    }

    @Override // ak.InterfaceC1191j
    public final InterfaceC1191j j() {
        return this.f20027b;
    }

    @Override // ak.InterfaceC1188g
    public final Qk.F m() {
        return this.f20026a.m();
    }

    public final String toString() {
        return this.f20026a + "[inner-copy]";
    }

    @Override // ak.InterfaceC1188g
    public final Qk.Q v() {
        return this.f20026a.v();
    }

    @Override // ak.InterfaceC1173Q
    public final Pk.o y0() {
        return this.f20026a.y0();
    }

    @Override // ak.InterfaceC1191j, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1191j c3() {
        return this.f20026a.c3();
    }

    @Override // ak.InterfaceC1173Q, ak.InterfaceC1188g
    /* renamed from: a */
    public final InterfaceC1173Q c3() {
        return this.f20026a.c3();
    }
}
