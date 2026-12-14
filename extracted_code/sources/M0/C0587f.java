package M0;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* renamed from: M0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0587f extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f9989c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0587f(Ref.ObjectRef objectRef) {
        super(1);
        this.f9989c = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractC0590i abstractC0590i = (AbstractC0590i) obj;
        Ref.ObjectRef objectRef = this.f9989c;
        Object obj2 = objectRef.f50892a;
        if (obj2 == null && abstractC0590i.f9994q) {
            objectRef.f50892a = abstractC0590i;
        } else if (obj2 != null) {
            abstractC0590i.getClass();
        }
        return Boolean.TRUE;
    }
}
