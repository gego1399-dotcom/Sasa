package qd;

import Fi.AbstractC0388m;
import R1.AbstractC0752d0;

/* renamed from: qd.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4659d extends AbstractC0388m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f54382d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4659d(int i10, byte[] bArr) {
        super(bArr);
        this.f54382d = i10;
    }

    @Override // Fi.AbstractC0388m
    public final AbstractC0752d0 o(int i10, byte[] bArr) {
        switch (this.f54382d) {
            case 0:
                return new C4658c(i10, 0, bArr);
            default:
                return new C4658c(i10, 1, bArr);
        }
    }
}
