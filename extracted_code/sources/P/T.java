package P;

import android.view.KeyEvent;

/* loaded from: classes3.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11738a;

    public /* synthetic */ T(int i10) {
        this.f11738a = i10;
    }

    public final S a(KeyEvent keyEvent) {
        S s6;
        S s10 = null;
        switch (this.f11738a) {
            case 0:
                int i10 = U.f11739b;
                if (keyEvent.isCtrlPressed() && keyEvent.isShiftPressed()) {
                    if (K0.a.a(Zl.b.c(keyEvent.getKeyCode()), AbstractC0660e0.f11797g)) {
                        return S.f11713X;
                    }
                    return null;
                }
                if (keyEvent.isCtrlPressed()) {
                    long E10 = K0.c.E(keyEvent);
                    if (K0.a.a(E10, AbstractC0660e0.f11792b) || K0.a.a(E10, AbstractC0660e0.f11806r)) {
                        return S.f11730s;
                    }
                    if (K0.a.a(E10, AbstractC0660e0.f11794d)) {
                        return S.f11731t;
                    }
                    if (K0.a.a(E10, AbstractC0660e0.f11796f)) {
                        return S.u;
                    }
                    if (K0.a.a(E10, AbstractC0660e0.f11791a)) {
                        return S.f11692B;
                    }
                    if (K0.a.a(E10, AbstractC0660e0.f11795e)) {
                        return S.f11713X;
                    }
                    if (K0.a.a(E10, AbstractC0660e0.f11797g)) {
                        return S.f11712W;
                    }
                    return null;
                }
                if (keyEvent.isCtrlPressed()) {
                    return null;
                }
                if (keyEvent.isShiftPressed()) {
                    long c2 = Zl.b.c(keyEvent.getKeyCode());
                    if (K0.a.a(c2, AbstractC0660e0.f11799i)) {
                        return S.f11693C;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.f11800j)) {
                        return S.f11694D;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.f11801k)) {
                        return S.f11695E;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.f11802l)) {
                        return S.f11696F;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.n)) {
                        return S.f11697G;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.f11803o)) {
                        return S.f11698H;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.f11804p)) {
                        return S.f11705O;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.f11805q)) {
                        return S.f11706P;
                    }
                    if (K0.a.a(c2, AbstractC0660e0.f11806r)) {
                        return S.f11731t;
                    }
                    return null;
                }
                long c4 = Zl.b.c(keyEvent.getKeyCode());
                if (K0.a.a(c4, AbstractC0660e0.f11799i)) {
                    return S.f11715b;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11800j)) {
                    return S.f11716c;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11801k)) {
                    return S.f11725l;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11802l)) {
                    return S.m;
                }
                if (K0.a.a(c4, AbstractC0660e0.m)) {
                    return S.n;
                }
                if (K0.a.a(c4, AbstractC0660e0.n)) {
                    return S.f11726o;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11803o)) {
                    return S.f11727p;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11804p)) {
                    return S.f11721h;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11805q)) {
                    return S.f11722i;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11807s) || K0.a.a(c4, AbstractC0660e0.f11808t)) {
                    return S.f11710T;
                }
                if (K0.a.a(c4, AbstractC0660e0.u)) {
                    return S.f11732v;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11809v)) {
                    return S.f11733w;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11810w)) {
                    return S.f11731t;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11811x)) {
                    return S.u;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11812y)) {
                    return S.f11730s;
                }
                if (K0.a.a(c4, AbstractC0660e0.f11813z)) {
                    return S.f11711V;
                }
                return null;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                    long c10 = Zl.b.c(keyEvent.getKeyCode());
                    if (K0.a.a(c10, AbstractC0660e0.f11799i)) {
                        s6 = S.f11707Q;
                    } else if (K0.a.a(c10, AbstractC0660e0.f11800j)) {
                        s6 = S.f11708R;
                    } else if (K0.a.a(c10, AbstractC0660e0.f11801k)) {
                        s6 = S.f11699I;
                    } else {
                        if (K0.a.a(c10, AbstractC0660e0.f11802l)) {
                            s6 = S.f11700J;
                        }
                        s6 = null;
                    }
                } else {
                    if (keyEvent.isAltPressed()) {
                        long c11 = Zl.b.c(keyEvent.getKeyCode());
                        if (K0.a.a(c11, AbstractC0660e0.f11799i)) {
                            s6 = S.f11723j;
                        } else if (K0.a.a(c11, AbstractC0660e0.f11800j)) {
                            s6 = S.f11724k;
                        } else if (K0.a.a(c11, AbstractC0660e0.f11801k)) {
                            s6 = S.f11728q;
                        } else if (K0.a.a(c11, AbstractC0660e0.f11802l)) {
                            s6 = S.f11729r;
                        }
                    }
                    s6 = null;
                }
                if (s6 != null) {
                    return s6;
                }
                Fi.N n = V.f11740a;
                n.getClass();
                if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                    long c12 = Zl.b.c(keyEvent.getKeyCode());
                    if (K0.a.a(c12, AbstractC0660e0.f11799i)) {
                        s10 = S.f11701K;
                    } else if (K0.a.a(c12, AbstractC0660e0.f11800j)) {
                        s10 = S.f11702L;
                    } else if (K0.a.a(c12, AbstractC0660e0.f11801k)) {
                        s10 = S.f11704N;
                    } else if (K0.a.a(c12, AbstractC0660e0.f11802l)) {
                        s10 = S.f11703M;
                    }
                } else if (keyEvent.isCtrlPressed()) {
                    long c13 = Zl.b.c(keyEvent.getKeyCode());
                    if (K0.a.a(c13, AbstractC0660e0.f11799i)) {
                        s10 = S.f11718e;
                    } else if (K0.a.a(c13, AbstractC0660e0.f11800j)) {
                        s10 = S.f11717d;
                    } else if (K0.a.a(c13, AbstractC0660e0.f11801k)) {
                        s10 = S.f11720g;
                    } else if (K0.a.a(c13, AbstractC0660e0.f11802l)) {
                        s10 = S.f11719f;
                    } else if (K0.a.a(c13, AbstractC0660e0.f11793c)) {
                        s10 = S.f11732v;
                    } else if (K0.a.a(c13, AbstractC0660e0.f11809v)) {
                        s10 = S.f11735y;
                    } else if (K0.a.a(c13, AbstractC0660e0.u)) {
                        s10 = S.f11734x;
                    } else if (K0.a.a(c13, AbstractC0660e0.f11798h)) {
                        s10 = S.f11709S;
                    }
                } else if (keyEvent.isShiftPressed()) {
                    long c14 = Zl.b.c(keyEvent.getKeyCode());
                    if (K0.a.a(c14, AbstractC0660e0.f11804p)) {
                        s10 = S.f11705O;
                    } else if (K0.a.a(c14, AbstractC0660e0.f11805q)) {
                        s10 = S.f11706P;
                    }
                } else if (keyEvent.isAltPressed()) {
                    long c15 = Zl.b.c(keyEvent.getKeyCode());
                    if (K0.a.a(c15, AbstractC0660e0.u)) {
                        s10 = S.f11736z;
                    } else if (K0.a.a(c15, AbstractC0660e0.f11809v)) {
                        s10 = S.f11691A;
                    }
                }
                return s10 == null ? ((T) n.f5207b).a(keyEvent) : s10;
        }
    }
}
