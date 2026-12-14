package mb;

import ve.InterfaceC5058c;

/* loaded from: classes3.dex */
public enum c implements InterfaceC5058c {
    REASON_UNKNOWN(0),
    MESSAGE_TOO_OLD(1),
    CACHE_FULL(2),
    PAYLOAD_TOO_BIG(3),
    MAX_RETRIES_REACHED(4),
    INVALID_PAYLOD(5),
    SERVER_ERROR(6);


    /* renamed from: a, reason: collision with root package name */
    public final int f51764a;

    c(int i10) {
        this.f51764a = i10;
    }

    @Override // ve.InterfaceC5058c
    public final int getNumber() {
        return this.f51764a;
    }
}
