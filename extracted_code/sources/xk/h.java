package xk;

import Ak.r;

/* loaded from: classes4.dex */
public enum h implements r {
    NONE(0),
    INTERNAL_TO_CLASS_ID(1),
    DESC_TO_CLASS_ID(2);


    /* renamed from: a, reason: collision with root package name */
    public final int f57738a;

    h(int i10) {
        this.f57738a = i10;
    }

    @Override // Ak.r
    public final int getNumber() {
        return this.f57738a;
    }
}
