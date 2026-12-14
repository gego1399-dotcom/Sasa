package oj;

import dc.RunnableC2926o0;
import mj.InterfaceC4326a;

/* renamed from: oj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4530a implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53562a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int[] f53563b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RunnableC2926o0 f53564c;

    public /* synthetic */ C4530a(int[] iArr, RunnableC2926o0 runnableC2926o0, int i10) {
        this.f53562a = i10;
        this.f53563b = iArr;
        this.f53564c = runnableC2926o0;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f53562a) {
            case 0:
                AbstractC4531b.f53565p.fine("pre-pause polling complete");
                int[] iArr = this.f53563b;
                int i10 = iArr[0] - 1;
                iArr[0] = i10;
                if (i10 == 0) {
                    this.f53564c.run();
                    break;
                }
                break;
            default:
                AbstractC4531b.f53565p.fine("pre-pause writing complete");
                int[] iArr2 = this.f53563b;
                int i11 = iArr2[0] - 1;
                iArr2[0] = i11;
                if (i11 == 0) {
                    this.f53564c.run();
                    break;
                }
                break;
        }
    }
}
