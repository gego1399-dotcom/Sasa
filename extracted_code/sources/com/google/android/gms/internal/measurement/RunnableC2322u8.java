package com.google.android.gms.internal.measurement;

import kotlin.Unit;
import kotlin.jvm.internal.Ref;

/* renamed from: com.google.android.gms.internal.measurement.u8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC2322u8 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f30455a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2312t8 f30456b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ I5 f30457c;

    public RunnableC2322u8(Ref.ObjectRef objectRef, InterfaceC2312t8 interfaceC2312t8, I5 i52) {
        this.f30455a = objectRef;
        this.f30456b = interfaceC2312t8;
        this.f30457c = i52;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f30455a.f50892a != null) {
            throw new ClassCastException();
        }
        I5 i52 = this.f30457c;
        InterfaceC2312t8 b7 = AbstractC2173f8.b(AbstractC2173f8.c(), this.f30456b);
        try {
            i52.run();
            Unit unit = Unit.INSTANCE;
        } finally {
        }
    }

    public final String toString() {
        I5 i52 = this.f30457c;
        StringBuilder sb2 = new StringBuilder(i52.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(i52);
        sb2.append("]");
        return sb2.toString();
    }
}
