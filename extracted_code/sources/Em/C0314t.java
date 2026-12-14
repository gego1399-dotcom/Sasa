package Em;

import Gl.InterfaceC0407d;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Em.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0314t extends AbstractC0315u {

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC0303h f4461d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4462e;

    public C0314t(U u, InterfaceC0407d interfaceC0407d, InterfaceC0310o interfaceC0310o, InterfaceC0303h interfaceC0303h, boolean z5) {
        super(u, interfaceC0407d, interfaceC0310o);
        this.f4461d = interfaceC0303h;
        this.f4462e = z5;
    }

    @Override // Em.AbstractC0315u
    public final Object a(C c2, Object[] objArr) {
        InterfaceC0301f interfaceC0301f = (InterfaceC0301f) this.f4461d.e(c2);
        Continuation continuation = (Continuation) objArr[objArr.length - 1];
        try {
            if (!this.f4462e) {
                return e0.b(interfaceC0301f, continuation);
            }
            Intrinsics.b(interfaceC0301f, "null cannot be cast to non-null type retrofit2.Call<kotlin.Unit?>");
            return e0.c(interfaceC0301f, continuation);
        } catch (LinkageError e10) {
            throw e10;
        } catch (ThreadDeath e11) {
            throw e11;
        } catch (VirtualMachineError e12) {
            throw e12;
        } catch (Throwable th2) {
            return e0.p(th2, continuation);
        }
    }
}
