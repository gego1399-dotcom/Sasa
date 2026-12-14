package Ee;

import ve.InterfaceC5058c;

/* loaded from: classes3.dex */
public enum c implements InterfaceC5058c {
    UNKNOWN(0),
    DATA_MESSAGE(1),
    /* JADX INFO: Fake field, exist only in values array */
    TOPIC(2),
    DISPLAY_NOTIFICATION(3);


    /* renamed from: a, reason: collision with root package name */
    public final int f4261a;

    c(int i10) {
        this.f4261a = i10;
    }

    @Override // ve.InterfaceC5058c
    public final int getNumber() {
        return this.f4261a;
    }
}
