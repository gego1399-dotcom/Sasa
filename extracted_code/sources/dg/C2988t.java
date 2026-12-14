package dg;

import com.incognia.internal.P48;
import com.incognia.internal.d7p;

/* renamed from: dg.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2988t implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42602a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P48 f42603b;

    public /* synthetic */ C2988t(P48 p48, int i10) {
        this.f42602a = i10;
        this.f42603b = p48;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42602a) {
            case 0:
                P48.b(this.f42603b);
                break;
            default:
                P48.W(this.f42603b);
                break;
        }
    }
}
