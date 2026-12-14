package I9;

import b9.C1483C;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.ui.model.CardScheme;
import d9.C2876h;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p0.C4557b;
import qd.AbstractC4660e;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final /* synthetic */ class p implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7706a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7707b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7708c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f7712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f7713h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.e f7714i;

    public /* synthetic */ p(G9.b bVar, DesignTokens designTokens, Function0 function0, Function0 function02, Function0 function03, boolean z5, C4557b c4557b, int i10) {
        this.f7706a = 1;
        this.f7711f = bVar;
        this.f7712g = designTokens;
        this.f7707b = function0;
        this.f7708c = function02;
        this.f7713h = function03;
        this.f7709d = z5;
        this.f7714i = c4557b;
        this.f7710e = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7706a) {
            case 0:
                ((Integer) obj2).intValue();
                ((r) this.f7711f).StoredCardAuthenticationView((String) this.f7712g, (CardScheme) this.f7713h, this.f7709d, (Function0) this.f7707b, (Function0) this.f7708c, (Function1) this.f7714i, (InterfaceC3500o) obj, C3474b.t(this.f7710e | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                AbstractC5192a.e((G9.b) this.f7711f, (DesignTokens) this.f7712g, (Function0) this.f7707b, (Function0) this.f7708c, (Function0) this.f7713h, this.f7709d, (C4557b) this.f7714i, (InterfaceC3500o) obj, C3474b.t(this.f7710e | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                kotlin.jvm.internal.k.b((C2876h) this.f7711f, (c9.c) this.f7712g, (C1483C) this.f7713h, (C1483C) this.f7707b, (C1483C) this.f7708c, this.f7709d, (Function1) this.f7714i, (InterfaceC3500o) obj, C3474b.t(this.f7710e | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC4660e.a((DiComponent) this.f7711f, (String) this.f7712g, (CardScheme) this.f7713h, this.f7709d, (Function0) this.f7707b, (Function0) this.f7708c, (Function1) this.f7714i, (InterfaceC3500o) obj, C3474b.t(this.f7710e | 1));
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ p(C2876h c2876h, c9.c cVar, C1483C c1483c, C1483C c1483c2, C1483C c1483c3, boolean z5, Function1 function1, int i10) {
        this.f7706a = 2;
        this.f7711f = c2876h;
        this.f7712g = cVar;
        this.f7713h = c1483c;
        this.f7707b = c1483c2;
        this.f7708c = c1483c3;
        this.f7709d = z5;
        this.f7714i = function1;
        this.f7710e = i10;
    }

    public /* synthetic */ p(Object obj, String str, CardScheme cardScheme, boolean z5, Function0 function0, Function0 function02, Function1 function1, int i10, int i11) {
        this.f7706a = i11;
        this.f7711f = obj;
        this.f7712g = str;
        this.f7713h = cardScheme;
        this.f7709d = z5;
        this.f7707b = function0;
        this.f7708c = function02;
        this.f7714i = function1;
        this.f7710e = i10;
    }
}
