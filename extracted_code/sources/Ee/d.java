package Ee;

import ve.InterfaceC5058c;

/* loaded from: classes3.dex */
public enum d implements InterfaceC5058c {
    UNKNOWN_OS(0),
    ANDROID(1),
    /* JADX INFO: Fake field, exist only in values array */
    IOS(2),
    /* JADX INFO: Fake field, exist only in values array */
    WEB(3);


    /* renamed from: a, reason: collision with root package name */
    public final int f4265a;

    d(int i10) {
        this.f4265a = i10;
    }

    @Override // ve.InterfaceC5058c
    public final int getNumber() {
        return this.f4265a;
    }
}
