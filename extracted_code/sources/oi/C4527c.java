package oi;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: oi.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C4527c implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53551a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f53552b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f53553c;

    public /* synthetic */ C4527c(Function1 function1, Function1 function12, int i10) {
        this.f53551a = i10;
        this.f53552b = function1;
        this.f53553c = function12;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f53551a) {
            case 0:
                Intrinsics.d(obj, "<this>");
                Function1 function1 = this.f53552b;
                if (function1 != null) {
                    function1.invoke(obj);
                }
                this.f53553c.invoke(obj);
                break;
            case 1:
                this.f53552b.invoke(obj);
                this.f53553c.invoke(obj);
                break;
            default:
                this.f53552b.invoke(obj);
                this.f53553c.invoke(obj);
                break;
        }
        return Unit.INSTANCE;
    }
}
