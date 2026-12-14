package Xh;

import ai.m;
import java.util.HashMap;
import tc.C4874j;

/* loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18372a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C4874j f18373b;

    public /* synthetic */ h(int i10, C4874j c4874j) {
        this.f18372a = i10;
        this.f18373b = c4874j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10 = this.f18372a;
        C4874j c4874j = this.f18373b;
        switch (i10) {
            case 0:
                try {
                    c4874j.b(new HashMap());
                    break;
                } catch (Exception e10) {
                    c4874j.a(e10);
                    return;
                }
            default:
                HashMap hashMap = m.f19969g;
                try {
                    c4874j.b(new HashMap());
                    break;
                } catch (Exception e11) {
                    c4874j.a(e11);
                }
        }
    }
}
