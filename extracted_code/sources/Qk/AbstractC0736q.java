package Qk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0736q extends F {
    public abstract F H();

    @Override // Qk.AbstractC0744z
    /* renamed from: I, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public F z(Rk.f kotlinTypeRefiner) {
        Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
        F type = H();
        Intrinsics.d(type, "type");
        return J(type);
    }

    public abstract AbstractC0736q J(F f6);

    @Override // Qk.AbstractC0744z
    public final Jk.o n0() {
        return H().n0();
    }

    @Override // Qk.AbstractC0744z
    public final List t() {
        return H().t();
    }

    @Override // Qk.AbstractC0744z
    public M w() {
        return H().w();
    }

    @Override // Qk.AbstractC0744z
    public final Q x() {
        return H().x();
    }

    @Override // Qk.AbstractC0744z
    public boolean y() {
        return H().y();
    }
}
