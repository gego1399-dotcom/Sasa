package xi;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import vi.C5065b;

/* loaded from: classes4.dex */
public final class m extends Cj.i implements Kj.n {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f57601j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f57602k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f57603l;
    public final /* synthetic */ InterfaceC5216g m;
    public final /* synthetic */ List n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ EnumC5214e f57604o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ C5065b f57605p;

    /* renamed from: q, reason: collision with root package name */
    public Object f57606q;

    /* renamed from: r, reason: collision with root package name */
    public /* synthetic */ Object f57607r;

    /* renamed from: s, reason: collision with root package name */
    public /* synthetic */ Object f57608s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(boolean z5, InterfaceC5216g interfaceC5216g, List list, List list2, EnumC5214e enumC5214e, C5065b c5065b, Continuation continuation) {
        super(3, continuation);
        this.f57603l = z5;
        this.m = interfaceC5216g;
        this.n = list;
        this.f57608s = list2;
        this.f57604o = enumC5214e;
        this.f57605p = c5065b;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f57601j) {
            case 0:
                List list = (List) this.f57608s;
                EnumC5214e enumC5214e = this.f57604o;
                C5065b c5065b = this.f57605p;
                m mVar = new m(this.f57603l, this.m, this.n, list, enumC5214e, c5065b, (Continuation) obj3);
                mVar.f57606q = (G) obj;
                mVar.f57607r = (Bi.c) obj2;
                return mVar.invokeSuspend(Unit.INSTANCE);
            default:
                EnumC5214e enumC5214e2 = this.f57604o;
                C5065b c5065b2 = this.f57605p;
                m mVar2 = new m(this.f57603l, this.m, this.n, enumC5214e2, c5065b2, (Continuation) obj3);
                mVar2.f57607r = (E) obj;
                mVar2.f57608s = (Ci.c) obj2;
                return mVar2.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016f A[Catch: all -> 0x00d1, TRY_ENTER, TryCatch #0 {all -> 0x00d1, blocks: (B:69:0x00cc, B:78:0x016f, B:82:0x017f), top: B:29:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017f A[Catch: all -> 0x00d1, TRY_LEAVE, TryCatch #0 {all -> 0x00d1, blocks: (B:69:0x00cc, B:78:0x016f, B:82:0x017f), top: B:29:0x009d }] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.util.List] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: xi.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(boolean z5, InterfaceC5216g interfaceC5216g, List list, EnumC5214e enumC5214e, C5065b c5065b, Continuation continuation) {
        super(3, continuation);
        this.f57603l = z5;
        this.m = interfaceC5216g;
        this.n = list;
        this.f57604o = enumC5214e;
        this.f57605p = c5065b;
    }
}
