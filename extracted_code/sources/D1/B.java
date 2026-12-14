package d1;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import q0.C4619b;
import q0.InterfaceC4627j;

/* loaded from: classes3.dex */
public final class B implements InterfaceC4627j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Function2 f41581a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f41582b;

    public B(Function2 function2, Function1 function1) {
        this.f41581a = function2;
        this.f41582b = function1;
    }

    @Override // q0.InterfaceC4627j
    public final Object d(C4619b c4619b, Object obj) {
        return this.f41581a.invoke(c4619b, obj);
    }

    @Override // q0.InterfaceC4627j
    public final Object e(Object obj) {
        return this.f41582b.invoke(obj);
    }
}
