package jk;

import ak.InterfaceC1201t;
import dk.AbstractC3017m;
import kotlin.jvm.internal.Intrinsics;
import zk.C5435f;

/* renamed from: jk.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3979h extends AbstractC3971M {

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f50237l = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC1201t a(InterfaceC1201t functionDescriptor) {
        Intrinsics.d(functionDescriptor, "functionDescriptor");
        C5435f name = ((AbstractC3017m) functionDescriptor).getName();
        Intrinsics.c(name, "functionDescriptor.name");
        if (b(name)) {
            return (InterfaceC1201t) Gk.e.b(functionDescriptor, C3977f.f50235c);
        }
        return null;
    }

    public static boolean b(C5435f c5435f) {
        Intrinsics.d(c5435f, "<this>");
        return AbstractC3971M.f50209e.contains(c5435f);
    }
}
