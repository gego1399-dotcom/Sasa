package org.mp4parser.boxes.iso23001.part7;

/* loaded from: classes4.dex */
public final class e extends a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53678a;

    /* renamed from: b, reason: collision with root package name */
    public short f53679b;

    /* renamed from: c, reason: collision with root package name */
    public byte f53680c;

    public /* synthetic */ e(int i10) {
        this.f53678a = i10;
    }

    @Override // org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
    public final int clear() {
        switch (this.f53678a) {
            case 0:
                return this.f53680c;
            default:
                return this.f53679b;
        }
    }

    @Override // org.mp4parser.boxes.iso23001.part7.CencSampleAuxiliaryDataFormat.Pair
    public final long encrypted() {
        int i10;
        switch (this.f53678a) {
            case 0:
                i10 = this.f53679b;
                break;
            default:
                i10 = this.f53680c;
                break;
        }
        return i10;
    }
}
