package R3;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f13708a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f13709b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13710c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f13711d;

    /* renamed from: e, reason: collision with root package name */
    public int f13712e;

    public v(int i10) {
        this.f13708a = i10;
        byte[] bArr = new byte[131];
        this.f13711d = bArr;
        bArr[2] = 1;
    }

    public final void a(int i10, int i11, byte[] bArr) {
        if (this.f13709b) {
            int i12 = i11 - i10;
            byte[] bArr2 = this.f13711d;
            int length = bArr2.length;
            int i13 = this.f13712e;
            if (length < i13 + i12) {
                this.f13711d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f13711d, this.f13712e, i12);
            this.f13712e += i12;
        }
    }

    public final boolean b(int i10) {
        if (!this.f13709b) {
            return false;
        }
        this.f13712e -= i10;
        this.f13709b = false;
        this.f13710c = true;
        return true;
    }

    public final void c() {
        this.f13709b = false;
        this.f13710c = false;
    }

    public final void d(int i10) {
        P4.y.x(!this.f13709b);
        boolean z5 = i10 == this.f13708a;
        this.f13709b = z5;
        if (z5) {
            this.f13712e = 3;
            this.f13710c = false;
        }
    }
}
