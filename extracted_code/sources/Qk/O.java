package Qk;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class O extends AbstractC0722c {

    /* renamed from: b, reason: collision with root package name */
    public static final O f12997b = new O(0);

    /* renamed from: c, reason: collision with root package name */
    public static final O f12998c = new O(1);

    /* renamed from: d, reason: collision with root package name */
    public static final O f12999d = new O(2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13000a;

    public /* synthetic */ O(int i10) {
        this.f13000a = i10;
    }

    @Override // Qk.AbstractC0722c
    public final Tk.d y(P state, Tk.c type) {
        switch (this.f13000a) {
            case 0:
                Intrinsics.d(state, "state");
                Intrinsics.d(type, "type");
                return state.f13003c.R(type);
            case 1:
                Intrinsics.d(state, "state");
                Intrinsics.d(type, "type");
                throw new UnsupportedOperationException("Should not be called");
            default:
                Intrinsics.d(state, "state");
                Intrinsics.d(type, "type");
                return state.f13003c.H(type);
        }
    }
}
