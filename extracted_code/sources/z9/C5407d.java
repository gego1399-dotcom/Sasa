package z9;

import com.checkout.components.rememberme.model.authentication.CreateChallengeResponse;
import gl.C3434V;
import gl.a0;
import gl.l0;

/* renamed from: z9.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5407d implements InterfaceC5406c {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f59071a;

    /* renamed from: b, reason: collision with root package name */
    public final C3434V f59072b;

    /* renamed from: c, reason: collision with root package name */
    public final l0 f59073c;

    /* renamed from: d, reason: collision with root package name */
    public final C3434V f59074d;

    public C5407d() {
        l0 c2 = a0.c(null);
        this.f59071a = c2;
        this.f59072b = new C3434V(c2);
        l0 c4 = a0.c(null);
        this.f59073c = c4;
        this.f59074d = new C3434V(c4);
    }

    public final void a() {
        l0 l0Var;
        Object value;
        l0 l0Var2;
        Object value2;
        do {
            l0Var = this.f59071a;
            value = l0Var.getValue();
        } while (!l0Var.h(value, null));
        do {
            l0Var2 = this.f59073c;
            value2 = l0Var2.getValue();
        } while (!l0Var2.h(value2, null));
    }

    public final void b(CreateChallengeResponse createChallengeResponse) {
        l0 l0Var;
        Object value;
        do {
            l0Var = this.f59071a;
            value = l0Var.getValue();
        } while (!l0Var.h(value, createChallengeResponse));
    }
}
