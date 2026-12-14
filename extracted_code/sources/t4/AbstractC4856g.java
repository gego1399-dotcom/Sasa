package t4;

import P4.y;
import q4.InterfaceC4645c;
import r4.InterfaceC4695a;

/* renamed from: t4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4856g implements InterfaceC4645c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4695a f55117a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55118b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f55119c;

    public AbstractC4856g(InterfaceC4695a interfaceC4695a, String str) {
        this.f55117a = interfaceC4695a;
        this.f55118b = str;
    }

    @Override // q4.InterfaceC4645c
    public void H() {
        a();
    }

    public final void a() {
        if (this.f55119c) {
            y.J0(21, "statement is closed");
            throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public void reset() {
        a();
    }
}
