package G0;

import A0.C0070n;
import h0.H0;
import h0.InterfaceC3475b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import z0.C5367e;

/* loaded from: classes3.dex */
public final class G extends E {

    /* renamed from: b, reason: collision with root package name */
    public final C0394c f5292b;

    /* renamed from: c, reason: collision with root package name */
    public String f5293c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5294d;

    /* renamed from: e, reason: collision with root package name */
    public final C0392a f5295e;

    /* renamed from: f, reason: collision with root package name */
    public Function0 f5296f;

    /* renamed from: g, reason: collision with root package name */
    public final InterfaceC3475b0 f5297g;

    /* renamed from: h, reason: collision with root package name */
    public C0070n f5298h;

    /* renamed from: i, reason: collision with root package name */
    public final InterfaceC3475b0 f5299i;

    /* renamed from: j, reason: collision with root package name */
    public long f5300j;

    /* renamed from: k, reason: collision with root package name */
    public float f5301k;

    /* renamed from: l, reason: collision with root package name */
    public float f5302l;
    public final F m;

    public G(C0394c c0394c) {
        this.f5292b = c0394c;
        c0394c.f5342i = new F(this, 0);
        this.f5293c = "";
        this.f5294d = true;
        this.f5295e = new C0392a();
        this.f5296f = C0399h.f5387e;
        this.f5297g = androidx.compose.runtime.d.j(null);
        this.f5299i = androidx.compose.runtime.d.j(new C5367e(0L));
        this.f5300j = 9205357640488583168L;
        this.f5301k = 1.0f;
        this.f5302l = 1.0f;
        this.m = new F(this, 1);
    }

    @Override // G0.E
    public final void a(C0.d dVar) {
        e(dVar, 1.0f, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r3 != (r8 == null ? r8.a() : 0)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010c, code lost:
    
        if (r9.f5331d == r3) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(C0.d r31, float r32, A0.C0070n r33) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: G0.G.e(C0.d, float, A0.n):void");
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Params: \tname: ");
        sb2.append(this.f5293c);
        sb2.append("\n\tviewportWidth: ");
        InterfaceC3475b0 interfaceC3475b0 = this.f5299i;
        sb2.append(Float.intBitsToFloat((int) (((C5367e) ((H0) interfaceC3475b0).getValue()).f58672a >> 32)));
        sb2.append("\n\tviewportHeight: ");
        sb2.append(Float.intBitsToFloat((int) (((C5367e) ((H0) interfaceC3475b0).getValue()).f58672a & 4294967295L)));
        sb2.append("\n");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}
