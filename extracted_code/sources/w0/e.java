package w0;

import S0.AbstractC0880o;
import S0.H0;
import S0.I0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import o2.C4479d;

/* loaded from: classes3.dex */
public final class e extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f56911c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f56912d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C4479d f56913e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Ref.ObjectRef objectRef, f fVar, C4479d c4479d) {
        super(1);
        this.f56911c = objectRef;
        this.f56912d = fVar;
        this.f56913e = c4479d;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        I0 i02 = (I0) obj;
        f fVar = (f) i02;
        if (!((ViewOnDragListenerC5078a) AbstractC0880o.h(this.f56912d).getDragAndDropManager()).f56905b.contains(fVar) || !g.a(fVar, q7.c.d(this.f56913e))) {
            return H0.f14653a;
        }
        this.f56911c.f50892a = i02;
        return H0.f14655c;
    }
}
