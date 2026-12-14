package H9;

import D.C0240m;
import F.C0343l;
import I.InterfaceC0464g;
import I.InterfaceC0466i;
import I.b0;
import K.s;
import Rj.J;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import h0.C3474b;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import t0.C4828i;
import t0.InterfaceC4823d;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6253a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f6254b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f6255c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f6256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f6257e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f6258f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f6259g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f6260h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f6261i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Object f6262j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f6263k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Object f6264l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f6265o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f6266p;

    public /* synthetic */ j(O8.a aVar, DesignTokens designTokens, G9.b bVar, String str, List list, Q9.a aVar2, boolean z5, boolean z6, int i10, Function0 function0, Function2 function2, Function1 function1, Function0 function02, int i11, int i12) {
        this.f6260h = aVar;
        this.f6261i = designTokens;
        this.f6262j = bVar;
        this.f6263k = str;
        this.f6264l = list;
        this.m = aVar2;
        this.f6254b = z5;
        this.f6255c = z6;
        this.f6257e = i10;
        this.n = function0;
        this.f6266p = function2;
        this.f6256d = function1;
        this.f6265o = function02;
        this.f6258f = i11;
        this.f6259g = i12;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6253a) {
            case 0:
                ((Integer) obj2).intValue();
                int t9 = C3474b.t(this.f6258f | 1);
                int t10 = C3474b.t(this.f6259g);
                com.bumptech.glide.c.b((O8.a) this.f6260h, (DesignTokens) this.f6261i, (G9.b) this.f6262j, (String) this.f6263k, (List) this.f6264l, (Q9.a) this.m, this.f6254b, this.f6255c, this.f6257e, (Function0) this.n, (Function2) this.f6266p, this.f6256d, (Function0) this.f6265o, (InterfaceC3500o) obj, t9, t10);
                break;
            default:
                ((Integer) obj2).getClass();
                int t11 = C3474b.t(this.f6257e | 1);
                int t12 = C3474b.t(this.f6258f);
                J.b((InterfaceC4837r) this.f6260h, (s) this.f6261i, (b0) this.f6262j, this.f6254b, (C0343l) this.f6263k, this.f6255c, (C0240m) this.f6264l, (InterfaceC4823d) this.m, (InterfaceC0466i) this.n, (C4828i) this.f6265o, (InterfaceC0464g) this.f6266p, this.f6256d, (InterfaceC3500o) obj, t11, t12, this.f6259g);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ j(InterfaceC4837r interfaceC4837r, s sVar, b0 b0Var, boolean z5, C0343l c0343l, boolean z6, C0240m c0240m, InterfaceC4823d interfaceC4823d, InterfaceC0466i interfaceC0466i, C4828i c4828i, InterfaceC0464g interfaceC0464g, Function1 function1, int i10, int i11, int i12) {
        this.f6260h = interfaceC4837r;
        this.f6261i = sVar;
        this.f6262j = b0Var;
        this.f6254b = z5;
        this.f6263k = c0343l;
        this.f6255c = z6;
        this.f6264l = c0240m;
        this.m = interfaceC4823d;
        this.n = interfaceC0466i;
        this.f6265o = c4828i;
        this.f6266p = interfaceC0464g;
        this.f6256d = function1;
        this.f6257e = i10;
        this.f6258f = i11;
        this.f6259g = i12;
    }
}
