package I2;

import android.util.Base64;

/* renamed from: I2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0495m implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7280a;

    @Override // gd.s
    public final Object get() {
        switch (this.f7280a) {
            case 0:
                return new C0490h(new g3.e(), 50000, 1000, 50000, 50000, 1000, 1000, 2000, 1000, true, 0, false, hd.q0.f46321g);
            case 1:
                byte[] bArr = new byte[12];
                J2.f.f8161i.nextBytes(bArr);
                return Base64.encodeToString(bArr, 10);
            default:
                throw new IllegalStateException();
        }
    }
}
