package nk;

import Qk.AbstractC0744z;
import ak.InterfaceC1186e;
import ak.InterfaceC1188g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* renamed from: nk.E, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4440E extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public static final C4440E f53205c = new C4440E(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        InterfaceC1188g j10 = ((AbstractC0744z) obj).x().j();
        if (j10 instanceof InterfaceC1186e) {
            return (InterfaceC1186e) j10;
        }
        return null;
    }
}
