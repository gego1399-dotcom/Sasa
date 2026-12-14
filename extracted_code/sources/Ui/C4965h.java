package ui;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import oi.C4526b;

/* renamed from: ui.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4965h extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f55905j = 1;

    /* renamed from: k, reason: collision with root package name */
    public int f55906k;

    /* renamed from: l, reason: collision with root package name */
    public dl.G f55907l;
    public /* synthetic */ Object m;
    public Object n;

    /* renamed from: o, reason: collision with root package name */
    public /* synthetic */ Object f55908o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f55909p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4965h(Long l10, Long l11, Long l12, Continuation continuation) {
        super(3, continuation);
        this.n = l10;
        this.f55908o = l11;
        this.f55909p = l12;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f55905j) {
            case 0:
                C4965h c4965h = new C4965h((C4526b) this.f55909p, (Continuation) obj3);
                c4965h.m = (Pi.f) obj;
                c4965h.f55908o = (Ci.d) obj2;
                return c4965h.invokeSuspend(Unit.INSTANCE);
            default:
                C4965h c4965h2 = new C4965h((Long) this.n, (Long) this.f55908o, (Long) this.f55909p, (Continuation) obj3);
                c4965h2.f55907l = (vi.f) obj;
                c4965h2.m = (Bi.c) obj2;
                return c4965h2.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v10, types: [Ci.d] */
    /* JADX WARN: Type inference failed for: r8v12, types: [Ci.d] */
    /* JADX WARN: Type inference failed for: r8v14, types: [Ci.d] */
    /* JADX WARN: Type inference failed for: r8v18, types: [Ci.d] */
    /* JADX WARN: Type inference failed for: r8v4, types: [Ci.d] */
    /* JADX WARN: Type inference failed for: r8v6, types: [Ci.d] */
    /* JADX WARN: Type inference failed for: r8v8, types: [Ci.d] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1124
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ui.C4965h.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4965h(C4526b c4526b, Continuation continuation) {
        super(3, continuation);
        this.f55909p = c4526b;
    }
}
