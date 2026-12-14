package R3;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f13565f = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f13566a;

    /* renamed from: b, reason: collision with root package name */
    public int f13567b;

    /* renamed from: c, reason: collision with root package name */
    public int f13568c;

    /* renamed from: d, reason: collision with root package name */
    public int f13569d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f13570e;

    public final void a(int i10, int i11, byte[] bArr) {
        if (this.f13566a) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f13570e;
            int length = bArr2.length;
            int i13 = this.f13568c + i12;
            if (length < i13) {
                this.f13570e = Arrays.copyOf(bArr2, i13 * 2);
            }
            System.arraycopy(bArr, i10, this.f13570e, this.f13568c, i12);
            this.f13568c += i12;
        }
    }
}
