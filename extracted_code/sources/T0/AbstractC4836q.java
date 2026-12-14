package t0;

import D.C0243p;
import M0.C0585d;
import S0.AbstractC0880o;
import S0.InterfaceC0879n;
import S0.p0;
import androidx.compose.ui.node.NodeCoordinator;
import dl.C3059o0;
import dl.C3064r0;
import dl.G;
import dl.InterfaceC3061p0;
import dl.J;

/* renamed from: t0.q, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4836q implements InterfaceC0879n {

    /* renamed from: b, reason: collision with root package name */
    public il.d f54999b;

    /* renamed from: c, reason: collision with root package name */
    public int f55000c;

    /* renamed from: e, reason: collision with root package name */
    public AbstractC4836q f55002e;

    /* renamed from: f, reason: collision with root package name */
    public AbstractC4836q f55003f;

    /* renamed from: g, reason: collision with root package name */
    public p0 f55004g;

    /* renamed from: h, reason: collision with root package name */
    public NodeCoordinator f55005h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f55006i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f55007j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f55008k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f55009l;
    public C0585d m;
    public boolean n;

    /* renamed from: a, reason: collision with root package name */
    public AbstractC4836q f54998a = this;

    /* renamed from: d, reason: collision with root package name */
    public int f55001d = -1;

    public void A0() {
        if (this.n) {
            P0.a.b("node attached multiple times");
        }
        if (this.f55005h == null) {
            P0.a.b("attach invoked on a node without a coordinator");
        }
        this.n = true;
        this.f55008k = true;
    }

    public void B0() {
        if (!this.n) {
            P0.a.b("Cannot detach a node that is not attached");
        }
        if (this.f55008k) {
            P0.a.b("Must run runAttachLifecycle() before markAsDetached()");
        }
        if (this.f55009l) {
            P0.a.b("Must run runDetachLifecycle() before markAsDetached()");
        }
        this.n = false;
        il.d dVar = this.f54999b;
        if (dVar != null) {
            J.h(dVar, new C4838s());
            this.f54999b = null;
        }
    }

    public void C0() {
    }

    public void D0() {
    }

    public void E0() {
    }

    public void F0() {
        if (!this.n) {
            P0.a.b("reset() called on an unattached node");
        }
        E0();
    }

    public void G0() {
        if (!this.n) {
            P0.a.b("Must run markAsAttached() prior to runAttachLifecycle");
        }
        if (!this.f55008k) {
            P0.a.b("Must run runAttachLifecycle() only once after markAsAttached()");
        }
        this.f55008k = false;
        C0();
        this.f55009l = true;
    }

    public void H0() {
        if (!this.n) {
            P0.a.b("node detached multiple times");
        }
        if (this.f55005h == null) {
            P0.a.b("detach invoked on a node without a coordinator");
        }
        if (!this.f55009l) {
            P0.a.b("Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()");
        }
        this.f55009l = false;
        C0585d c0585d = this.m;
        if (c0585d != null) {
            c0585d.invoke();
        }
        D0();
    }

    public void I0(AbstractC4836q abstractC4836q) {
        this.f54998a = abstractC4836q;
    }

    public void J0(NodeCoordinator nodeCoordinator) {
        this.f55005h = nodeCoordinator;
    }

    public final G y0() {
        il.d dVar = this.f54999b;
        if (dVar != null) {
            return dVar;
        }
        il.d b7 = J.b(AbstractC0880o.h(this).getCoroutineContext().plus(new C3064r0((InterfaceC3061p0) AbstractC0880o.h(this).getCoroutineContext().get(C3059o0.f43021a))));
        this.f54999b = b7;
        return b7;
    }

    public boolean z0() {
        return !(this instanceof C0243p);
    }
}
