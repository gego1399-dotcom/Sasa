package gl;

import hl.C3611a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;

/* renamed from: gl.F, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3419F implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45534a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f45535b;

    public /* synthetic */ C3419F(Ref.ObjectRef objectRef, int i10) {
        this.f45534a = i10;
        this.f45535b = objectRef;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f45534a) {
            case 0:
                this.f45535b.f50892a = obj;
                throw new C3611a(this);
            default:
                this.f45535b.f50892a = obj;
                throw new C3611a(this);
        }
    }
}
