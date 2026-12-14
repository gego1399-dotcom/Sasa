package H9;

import a.AbstractC1046a;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import d1.M;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6192a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f6193b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f6194c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f6195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f6197f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f6198g;

    public /* synthetic */ a(O8.a aVar, DesignTokens designTokens, G9.b bVar, int i10, Function0 function0, int i11) {
        this.f6195d = aVar;
        this.f6196e = designTokens;
        this.f6197f = bVar;
        this.f6193b = i10;
        this.f6198g = function0;
        this.f6194c = i11;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f6192a) {
            case 0:
                ((Integer) obj2).intValue();
                AbstractC1046a.b((O8.a) this.f6195d, (DesignTokens) this.f6196e, (G9.b) this.f6197f, this.f6193b, (Function0) this.f6198g, (InterfaceC3500o) obj, C3474b.t(this.f6194c | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                q8.c.a((String) this.f6195d, (InterfaceC4837r) this.f6196e, (M) this.f6197f, (String) this.f6198g, (InterfaceC3500o) obj, C3474b.t(this.f6193b | 1), this.f6194c);
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ a(String str, InterfaceC4837r interfaceC4837r, M m, String str2, int i10, int i11) {
        this.f6195d = str;
        this.f6196e = interfaceC4837r;
        this.f6197f = m;
        this.f6198g = str2;
        this.f6193b = i10;
        this.f6194c = i11;
    }
}
