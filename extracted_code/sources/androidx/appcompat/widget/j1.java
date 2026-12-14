package androidx.appcompat.widget;

import R1.InterfaceC0750c0;
import p.C4552j;

/* loaded from: classes3.dex */
public final class j1 extends Cm.l {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f20526c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20527d;

    /* renamed from: e, reason: collision with root package name */
    public int f20528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f20529f;

    public j1(k1 k1Var, int i10) {
        this.f20526c = 0;
        this.f20529f = k1Var;
        this.f20528e = i10;
        this.f20527d = false;
    }

    @Override // Cm.l, R1.InterfaceC0750c0
    public void a() {
        switch (this.f20526c) {
            case 0:
                this.f20527d = true;
                break;
        }
    }

    @Override // R1.InterfaceC0750c0
    public final void onAnimationEnd() {
        switch (this.f20526c) {
            case 0:
                if (!this.f20527d) {
                    ((k1) this.f20529f).f20532a.setVisibility(this.f20528e);
                    break;
                }
                break;
            default:
                int i10 = this.f20528e + 1;
                this.f20528e = i10;
                C4552j c4552j = (C4552j) this.f20529f;
                if (i10 == c4552j.f53771a.size()) {
                    InterfaceC0750c0 interfaceC0750c0 = c4552j.f53774d;
                    if (interfaceC0750c0 != null) {
                        interfaceC0750c0.onAnimationEnd();
                    }
                    this.f20528e = 0;
                    this.f20527d = false;
                    c4552j.f53775e = false;
                    break;
                }
                break;
        }
    }

    @Override // Cm.l, R1.InterfaceC0750c0
    public final void onAnimationStart() {
        switch (this.f20526c) {
            case 0:
                ((k1) this.f20529f).f20532a.setVisibility(0);
                break;
            default:
                if (!this.f20527d) {
                    this.f20527d = true;
                    InterfaceC0750c0 interfaceC0750c0 = ((C4552j) this.f20529f).f53774d;
                    if (interfaceC0750c0 != null) {
                        interfaceC0750c0.onAnimationStart();
                        break;
                    }
                }
                break;
        }
    }

    public j1(C4552j c4552j) {
        this.f20526c = 1;
        this.f20529f = c4552j;
        this.f20527d = false;
        this.f20528e = 0;
    }
}
