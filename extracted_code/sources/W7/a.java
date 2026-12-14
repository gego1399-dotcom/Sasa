package W7;

import D.C0230c;
import V7.C1004i;
import de.C2959j;
import dl.G;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import u8.C4910c;

/* loaded from: classes3.dex */
public final class a implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final C4910c f17622a;

    /* renamed from: b, reason: collision with root package name */
    public final G f17623b;

    /* renamed from: c, reason: collision with root package name */
    public final C2959j f17624c;

    /* renamed from: d, reason: collision with root package name */
    public final String f17625d;

    /* renamed from: e, reason: collision with root package name */
    public final C0230c f17626e;

    /* renamed from: f, reason: collision with root package name */
    public final C1004i f17627f;

    /* renamed from: g, reason: collision with root package name */
    public final W2.o f17628g;

    public a(C0230c c0230c, C1004i c1004i, W2.o oVar, C2959j c2959j, G g8, String str, C4910c c4910c) {
        this.f17622a = c4910c;
        this.f17623b = g8;
        this.f17624c = c2959j;
        this.f17625d = str;
        this.f17626e = c0230c;
        this.f17627f = c1004i;
        this.f17628g = oVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        G8.o componentCallback = (G8.o) obj;
        Function0 getComponent = (Function0) obj2;
        Intrinsics.d(componentCallback, "componentCallback");
        Intrinsics.d(getComponent, "getComponent");
        return new com.google.android.gms.auth.api.signin.internal.i(getComponent, this, componentCallback, 18);
    }
}
