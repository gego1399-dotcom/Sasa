package I9;

import com.checkout.components.rememberme.di.DiComponent;
import com.google.android.gms.internal.auth.AbstractC2093y;
import h0.C3474b;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final /* synthetic */ class j implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7676a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7677b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f7678c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f7679d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7680e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7681f;

    public /* synthetic */ j(Object obj, boolean z5, Function0 function0, boolean z6, int i10, int i11) {
        this.f7676a = i11;
        this.f7681f = obj;
        this.f7677b = z5;
        this.f7678c = function0;
        this.f7679d = z6;
        this.f7680e = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f7676a) {
            case 0:
                ((Integer) obj2).intValue();
                ((r) this.f7681f).ImplicitConsentTermsView(this.f7677b, this.f7678c, this.f7679d, (InterfaceC3500o) obj, C3474b.t(this.f7680e | 1));
                break;
            default:
                ((Integer) obj2).intValue();
                AbstractC2093y.b((DiComponent) this.f7681f, this.f7677b, this.f7678c, this.f7679d, (InterfaceC3500o) obj, C3474b.t(this.f7680e | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
