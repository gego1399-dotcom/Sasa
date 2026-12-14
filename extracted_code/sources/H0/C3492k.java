package h0;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: h0.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3492k extends Cj.h implements Function2 {

    /* renamed from: k, reason: collision with root package name */
    public int f45829k;

    /* renamed from: l, reason: collision with root package name */
    public int f45830l;
    public int m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f45831o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C3494l f45832p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3492k(C3494l c3494l, Continuation continuation) {
        super(2, continuation);
        this.f45832p = c3494l;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C3492k c3492k = new C3492k(this.f45832p, continuation);
        c3492k.f45831o = obj;
        return c3492k;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((C3492k) create((al.l) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0045  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x017a -> B:5:0x017c). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3492k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
