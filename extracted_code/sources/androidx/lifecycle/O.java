package androidx.lifecycle;

import B.C0134f;
import com.google.android.recaptcha.internal.C2565v3;
import dl.C3056n;
import dl.InterfaceC3061p0;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Ref;
import nl.C4452c;

/* loaded from: classes3.dex */
public final class O implements InterfaceC1347v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EnumC1342p f21666a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f21667b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ dl.G f21668c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EnumC1342p f21669d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C3056n f21670e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C4452c f21671f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C2565v3 f21672g;

    public O(EnumC1342p enumC1342p, Ref.ObjectRef objectRef, dl.G g8, EnumC1342p enumC1342p2, C3056n c3056n, C4452c c4452c, C2565v3 c2565v3) {
        this.f21666a = enumC1342p;
        this.f21667b = objectRef;
        this.f21668c = g8;
        this.f21669d = enumC1342p2;
        this.f21670e = c3056n;
        this.f21671f = c4452c;
        this.f21672g = c2565v3;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        EnumC1342p enumC1342p2 = this.f21666a;
        Ref.ObjectRef objectRef = this.f21667b;
        if (enumC1342p == enumC1342p2) {
            objectRef.f50892a = dl.J.x(this.f21668c, null, null, new C0134f(this.f21671f, this.f21672g, (Continuation) null, 11), 3);
            return;
        }
        if (enumC1342p == this.f21669d) {
            InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) objectRef.f50892a;
            if (interfaceC3061p0 != null) {
                interfaceC3061p0.b(null);
            }
            objectRef.f50892a = null;
        }
        if (enumC1342p == EnumC1342p.ON_DESTROY) {
            Result.Companion companion = Result.INSTANCE;
            this.f21670e.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
        }
    }
}
