package P2;

import Rj.J;
import d3.AbstractC2855f;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class e extends AbstractC2855f {

    /* renamed from: j, reason: collision with root package name */
    public byte[] f12040j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f12041k;

    /* renamed from: l, reason: collision with root package name */
    public byte[] f12042l;

    @Override // g3.l
    public final void b() {
        try {
            this.f41772i.d(this.f41765b);
            int i10 = 0;
            int i11 = 0;
            while (i10 != -1 && !this.f12041k) {
                byte[] bArr = this.f12040j;
                if (bArr.length < i11 + 16384) {
                    this.f12040j = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i10 = this.f41772i.read(this.f12040j, i11, 16384);
                if (i10 != -1) {
                    i11 += i10;
                }
            }
            if (!this.f12041k) {
                this.f12042l = Arrays.copyOf(this.f12040j, i11);
            }
            J.h(this.f41772i);
        } catch (Throwable th2) {
            J.h(this.f41772i);
            throw th2;
        }
    }

    @Override // g3.l
    public final void k() {
        this.f12041k = true;
    }
}
