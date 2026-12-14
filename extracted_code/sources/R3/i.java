package R3;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f13544e = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f13545a;

    /* renamed from: b, reason: collision with root package name */
    public int f13546b;

    /* renamed from: c, reason: collision with root package name */
    public int f13547c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f13548d;

    public final void a(int i10, int i11, byte[] bArr) {
        if (this.f13545a) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f13548d;
            int length = bArr2.length;
            int i13 = this.f13546b + i12;
            if (length < i13) {
                this.f13548d = Arrays.copyOf(bArr2, i13 * 2);
            }
            System.arraycopy(bArr, i10, this.f13548d, this.f13546b, i12);
            this.f13546b += i12;
        }
    }
}
