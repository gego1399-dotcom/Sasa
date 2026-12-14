package Ee;

import ve.InterfaceC5058c;

/* loaded from: classes3.dex */
public enum b implements InterfaceC5058c {
    UNKNOWN_EVENT(0),
    MESSAGE_DELIVERED(1),
    /* JADX INFO: Fake field, exist only in values array */
    MESSAGE_OPEN(2);


    /* renamed from: a, reason: collision with root package name */
    public final int f4256a;

    b(int i10) {
        this.f4256a = i10;
    }

    @Override // ve.InterfaceC5058c
    public final int getNumber() {
        return this.f4256a;
    }
}
