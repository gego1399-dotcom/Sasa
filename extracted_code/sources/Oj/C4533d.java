package oj;

import mj.InterfaceC4326a;
import uj.C4979a;

/* renamed from: oj.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4533d implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53570a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f53571b;

    public /* synthetic */ C4533d(g gVar, int i10) {
        this.f53570a = i10;
        this.f53571b = gVar;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        switch (this.f53570a) {
            case 0:
                C4979a.a(new RunnableC4532c(0, this, objArr));
                break;
            case 1:
                this.f53571b.a("requestHeaders", objArr[0]);
                break;
            case 2:
                C4979a.a(new RunnableC4532c(1, this, objArr));
                break;
            case 3:
                C4979a.a(new RunnableC4532c(2, this, objArr));
                break;
            default:
                C4979a.a(new RunnableC4532c(3, this, objArr));
                break;
        }
    }
}
